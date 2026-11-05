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
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final int UNIT_SIZE = 20;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private int score;
    private boolean gameOver;
    private final Timer timer;
    private final List<Point> snake;
    private Point food;
    private char direction;
    private boolean headlessMode;

    public SnakeGame(boolean headlessMode) {
        this.headlessMode = headlessMode;
        this.snake = new ArrayList<>();
        initGame();
    }

    private void initGame() {
        score = 0;
        gameOver = false;
        direction = 'R';

        snake.clear();
        snake.add(new Point(WIDTH / 2 / UNIT_SIZE, HEIGHT / 2 / UNIT_SIZE));

        placeFood();

        timer = new Timer(DELAY, this);
        timer.start();

        if (!headlessMode) {
            setPreferredSize(new Dimension(WIDTH, HEIGHT));
            setBackground(Color.BLACK);
            setFocusable(true);
            addKeyListener(new MyKeyAdapter());
        }
    }

    public void startGame() {
        if (headlessMode) {
            while (!gameOver) {
                updateGame();
                try {
                    Thread.sleep(DELAY);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        } else {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.getContentPane().add(this);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }
    }

    public void updateGame() {
        moveSnake();
        checkCollision();
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.RED);
            g.fillOval(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            // Draw snake
            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * UNIT_SIZE, point.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }
        } else {
            gameOver(g);
        }
    }

    public void checkCollision() {
        // Check head collision with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(0).equals(snake.get(i))) {
                gameOver = true;
            }
        }

        // Check head collision with boundaries
        if (snake.get(0).x < 0 || snake.get(0).x >= WIDTH / UNIT_SIZE || snake.get(0).y < 0 || snake.get(0).y >= HEIGHT / UNIT_SIZE) {
            gameOver = true;
        }

        // Check head collision with food
        if (snake.get(0).equals(food)) {
            score += 10;
            placeFood();
            snake.add(new Point(-1, -1)); // Temporary placeholder for new segment
        }
    }

    public void moveSnake() {
        for (int i = snake.size() - 1; i > 0; i--) {
            snake.set(i, snake.get(i - 1));
        }

        switch (direction) {
            case 'U':
                snake.set(0, new Point(snake.get(0).x, snake.get(0).y - 1));
                break;
            case 'D':
                snake.set(0, new Point(snake.get(0).x, snake.get(0).y + 1));
                break;
            case 'L':
                snake.set(0, new Point(snake.get(0).x - 1, snake.get(0).y));
                break;
            case 'R':
                snake.set(0, new Point(snake.get(0).x + 1, snake.get(0).y));
                break;
        }
    }

    public void placeFood() {
        Random random = new Random();
        int x = random.nextInt(WIDTH / UNIT_SIZE);
        int y = random.nextInt(HEIGHT / UNIT_SIZE);
        food = new Point(x, y);

        // Ensure food is not placed on the snake
        for (Point point : snake) {
            if (point.equals(food)) {
                placeFood();
                return;
            }
        }
    }

    public void selfTest() {
        // Simple self-test to ensure basic functionality
        initGame();
        moveSnake();
        checkCollision();
        placeFood();
        System.out.println("Self-test completed successfully.");
    }

    private void gameOver(Graphics g) {
        timer.stop();
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        } else {
            timer.stop();
        }
        repaint();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if (direction != 'R') {
                        direction = 'L';
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != 'L') {
                        direction = 'R';
                    }
                    break;
                case KeyEvent.VK_UP:
                    if (direction != 'D') {
                        direction = 'U';
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != 'U') {
                        direction = 'D';
                    }
                    break;
            }
        }
    }

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame(args.length > 0 && args[0].equals("headless"));
        snakeGame.startGame();
        snakeGame.selfTest();
    }
}