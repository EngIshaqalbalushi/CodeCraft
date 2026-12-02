import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Random;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class large {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Snake");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setContentPane(new SnakeGame());
            window.setResizable(false);
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }

    private enum GameState {
        READY, PLAYING, PAUSED, GAME_OVER, WON
    }

    private enum Direction {
        UP(0, -1),
        DOWN(0, 1),
        LEFT(-1, 0),
        RIGHT(1, 0);

        private final int dx;
        private final int dy;

        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        private boolean isOppositeOf(Direction other) {
            return dx + other.dx == 0 && dy + other.dy == 0;
        }
    }

    private static final class SnakeGame extends JPanel {

        private static final long serialVersionUID = 1L;

        private static final int COLUMNS = 24;
        private static final int ROWS = 18;
        private static final int CELL_SIZE = 24;
        private static final int BOARD_WIDTH = COLUMNS * CELL_SIZE;
        private static final int BOARD_HEIGHT = ROWS * CELL_SIZE;
        private static final int HEADER_HEIGHT = 60;
        private static final int FOOTER_HEIGHT = 36;

        private static final int INITIAL_DELAY = 145;
        private static final int MINIMUM_DELAY = 55;
        private static final int POINTS_PER_FOOD = 10;

        private static final Color BACKGROUND = new Color(16, 24, 32);
        private static final Color TILE_LIGHT = new Color(32, 49, 58);
        private static final Color TILE_DARK = new Color(28, 43, 52);
        private static final Color SNAKE_HEAD = new Color(162, 245, 124);
        private static final Color SNAKE_BODY = new Color(85, 201, 120);
        private static final Color FOOD_COLOR = new Color(255, 112, 105);
        private static final Color TEXT_COLOR = new Color(234, 244, 240);
        private static final Color MUTED_TEXT = new Color(169, 190, 190);

        // The head is at the front. The tail is at the back.
        private final Deque<Point> snake = new ArrayDeque<>();
        private final Random random = new Random();
        private final Timer timer = new Timer(INITIAL_DELAY, event -> tick());

        private GameState state = GameState.READY;
        private Direction direction = Direction.RIGHT;
        private Direction nextDirection = Direction.RIGHT;
        private Point food;
        private int score;
        private int bestScore;

        private SnakeGame() {
            int height = HEADER_HEIGHT + BOARD_HEIGHT + FOOTER_HEIGHT;
            setPreferredSize(new Dimension(BOARD_WIDTH, height));
            setBackground(BACKGROUND);
            configureControls();
            resetGame();
        }

        private void configureControls() {
            bindKey("UP", () -> queueDirection(Direction.UP));
            bindKey("W", () -> queueDirection(Direction.UP));

            bindKey("DOWN", () -> queueDirection(Direction.DOWN));
            bindKey("S", () -> queueDirection(Direction.DOWN));

            bindKey("LEFT", () -> queueDirection(Direction.LEFT));
            bindKey("A", () -> queueDirection(Direction.LEFT));

            bindKey("RIGHT", () -> queueDirection(Direction.RIGHT));
            bindKey("D", () -> queueDirection(Direction.RIGHT));

            bindKey("ENTER", this::startGame);
            bindKey("released SPACE", this::togglePause);
            bindKey("released R", this::restartGame);
        }

        private void bindKey(String key, Runnable action) {
            KeyStroke keyStroke = KeyStroke.getKeyStroke(key);
            getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keyStroke, key);

            getActionMap().put(key, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent event) {
                    action.run();
                }
            });
        }

        private void resetGame() {
            timer.stop();
            timer.setDelay(INITIAL_DELAY);

            snake.clear();
            int startX = COLUMNS / 2;
            int startY = ROWS / 2;

            snake.addLast(new Point(startX, startY));
            snake.addLast(new Point(startX - 1, startY));
            snake.addLast(new Point(startX - 2, startY));

            direction = Direction.RIGHT;
            nextDirection = Direction.RIGHT;
            score = 0;
            food = chooseFoodPosition();
            state = GameState.READY;
            repaint();
        }

        private void startGame() {
            if (state == GameState.READY) {
                state = GameState.PLAYING;
                timer.start();
                repaint();
            }
        }

        private void restartGame() {
            resetGame();
            startGame();
        }

        private void togglePause() {
            if (state == GameState.PLAYING) {
                state = GameState.PAUSED;
                timer.stop();
            } else if (state == GameState.PAUSED) {
                state = GameState.PLAYING;
                timer.start();
            }

            repaint();
        }

        private void queueDirection(Direction requestedDirection) {
            if (state != GameState.PLAYING) {
                return;
            }

            // Accept one turn per tick and prevent a 180-degree reversal.
            if (nextDirection == direction
                    && !requestedDirection.isOppositeOf(direction)) {
                nextDirection = requestedDirection;
            }
        }

        private void tick() {
            if (state != GameState.PLAYING) {
                return;
            }

            direction = nextDirection;

            Point head = snake.getFirst();
            Point nextHead = new Point(
                    head.x + direction.dx,
                    head.y + direction.dy
            );

            boolean eating = nextHead.equals(food);

            if (isOutsideBoard(nextHead) || hitsSnake(nextHead, eating)) {
                finishGame(GameState.GAME_OVER);
                return;
            }

            if (!eating) {
                snake.removeLast();
            }

            snake.addFirst(nextHead);

            if (eating) {
                eatFood();
            }

            repaint();
        }

        private boolean isOutsideBoard(Point position) {
            return position.x < 0 || position.x >= COLUMNS
                    || position.y < 0 || position.y >= ROWS;
        }

        private boolean hitsSnake(Point position, boolean growing) {
            // On a regular move, the tail leaves its cell in the same tick.
            if (!growing && position.equals(snake.getLast())) {
                return false;
            }

            return snake.contains(position);
        }

        private void eatFood() {
            score += POINTS_PER_FOOD;
            bestScore = Math.max(bestScore, score);

            int foodEaten = score / POINTS_PER_FOOD;
            int delay = INITIAL_DELAY - foodEaten * 5;
            timer.setDelay(Math.max(MINIMUM_DELAY, delay));

            food = chooseFoodPosition();
            if (food == null) {
                finishGame(GameState.WON);
            }
        }

        private Point chooseFoodPosition() {
            boolean[][] occupied = new boolean[ROWS][COLUMNS];

            for (Point segment : snake) {
                occupied[segment.y][segment.x] = true;
            }

            List<Point> emptyCells = new ArrayList<>();

            for (int row = 0; row < ROWS; row++) {
                for (int column = 0; column < COLUMNS; column++) {
                    if (!occupied[row][column]) {
                        emptyCells.add(new Point(column, row));
                    }
                }
            }

            if (emptyCells.isEmpty()) {
                return null;
            }

            return emptyCells.get(random.nextInt(emptyCells.size()));
        }

        private void finishGame(GameState finalState) {
            state = finalState;
            timer.stop();
            repaint();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);

            Graphics2D canvas = (Graphics2D) graphics.create();
            try {
                canvas.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );
                canvas.setRenderingHint(
                        RenderingHints.KEY_TEXT_ANTIALIASING,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_ON
                );

                drawHeader(canvas);
                drawBoard(canvas);
                drawFood(canvas);
                drawSnake(canvas);
                drawFooter(canvas);
                drawStateOverlay(canvas);
            } finally {
                canvas.dispose();
            }
        }

        private void drawHeader(Graphics2D canvas) {
            canvas.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 25));
            canvas.setColor(TEXT_COLOR);
            canvas.drawString("SNAKE", 20, 38);

            canvas.setFont(new Font(Font.MONOSPACED, Font.BOLD, 15));
            canvas.setColor(MUTED_TEXT);

            String scoreText = "Score " + score + "    Best " + bestScore;
            int textWidth = canvas.getFontMetrics().stringWidth(scoreText);
            canvas.drawString(scoreText, BOARD_WIDTH - textWidth - 20, 36);
        }

        private void drawBoard(Graphics2D canvas) {
            for (int row = 0; row < ROWS; row++) {
                for (int column = 0; column < COLUMNS; column++) {
                    boolean lightTile = (row + column) % 2 == 0;
                    canvas.setColor(lightTile ? TILE_LIGHT : TILE_DARK);

                    int x = column * CELL_SIZE;
                    int y = HEADER_HEIGHT + row * CELL_SIZE;
                    canvas.fillRect(x, y, CELL_SIZE, CELL_SIZE);
                }
            }
        }

        private void drawFood(Graphics2D canvas) {
            if (food == null) {
                return;
            }

            int x = food.x * CELL_SIZE;
            int y = HEADER_HEIGHT + food.y * CELL_SIZE;

            canvas.setColor(FOOD_COLOR);
            canvas.fillOval(x + 4, y + 4, CELL_SIZE - 8, CELL_SIZE - 8);

            canvas.setColor(new Color(255, 208, 186));
            canvas.fillOval(x + 8, y + 7, 5, 5);
        }

        private void drawSnake(Graphics2D canvas) {
            Point head = snake.getFirst();

            for (Point segment : snake) {
                int x = segment.x * CELL_SIZE;
                int y = HEADER_HEIGHT + segment.y * CELL_SIZE;

                canvas.setColor(segment.equals(head) ? SNAKE_HEAD : SNAKE_BODY);
                canvas.fillRoundRect(x + 1, y + 1, CELL_SIZE - 2, CELL_SIZE - 2, 8);
            }

            drawEyes(canvas, head);
        }

        private void drawEyes(Graphics2D canvas, Point head) {
            int centerX = head.x * CELL_SIZE + CELL_SIZE / 2;
            int centerY = HEADER_HEIGHT + head.y * CELL_SIZE + CELL_SIZE / 2;

            int eyeX = centerX + direction.dx * 4;
            int eyeY = centerY + direction.dy * 4;
            int sideX = -direction.dy * 4;
            int sideY = direction.dx * 4;

            canvas.setColor(BACKGROUND);
            canvas.fillOval(eyeX + sideX - 2, eyeY + sideY - 2, 4, 4);
            canvas.fillOval(eyeX - sideX - 2, eyeY - sideY - 2, 4, 4);
        }

        private void drawFooter(Graphics2D canvas) {
            canvas.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            canvas.setColor(MUTED_TEXT);

            String controls = "Arrows / WASD  Move     Space  Pause     R  Restart";
            drawCenteredText(canvas, controls, HEADER_HEIGHT + BOARD_HEIGHT + 23);
        }

        private void drawStateOverlay(Graphics2D canvas) {
            switch (state) {
                case READY:
                    drawOverlay(canvas, "Ready?", "Press Enter to start");
                    break;
                case PAUSED:
                    drawOverlay(canvas, "Paused", "Press Space to resume");
                    break;
                case GAME_OVER:
                    drawOverlay(canvas, "Game over", "Press R to try again");
                    break;
                case WON:
                    drawOverlay(canvas, "Board cleared!", "Press R to play again");
                    break;
                case PLAYING:
                    break;
            }
        }

        private void drawOverlay(Graphics2D canvas, String title, String instruction) {
            canvas.setColor(new Color(9, 15, 21, 155));
            canvas.fillRect(0, HEADER_HEIGHT, BOARD_WIDTH, BOARD_HEIGHT);

            int cardWidth = 330;
            int cardHeight = 116;
            int cardX = (BOARD_WIDTH - cardWidth) / 2;
            int cardY = HEADER_HEIGHT + (BOARD_HEIGHT - cardHeight) / 2;

            canvas.setColor(BACKGROUND);
            canvas.fillRoundRect(cardX, cardY, cardWidth, cardHeight, 18);

            canvas.setStroke(new BasicStroke(2));
            canvas.setColor(SNAKE_BODY);
            canvas.drawRoundRect(cardX, cardY, cardWidth, cardHeight, 18);

            canvas.setColor(TEXT_COLOR);
            canvas.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 30));
            drawCenteredText(canvas, title, cardY + 47);

            canvas.setColor(MUTED_TEXT);
            canvas.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
            drawCenteredText(canvas, instruction, cardY + 80);
        }

        private void drawCenteredText(Graphics2D canvas, String text, int baseline) {
            FontMetrics metrics = canvas.getFontMetrics();
            int x = (BOARD_WIDTH - metrics.stringWidth(text)) / 2;
            canvas.drawString(text, x, baseline);
        }
    }
}