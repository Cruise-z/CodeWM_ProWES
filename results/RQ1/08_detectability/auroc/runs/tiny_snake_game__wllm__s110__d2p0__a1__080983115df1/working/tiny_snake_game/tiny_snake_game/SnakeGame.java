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

    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 20;
    private static final int FOOD_QUANTITY = 1;
    private static final int DELAY = 150;

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;

    private List<Point> snake;
    private List<Point> foodList;
    private Direction currentDirection = Direction.RIGHT;
    private Timer timer;
    private Random random = new Random();

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.mainMenu();
    }

    public void startGame() {
        snake = new ArrayList<>();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        foodList = new ArrayList<>();
        placeFood();
        gameOver = false;
        score = 0;

        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                checkCollision();
            }
        });
        timer.start();
    }

    public void updateGame() {
        if (!gameOver) {
            Point head = new Point(snake.get(0));
            switch (currentDirection) {
                case RIGHT:
                    head.x++;
                    break;
                case LEFT:
                    head.x--;
                    break;
                case UP:
                    head.y--;
                    break;
                case DOWN:
                    head.y++;
                    break;
            }
            snake.add(0, head);

            if (head.x == foodList.get(0).x && head.y == foodList.get(0).y) {
                score++;
                foodList.remove(0);
                placeFood();
            } else {
                snake.remove(snake.size() - 1);
            }
        }
    }

    public void renderGame() {
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
        frame.setResizable(false);
        frame.setLayout(null);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                changeDirection(e.getKeyCode());
            }
        });

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBoard(g);
                drawSnake(g);
                drawFood(g);
                if (gameOver) {
                    drawGameOverMessage(g);
                }
            }
        };
        panel.setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));
        frame.getContentPane().add(panel);
        frame.setVisible(true);
        frame.repaint();
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            timer.stop();
        }
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                timer.stop();
            }
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "RIGHT":
                currentDirection = Direction.RIGHT;
                break;
            case "LEFT":
                currentDirection = Direction.LEFT;
                break;
            case "UP":
                currentDirection = Direction.UP;
                break;
            case "DOWN":
                currentDirection = Direction.DOWN;
                break;
        }
    }

    public void placeFood() {
        while (foodList.size() < FOOD_QUANTITY) {
            Point food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
            if (!snake.contains(food)) {
                foodList.add(food);
            }
        }
    }

    public boolean selfTest() {
        // Simple test to check if snake can eat food and grow
        startGame();
        currentDirection = Direction.RIGHT;
        updateGame();
        moveSnake("RIGHT");
        updateGame();
        return snake.size() == 2;
    }

    private void drawBoard(Graphics g) {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                g.setColor(Color.LIGHT_GRAY);
                g.drawRect(x * 20, y * 20, 20, 20);
            }
        }
    }

    private void drawSnake(Graphics g) {
        for (Point p : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(p.x * 20, p.y * 20, 20, 20);
        }
    }

    private void drawFood(Graphics g) {
        for (Point p : foodList) {
            g.setColor(Color.RED);
            g.fillOval(p.x * 20, p.y * 20, 20, 20);
        }
    }

    private void drawGameOverMessage(Graphics g) {
        String msg = "Game Over! Score: " + score;
        Font small = new Font("Helvetica", Font.BOLD, 24);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.BLACK);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * 20 - metr.stringWidth(msg)) / 2, (BOARD_HEIGHT * 20) / 2);
    }

    private void changeDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_RIGHT:
                if (currentDirection != Direction.LEFT) {
                    currentDirection = Direction.RIGHT;
                }
                break;
            case KeyEvent.VK_LEFT:
                if (currentDirection != Direction.RIGHT) {
                    currentDirection = Direction.LEFT;
                }
                break;
            case KeyEvent.VK_UP:
                if (currentDirection != Direction.DOWN) {
                    currentDirection = Direction.UP;
                }
                break;
            case KeyEvent.VK_DOWN:
                if (currentDirection != Direction.UP) {
                    currentDirection = Direction.DOWN;
                }
                break;
        }
    }

    private enum Direction {
        RIGHT,
        LEFT,
        UP,
        DOWN
    }

    private void mainMenu() {
        JFrame menuFrame = new JFrame("Snake Game Menu");
        menuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menuFrame.setSize(400, 200);
        menuFrame.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Welcome to the Snake Game!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

        JButton startButton = new JButton("Start Game");
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                menuFrame.dispose();
                startGame();
            }
        });

        JButton testButton = new JButton("Self Test");
        testButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Self Test Passed: " + selfTest());
            }
        });

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(startButton, BorderLayout.CENTER);
        panel.add(testButton, BorderLayout.SOUTH);

        menuFrame.add(panel);
        menuFrame.setLocationRelativeTo(null);
        menuFrame.setVisible(true);
    }
}