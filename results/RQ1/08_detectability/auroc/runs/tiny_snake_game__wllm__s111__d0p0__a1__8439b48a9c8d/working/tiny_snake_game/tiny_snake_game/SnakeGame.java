package com.example;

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
    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private Timer timer;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setBackground(Color.black);
            frame.setSize(300, 300);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);

            // Headless mode check (for testing purposes)
            if (GraphicsEnvironment.isHeadless()) {
                System.out.println("Running in headless mode.");
                game.selfTest();
            } else {
                game.startGame();
            }
        });
    }

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);
        setPreferredSize(new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE));

        snake.clear();
        snake.add(new Point(50, 50));
        locateFood();
        score = 0;
        gameOver = false;

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            drawFood(g);
            drawSnake(g);

            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOverMessage(g);
        }
    }

    private void drawSnake(Graphics g) {
        for (Point point : snake) {
            g.setColor(Color.green);
            g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.red);
        g.fillOval(food.x, food.y, DOT_SIZE, DOT_SIZE);
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkCollision();
            moveSnake();
            locateFood();
            updateGame();
        } else {
            timer.stop();
        }
        repaint();
    }

    private void checkCollision() {
        // Check if the snake hits the boundary
        if (snake.get(0).x >= BOARD_WIDTH * DOT_SIZE || snake.get(0).x < 0 ||
            snake.get(0).y >= BOARD_HEIGHT * DOT_SIZE || snake.get(0).y < 0) {
            gameOver = true;
        }

        // Check if the snake hits itself
        for (int z = 1; z < snake.size(); z++) {
            if ((snake.get(z).x == snake.get(0).x) && (snake.get(z).y == snake.get(0).y)) {
                gameOver = true;
            }
        }
    }

    private void moveSnake() {
        Point head = new Point(snake.get(0));
        if (leftDirection) {
            head.x -= DOT_SIZE;
        }
        if (rightDirection) {
            head.x += DOT_SIZE;
        }
        if (upDirection) {
            head.y -= DOT_SIZE;
        }
        if (downDirection) {
            head.y += DOT_SIZE;
        }

        snake.add(0, head);
        if (!head.equals(food)) {
            snake.remove(snake.size() - 1);
        } else {
            score++;
        }
    }

    private void locateFood() {
        Random rand = new Random();
        int r = rand.nextInt(RAND_POS);
        food = new Point((r * DOT_SIZE), (r * DOT_SIZE));

        // Ensure food is not placed on the snake
        while (snake.contains(food)) {
            r = rand.nextInt(RAND_POS);
            food = new Point((r * DOT_SIZE), (r * DOT_SIZE));
        }
    }

    private void updateGame() {
        if (snake.get(0).equals(food)) {
            placeFood();
        }
    }

    private void placeFood() {
        locateFood();
    }

    private void selfTest() {
        // Basic self-test to ensure the game logic works
        initGame();
        moveSnake();
        checkCollision();

        // Simple test to check if snake grows when eating food
        snake.clear();
        snake.add(new Point(50, 50));
        food = new Point(60, 50);
        moveSnake();
        if (snake.size() != 2) {
            System.out.println("Self-test failed: Snake did not grow after eating food.");
            return;
        }

        // Test collision detection
        snake.clear();
        snake.add(new Point(0, 0));
        moveSnake();
        if (!gameOver) {
            System.out.println("Self-test failed: Collision not detected at boundaries.");
            return;
        }

        System.out.println("Self-test passed.");
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!rightDirection)) {
                leftDirection = true;
                upDirection = false;
                downDirection = false;
            }

            if ((key == KeyEvent.VK_RIGHT) && (!leftDirection)) {
                rightDirection = true;
                upDirection = false;
                downDirection = false;
            }

            if ((key == KeyEvent.VK_UP) && (!downDirection)) {
                upDirection = true;
                rightDirection = false;
                leftDirection = false;
            }

            if ((key == KeyEvent.VK_DOWN) && (!upDirection)) {
                downDirection = true;
                rightDirection = false;
                leftDirection = false;
            }
        }
    }
}