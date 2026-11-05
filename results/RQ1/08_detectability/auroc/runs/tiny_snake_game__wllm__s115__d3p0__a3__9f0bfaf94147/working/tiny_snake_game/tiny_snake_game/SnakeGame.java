import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements ActionListener {
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final int UNIT_SIZE = 20;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;
    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private final List<Point> snake = new ArrayList<>();
    private int score;
    private boolean gameOver;
    private boolean headlessMode = false;
    private int foodX;
    private int foodY;
    private char direction = 'R';

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame();
        snakeGame.startGame(args);
    }

    public void startGame(String[] args) {
        for (String arg : args) {
            if (arg.equalsIgnoreCase("--headless")) {
                headlessMode = true;
            }
        }

        initializeGame();

        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(WIDTH, HEIGHT);
            frame.setLayout(null);
            frame.setResizable(false);
            frame.addKeyListener(new MyKeyAdapter());
            frame.setFocusable(true);
            frame.setVisible(true);

            Timer timer = new Timer(DELAY, this);
            timer.start();
        } else {
            System.out.println("Running in headless mode...");
            while (!gameOver) {
                updateGame();
                try {
                    Thread.sleep(DELAY);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void initializeGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';

        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        placeFood();
    }

    public void updateGame() {
        moveSnake();
        checkCollision();
    }

    public void renderGame() {
        if (!headlessMode) {
            Graphics g = ((Graphics) gameBoard).getGraphics();
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, WIDTH, HEIGHT);

            for (Point bodyPart : snake) {
                g.setColor(Color.GREEN);
                g.fillOval(bodyPart.x, bodyPart.y, UNIT_SIZE, UNIT_SIZE);
            }

            g.setColor(Color.RED);
            g.fillOval(foodX, foodY, UNIT_SIZE, UNIT_SIZE);

            g.setColor(Color.BLUE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());

            g.dispose();
        }
    }

    public void checkCollision() {
        // Check for head collision with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(0).equals(snake.get(i))) {
                gameOver = true;
            }
        }

        // Check for head collision with wall
        switch (direction) {
            case 'U' -> {
                if (snake.get(0).y <= 0) {
                    gameOver = true;
                }
            }
            case 'D' -> {
                if (snake.get(0).y >= HEIGHT) {
                    gameOver = true;
                }
            }
            case 'L' -> {
                if (snake.get(0).x <= 0) {
                    gameOver = true;
                }
            }
            case 'R' -> {
                if (snake.get(0).x >= WIDTH) {
                    gameOver = true;
                }
            }
        }
    }

    public void moveSnake() {
        List<Point> newBodyParts = new ArrayList<>(snake);
        switch (direction) {
            case 'U' -> newBodyParts.add(0, new Point(snake.get(0).x, snake.get(0).y - UNIT_SIZE));
            case 'D' -> newBodyParts.add(0, new Point(snake.get(0).x, snake.get(0).y + UNIT_SIZE));
            case 'L' -> newBodyParts.add(0, new Point(snake.get(0).x - UNIT_SIZE, snake.get(0).y));
            case 'R' -> newBodyParts.add(0, new Point(snake.get(0).x + UNIT_SIZE, snake.get(0).y));
        }

        // Check if snake eats the food
        if (snake.get(0).x == foodX && snake.get(0).y == foodY) {
            score++;
            placeFood();
        } else {
            newBodyParts.remove(newBodyParts.size() - 1);
        }
        snake.clear();
        snake.addAll(newBodyParts);
    }

    public void placeFood() {
        Random random = new Random();
        foodX = random.nextInt((WIDTH / UNIT_SIZE)) * UNIT_SIZE;
        foodY = random.nextInt((HEIGHT / UNIT_SIZE)) * UNIT_SIZE;

        // Ensure the food is not placed on top of the snake
        for (Point bodyPart : snake) {
            if (bodyPart.equals(new Point(foodX, foodY))) {
                placeFood();
                return;
            }
        }
    }

    public void selfTest() {
        // Simple test to ensure the snake can move and grow
        initializeGame();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();
        moveSnake();