package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int TILE_SIZE = 15;
    private static final int DELAY = 140;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int MAX_SCORE = (BOARD_WIDTH * BOARD_HEIGHT) - INITIAL_SNAKE_LENGTH;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final Random random = new Random();
    private final Timer timer = new Timer(DELAY, this);
    private final Point[] snake = new Point[MAX_SCORE];
    private Point food;
    private int score;
    private boolean gameOver;
    private boolean running;
    private char direction;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame snakeGame = new SnakeGame();
        frame.add(snakeGame);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void startGame() {
        running = true;
        placeFood();
        timer.start();
    }

    public void updateGame() {
        if (!running) {
            return;
        }

        moveSnake(direction);
        checkCollision();
        if (snake[0].equals(food)) {
            score++;
            placeFood();
        }
    }

    public void renderGame() {
        if (gameOver) {
            drawGameOver();
            return;
        }

        Graphics g = getGraphics();
        drawBackground(g);
        drawSnake(g);
        drawFood(g);
        drawScore(g);
        g.dispose();
    }

    public void checkCollision() {
        // Check if snake collides with itself
        for (int i = snake.length - 1; i > 0; i--) {
            if ((snake[0].x == snake[i].x) && (snake[0].y == snake[i].y)) {
                gameOver = true;
            }
        }

        // Check if snake collides with wall
        if (snake[0].x < 0 || snake[0].x >= BOARD_WIDTH || snake[0].y < 0 || snake[0].y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(char direction) {
        for (int i = snake.length - 1; i > 0; i--) {
            snake[i] = new Point(snake[i - 1]);
        }

        switch (direction) {
            case 'U':
                snake[0] = new Point(snake[0].x, snake[0].y - 1);
                break;
            case 'D':
                snake[0] = new Point(snake[0].x, snake[0].y + 1);
                break;
            case 'L':
                snake[0] = new Point(snake[0].x - 1, snake[0].y);
                break;
            case 'R':
                snake[0] = new Point(snake[0].x + 1, snake[0].y);
                break;
        }
    }

    public void placeFood() {
        int foodX, foodY;
        do {
            foodX = random.nextInt(BOARD_WIDTH);
            foodY = random.nextInt(BOARD_HEIGHT);
            food = new Point(foodX, foodY);
        } while (isFoodOnSnake(food));
    }

    private boolean isFoodOnSnake(Point point) {
        for (Point bodyPart : snake) {
            if (bodyPart != null && bodyPart.equals(point)) {
                return true;
            }
        }
        return false;
    }

    public boolean selfTest() {
        // Basic self-test: Initialize game, move snake, and place food
        initializeGame();
        updateGame(); // Should not cause game over initially
        if (gameOver) {
            return false;
        }

        // Test collision with wall
        snake[0] = new Point(-1, 0); // Move snake outside the board
        checkCollision();
        if (!gameOver) {
            return false;
        }

        // Reset game state
        initializeGame();
        updateGame(); // Should not cause game over initially
        if (gameOver) {
            return false;
        }

        // Test collision with self
        snake[0] = new Point(snake[1].x, snake[1].y); // Place snake head on body part
        checkCollision();
        if (!gameOver) {
            return false;
        }

        return true;
    }

    private void initializeGame() {
        score = 0;
        gameOver = false;
        running = true;
        direction = 'R';

        snake[0] = new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2);
        for (int i = 1; i < INITIAL_SNAKE_LENGTH; i++) {
            snake[i] = new Point(snake[i - 1].x - 1, snake[i - 1].y);
        }

        placeFood();
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.DARK_GRAY);
        for (int i = 0; i < BOARD_WIDTH; i++) {
            for (int j = 0; j < BOARD_HEIGHT; j++) {
                g.fillRect(i * TILE_SIZE, j * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }
        }
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.GREEN);
        for (Point bodyPart : snake) {
            if (bodyPart != null) {
                g.fillOval(bodyPart.x * TILE_SIZE, bodyPart.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
    }

    private void drawGameOver() {
        Graphics g = getGraphics();
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
        g.dispose();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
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
}