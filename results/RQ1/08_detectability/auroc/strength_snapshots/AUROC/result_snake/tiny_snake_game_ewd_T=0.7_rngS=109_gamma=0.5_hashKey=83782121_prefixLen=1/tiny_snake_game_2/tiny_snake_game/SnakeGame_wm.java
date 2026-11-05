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
    private static final int SCALE = 20;
    private static final int DELAY = 150;
    private static final int MAX_SNAKE_LENGTH = BOARD_WIDTH * BOARD_HEIGHT;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final int[] snakeX = new int[MAX_SNAKE_LENGTH];
    private final int[] snakeY = new int[MAX_SNAKE_LENGTH];
    private int snakeLength = 3;
    private int foodX;
    private int foodY;
    private int score = 0;
    private boolean gameOver = false;
    private boolean running = false;
    private char direction = 'R';
    private Timer timer;
    private final Random random = new Random();

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        startGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Run self-test
        if (!game.selfTest()) {
            System.err.println("Self-test failed.");
            System.exit(-1);
        }
    }

    public void startGame() {
        placeFood();
        running = true;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    public void updateGame() {
        if (running) {
            moveSnake(direction);
            checkCollision();
            if (snakeX[0] == foodX && snakeY[0] == foodY) {
                snakeLength++;
                score++;
                placeFood();
            }
        }
    }

    public void renderGame(Graphics g) {
        if (running) {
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

            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * SCALE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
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
            snakeX[i] = snakeX[i - 1];
            snakeY[i] = snakeY[i - 1];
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
    }

    public void gameOver(Graphics g) {
        // Game Over text
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 75));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH * SCALE - metrics1.stringWidth("Game Over")) / 2, BOARD_HEIGHT * SCALE / 2);

        // Score text
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (BOARD_WIDTH * SCALE - metrics2.stringWidth("Score: " + score)) / 2, BOARD_HEIGHT * SCALE / 2 + g.getFont().getSize());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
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

    public boolean selfTest() {
        // Initialize test scenario
        snakeX[0] = 5;
        snakeY[0] = 5;
        snakeX[1] = 4;
        snakeY[1] = 5;
        snakeX[2] = 3;
        snakeY[2] = 5;
        snakeLength = 3;
        foodX = 6;
        foodY = 5;
        direction = 'R';

        // Test moving right
        moveSnake(direction);
        if (snakeX[0] != 6 || snakeY[0] != 5) return false;

        // Test eating food
        updateGame();
        if (snakeLength != 4 || score != 1) return false;

        // Test collision with wall
        snakeX[0] = BOARD_WIDTH - 1;
        snakeY[0] = 5;
        direction = 'R';
        updateGame();
        if (running) return false;

        // Reset state
        snakeX[0] = 5;
        snakeY[0] = 5;
        snakeX[1] = 4;
        snakeY[1] = 5;
        snakeX[2] = 3;
        snakeY[2] = 5;
        snakeLength = 3;
        foodX = 6;
        foodY = 5;
        direction = 'R';
        running = true;
        score = 0;

        // Test collision with self
        snakeX[3] = 6;
        snakeY[3] = 5;
        snakeLength = 4;
        direction = 'R';
        updateGame();
        if (running) return false;

        return true;
    }
}