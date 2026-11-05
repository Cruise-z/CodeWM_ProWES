import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private boolean inGame;
    private Timer timer;
    private int snakeX;
    private int snakeY;
    private int foodX;
    private int foodY;
    private int direction;

    private static final int LEFT = 0;
    private static final int RIGHT = 1;
    private static final int UP = 2;
    private static final int DOWN = 3;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);

        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        direction = RIGHT;

        placeFood();
        inGame = true;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (inGame) {
            drawFood(g);
            drawSnake(g);

            Toolkit.getDefaultToolkit().sync();

        } else {
            gameOver(g);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.red);
        g.fillRect(foodX, foodY, DOT_SIZE, DOT_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (Point point : snake) {
            g.setColor(Color.green);
            g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    private void checkCollision() {
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((z > 4) && (snake.get(0).x == snake.get(z).x) && (snake.get(0).y == snake.get(z).y)) {
                inGame = false;
            }
        }

        if (snake.get(0).y >= BOARD_HEIGHT) {
            inGame = false;
        }

        if (snake.get(0).y < 0) {
            inGame = false;
        }

        if (snake.get(0).x >= BOARD_WIDTH) {
            inGame = false;
        }

        if (snake.get(0).x < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        switch (direction) {
            case "LEFT":
                if (this.direction != RIGHT) {
                    this.direction = LEFT;
                }
                break;
            case "RIGHT":
                if (this.direction != LEFT) {
                    this.direction = RIGHT;
                }
                break;
            case "UP":
                if (this.direction != DOWN) {
                    this.direction = UP;
                }
                break;
            case "DOWN":
                if (this.direction != UP) {
                    this.direction = DOWN;
                }
                break;
        }
    }

    private void placeFood() {
        Random rand = new Random();
        int r = rand.nextInt(RAND_POS);
        foodX = ((r * DOT_SIZE));

        r = rand.nextInt(RAND_POS);
        foodY = ((r * DOT_SIZE));

        food = new Point(foodX / DOT_SIZE, foodY / DOT_SIZE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            checkApple();
            checkCollision();
            move();
        }

        repaint();
    }

    private void checkApple() {
        if (snake.get(0).x == food.x && snake.get(0).y == food.y) {
            score++;
            placeFood();
        }
    }

    private void move() {
        for (int z = snake.size() - 1; z > 0; z--) {
            snake.get(z).setLocation(snake.get(z - 1));
        }

        switch (direction) {
            case LEFT:
                snake.get(0).x--;
                break;
            case RIGHT:
                snake.get(0).x++;
                break;
            case UP:
                snake.get(0).y--;
                break;
            case DOWN:
                snake.get(0).y++;
                break;
        }
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {

            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT)) {
                moveSnake("LEFT");
            }

            if ((key == KeyEvent.VK_RIGHT)) {
                moveSnake("RIGHT");
            }

            if ((key == KeyEvent.VK_UP)) {
                moveSnake("UP");
            }

            if ((key == KeyEvent.VK_DOWN)) {
                moveSnake("DOWN");
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");

        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Start the game
        game.startGame();
    }

    public void startGame() {
        // Initialization is handled in the constructor
    }

    public void updateGame() {
        // Game state update is handled in actionPerformed
    }

    public void renderGame() {
        // Rendering is handled in paintComponent
    }

    public void checkCollision() {
        // Collision detection is handled in checkCollision
    }

    public void moveSnake(String direction) {
        // Snake movement is handled in moveSnake
    }

    public void placeFood() {
        // Food placement is handled in placeFood
    }

    public boolean selfTest() {
        // Implement self-test logic here
        return true; // Placeholder for self-test
    }
}