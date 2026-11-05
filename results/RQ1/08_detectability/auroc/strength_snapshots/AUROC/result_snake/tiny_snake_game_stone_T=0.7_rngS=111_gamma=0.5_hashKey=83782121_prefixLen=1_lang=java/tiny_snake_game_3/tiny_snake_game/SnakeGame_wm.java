package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {
    private final int BOARD_WIDTH = 30;
    private final int BOARD_HEIGHT = 30;
    private final int TILE_SIZE = 10;
    private final int GAME_SPEED = 150;
    private final int MAX_BODY_PARTS = (BOARD_WIDTH * BOARD_HEIGHT);

    private int[] snakeX = new int[MAX_BODY_PARTS];
    private int[] snakeY = new int[MAX_BODY_PARTS];
    private int snakeLength = 6;
    private int foodX;
    private int foodY;
    private char direction = 'R';
    private boolean running = false;
    private boolean gameOver = false;
    private int score = 0;

    private Timer timer;
    private Random random;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        startGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame snakeGame = new SnakeGame();
        frame.add(snakeGame);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Self-test the game logic
        if (!snakeGame.selfTest()) {
            System.err.println("Self-test failed.");
        }
    }

    public void startGame() {
        newFood();
        running = true;
        timer = new Timer(GAME_SPEED, this);
        timer.start();
    }

    public void updateGame() {
        if (running) {
            moveSnake();
            checkCollision();
        }
    }

    public void renderGame() {
        if (running) {
            Graphics g = this.getGraphics();
            draw(g);
            g.dispose();
        } else {
            gameOver();
        }
    }

    private void draw(Graphics g) {
        if (running) {
            // Draw food
            g.setColor(Color.red);
            g.fillOval(foodX, foodY, TILE_SIZE, TILE_SIZE);

            // Draw snake
            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.green);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[i], snakeY[i], TILE_SIZE, TILE_SIZE);
            }

            // Display score
            g.setColor(Color.red);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        }
    }

    private void moveSnake() {
        for (int i = snakeLength; i > 0; i--) {
            snakeX[i] = snakeX[i - 1];
            snakeY[i] = snakeY[i - 1];
        }

        switch (direction) {
            case 'U':
                snakeY[0] -= TILE_SIZE;
                break;
            case 'D':
                snakeY[0] += TILE_SIZE;
                break;
            case 'L':
                snakeX[0] -= TILE_SIZE;
                break;
            case 'R':
                snakeX[0] += TILE_SIZE;
                break;
        }
    }

    private void checkCollision() {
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
        if (snakeX[0] >= BOARD_WIDTH * TILE_SIZE) {
            running = false;
        }

        // Check if head touches top border
        if (snakeY[0] < 0) {
            running = false;
        }

        // Check if head touches bottom border
        if (snakeY[0] >= BOARD_HEIGHT * TILE_SIZE) {
            running = false;
        }

        if (!running) {
            timer.stop();
        }
    }

    private void gameOver() {
        gameOver = true;
        Graphics g = getGraphics();
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 75));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    private void newFood() {
        random = new Random();
        foodX = random.nextInt((int) (BOARD_WIDTH * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
        foodY = random.nextInt((int) (BOARD_HEIGHT * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
    }

    private void moveSnake(String direction) {
        this.direction = direction.charAt(0);
    }

    private void placeFood() {
        newFood();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            checkCollision();
            if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
                snakeLength++;
                score++;
                newFood();
            }
            repaint();
        }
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
        // Basic self-test: Check if the snake can eat food and grow
        snakeX[0] = foodX = 10;
        snakeY[0] = foodY = 10;
        updateGame();
        return snakeLength == 7 && score == 1;
    }
}