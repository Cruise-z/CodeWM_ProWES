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

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final Random random = new Random();
    private final Timer timer = new Timer(DELAY, this);

    private int snakeX[] = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private int snakeY[] = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int snakeLength = 3;
    private int foodX;
    private int foodY;
    private int score = 0;
    private boolean gameOver = false;
    private char direction = 'R';
    private boolean running = false;
    private boolean headless = false;

    public SnakeGame(boolean headless) {
        this.headless = headless;
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        startGame();
    }

    public static void main(String[] args) {
        boolean headless = "true".equalsIgnoreCase(System.getProperty("headless", "false"));
        JFrame frame = new JFrame("Snake Game");
        SnakeGame snakeGame = new SnakeGame(headless);
        frame.add(snakeGame);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(!headless);
        if (headless) {
            snakeGame.selfTest();
        }
    }

    public void startGame() {
        placeFood();
        running = true;
        timer.start();
    }

    public void updateGame() {
        if (!running) {
            return;
        }

        checkCollision();
        moveSnake(direction);
    }

    public void renderGame() {
        if (gameOver) {
            drawGameOver();
            return;
        }

        if (!running) {
            return;
        }

        if (!headless) {
            Graphics g = getGraphics();
            draw(g);
            g.dispose();
        }
    }

    private void draw(Graphics g) {
        if (foodX >= 0 && foodY >= 0) {
            g.setColor(Color.RED);
            g.fillOval(foodX * TILE_SIZE, foodY * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }

        for (int i = 0; i < snakeLength; i++) {
            if (i == 0) {
                g.setColor(Color.GREEN);
            } else {
                g.setColor(new Color(45, 180, 0));
            }
            g.fillRect(snakeX[i] * TILE_SIZE, snakeY[i] * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
    }

    public void checkCollision() {
        // Check if head collides with body
        for (int i = snakeLength; i > 0; i--) {
            if ((snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                gameOver = true;
            }
        }

        // Check if head touches left border
        if (snakeX[0] < 0) {
            gameOver = true;
        }

        // Check if head touches right border
        if (snakeX[0] >= BOARD_WIDTH) {
            gameOver = true;
        }

        // Check if head touches top border
        if (snakeY[0] < 0) {
            gameOver = true;
        }

        // Check if head touches bottom border
        if (snakeY[0] >= BOARD_HEIGHT) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(char direction) {
        for (int i = snakeLength; i > 0; i--) {
            snakeX[i] = snakeX[(i - 1)];
            snakeY[i] = snakeY[(i - 1)];
        }

        switch (direction) {
            case 'U':
                snakeY[0]--;
                break;
            case 'D':
                snakeY[0]++;
                break;
            case 'L':
                snakeX[0]--;
                break;
            case 'R':
                snakeX[0]++;
                break;
        }

        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    public void placeFood() {
        foodX = random.nextInt((int) (BOARD_WIDTH));
        foodY = random.nextInt((int) (BOARD_HEIGHT));

        for (int i = snakeLength; i > 0; i--) {
            if ((foodX == snakeX[i]) && (foodY == snakeY[i])) {
                placeFood();
            }
        }
    }

    public void selfTest() {
        // Basic self-test: Move snake and check collision with wall
        snakeX[0] = BOARD_WIDTH - 1;
        snakeY[0] = BOARD_HEIGHT - 1;
        direction = 'R';
        updateGame();
        assert gameOver : "Self-test failed: Snake did not collide with the right wall";

        // Reset state
        gameOver = false;
        snakeX[0] = 0;
        snakeY[0] = 0;
        direction = 'L';
        updateGame();
        assert gameOver : "Self-test failed: Snake did not collide with the left wall";

        // Reset state
        gameOver = false;
        snakeX[0] = 0;
        snakeY[0] = 0;
        direction = 'U';
        updateGame();
        assert gameOver : "Self-test failed: Snake did not collide with the top wall";

        // Reset state
        gameOver = false;
        snakeX[0] = 0;
        snakeY[0] = BOARD_HEIGHT - 1;
        direction = 'D';
        updateGame();
        assert gameOver : "Self-test failed: Snake did not collide with the bottom wall";

        System.out.println("Self-test passed successfully!");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            renderGame();
        }
    }

    private void drawGameOver() {
        if (!headless) {
            Graphics g = getGraphics();
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 75));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
            g.dispose();
        }
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != 'R')) {
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != 'L')) {
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (direction != 'D')) {
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != 'U')) {
                direction = 'D';
            }
        }
    }
}