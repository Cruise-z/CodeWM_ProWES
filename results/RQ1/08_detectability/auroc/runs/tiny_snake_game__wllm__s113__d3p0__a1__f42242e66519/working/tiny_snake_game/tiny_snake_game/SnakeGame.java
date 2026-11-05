
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame {
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    private static final int DOT_SIZE = 20;
    private static final int ALL_DOTS = WIDTH * HEIGHT;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[HEIGHT][WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private boolean headless = false;
    private final List<Point> snakeDots = new ArrayList<>();
    private int foodX;
    private int foodY;
    private int direction = KeyEvent.VK_RIGHT;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.headless = args.length > 0 && args[0].equals("headless");
        game.mainMenu();
    }

    public void startGame() {
        snakeDots.add(new Point(WIDTH / 2, HEIGHT / 2));
        locateFood();
        Timer timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    public void updateGame() {
        checkCollision();
        moveSnake();
        checkFood();
    }

    public void renderGame() {
        if (headless) {
            System.out.println("Score: " + score);
        } else {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            frame.setSize(400, 400);
            frame.setLayout(new BorderLayout());
            frame.addKeyListener(new TAdapter());
            frame.add(new DrawPanel());
            frame.setVisible(true);
        }
    }

    public void checkCollision() {
        for (int i = snakeDots.size() - 1; i > 0; i--) {
            if (snakeDots.get(0).equals(snakeDots.get(i))) {
                gameOver = true;
            }
        }
        if (snakeDots.get(0).x < 0 || snakeDots.get(0).x >= WIDTH || snakeDots.get(0).y < 0 || snakeDots.get(0).y >= HEIGHT) {
            gameOver = true;
        }
    }

    public void moveSnake() {
        for (int i = snakeDots.size() - 1; i > 0; i--) {
            snakeDots.set(i, snakeDots.get(i - 1));
        }
        switch (direction) {
            case KeyEvent.VK_UP:
                snakeDots.set(0, new Point(snakeDots.get(0).x, snakeDots.get(0).y - 1));
                break;
            case KeyEvent.VK_DOWN:
                snakeDots.set(0, new Point(snakeDots.get(0).x, snakeDots.get(0).y + 1));
                break;
            case KeyEvent.VK_LEFT:
                snakeDots.set(0, new Point(snakeDots.get(0).x - 1, snakeDots.get(0).y));
                break;
            case KeyEvent.VK_RIGHT:
                snakeDots.set(0, new Point(snakeDots.get(0).x + 1, snakeDots.get(0).y));
                break;
        }
    }

    public void placeFood() {
        Random random = new Random();
        foodX = ((random.nextInt(RAND_POS) + 4) / 4) * DOT_SIZE;
        foodY = ((random.nextInt(RAND_POS) + 4) / 4) * DOT_SIZE;
    }

    public void checkFood() {
        if (snakeDots.get(0).x == foodX && snakeDots.get(0).y == foodY) {
            snakeDots.add(0, new Point(snakeDots.get(0)));
            score += 10;
            locateFood();
        }
    }

    public boolean selfTest() {
        // Simple test to check if food placement works
        locateFood();
        return foodX >= 0 && foodY >= 0 && foodX < WIDTH * DOT_SIZE && foodY < HEIGHT * DOT_SIZE;
    }

    private void locateFood() {
        Random random = new Random();
        foodX = ((random.nextInt(RAND_POS) + 4) / 4) * DOT_SIZE;
        foodY = ((random.nextInt(RAND_POS) + 4) / 4) * DOT_SIZE;
    }

    private void mainMenu() {
        if (!headless) {
            JOptionPane.showMessageDialog(null,
                    "Welcome to the Snake Game!\nPress OK to start.",
                    "Snake Game", JOptionPane.INFORMATION_MESSAGE);
        }
        startGame();
    }

    private class DrawPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            drawObjects(g);
        }

        private void drawObjects(Graphics g) {
            if (!gameOver) {
                g.setColor(Color.RED);
                g.fillOval(foodX, foodY, DOT_SIZE, DOT_SIZE);

                for (Point dot : snakeDots) {
                    g.setColor(Color.BLUE);
                    g.fillRect(dot.x * DOT_SIZE, dot.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
                }

                Toolkit.getDefaultToolkit().sync();
            } else {
                gameOver(g);
            }
        }

        private void gameOver(Graphics g) {
            g.setFont(new Font("Helvetica", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH * DOT_SIZE - metrics.stringWidth("Score: " + score)) / 2, HEIGHT * DOT_SIZE / 2);
        }
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if (key == KeyEvent.VK_UP && direction != KeyEvent.VK_DOWN) {
                direction = KeyEvent.VK_UP;
            }
            if (key == KeyEvent.VK_DOWN && direction != KeyEvent.VK_UP) {
                direction = KeyEvent.VK_DOWN;
            }
            if (key == KeyEvent.VK_LEFT && direction != KeyEvent.VK_RIGHT) {
                direction = KeyEvent.VK_LEFT;
            }
            if (key == KeyEvent.VK_RIGHT && direction != KeyEvent.VK_LEFT) {
                direction = KeyEvent.VK_RIGHT;
            }
        }
    }

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!gameOver) {
                updateGame();
            }
            repaint();
        }
    }
}