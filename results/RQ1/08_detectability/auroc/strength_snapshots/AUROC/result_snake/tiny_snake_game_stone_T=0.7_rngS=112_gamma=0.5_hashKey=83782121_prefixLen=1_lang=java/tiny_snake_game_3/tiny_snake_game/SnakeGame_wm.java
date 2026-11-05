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
    private static final int SCALE = 10;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score;
    private boolean gameOver;
    private final Timer timer;
    private final Random random;
    private final int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private final int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int snakeLength;
    private int foodX;
    private int foodY;
    private char direction;
    private boolean running;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
        timer = new Timer(DELAY, this);
        random = new Random();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame snakeGame = new SnakeGame();
        frame.add(snakeGame);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        snakeGame.startGame();
        snakeGame.selfTest(); // Run self-test after starting the game
    }

    public void startGame() {
        snakeLength = 3;
        gameOver = false;
        running = true;
        direction = 'R';
        placeFood();
        timer.start();
    }

    public void updateGame() {
        if (running) {
            checkCollision();
            moveSnake(direction);
            if (snakeX[0] == foodX && snakeY[0] == foodY) {
                snakeLength++;
                score++;
                placeFood();
            }
        }
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.RED);
            g.fillOval(foodX * SCALE, foodY * SCALE, SCALE, SCALE);

            // Draw snake
            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[i] * SCALE, snakeY[i] * SCALE, SCALE, SCALE);
            }

            // Display score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * SCALE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());

        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 75));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH * SCALE - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * SCALE / 2);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (BOARD_WIDTH * SCALE - metrics.stringWidth("Score: " + score)) / 2, BOARD_HEIGHT * SCALE / 2 + g.getFont().getSize());
    }

    public void checkCollision() {
        // Check if head collides with body
        for (int i = snakeLength; i > 0; i--) {
            if ((snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                running = false;
            }
        }

        // Check if head touches left border
        if (snakeX[0] < 0) {
            running = false;
        }

        // Check if head touches right border
        if (snakeX[0] >= BOARD_WIDTH) {
            running = false;
        }

        // Check if head touches top border
        if (snakeY[0] < 0) {
            running = false;
        }

        // Check if head touches bottom border
        if (snakeY[0] >= BOARD_HEIGHT) {
            running = false;
        }

        if (!running) {
            timer.stop();
            gameOver = true;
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
    }

    public void placeFood() {
        foodX = random.nextInt((int) (BOARD_WIDTH));
        foodY = random.nextInt((int) (BOARD_HEIGHT));

        // Ensure food does not spawn on snake
        for (int i = snakeLength; i > 0; i--) {
            if (foodX == snakeX[i] && foodY == snakeY[i]) {
                placeFood();
            }
        }
    }

    public void selfTest() {
        // Basic self-test to ensure game components are initialized correctly
        assert !gameOver : "Game should not be over initially.";
        assert timer != null : "Timer should be initialized.";
        assert random != null : "Random should be initialized.";
        assert snakeX.length == BOARD_WIDTH * BOARD_HEIGHT : "Snake X array length mismatch.";
        assert snakeY.length == BOARD_HEIGHT * BOARD_WIDTH : "Snake Y array length mismatch.";
        System.out.println("Self-test passed.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
        }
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

    private void initializeGame() {
        snakeX[0] = BOARD_WIDTH / 2;
        snakeY[0] = BOARD_HEIGHT / 2;
    }
}