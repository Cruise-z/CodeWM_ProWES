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
    private int score;
    private boolean gameOver;
    private int snakeLength;
    private int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int foodX;
    private int foodY;
    private char direction;
    private Timer timer;
    private boolean running;
    private boolean headlessMode;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void startGame() {
        snakeLength = 3;
        gameOver = false;
        running = true;
        direction = 'R';
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            checkCollision();
        }
        repaint();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(direction);
            checkFood();
        }
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            drawFood(g);
            drawSnake(g);
            drawScore(g);
        } else {
            drawGameOver(g);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(foodX * TILE_SIZE, foodY * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.GREEN);
        for (int i = 0; i < snakeLength; i++) {
            g.fillRect(snakeX[i] * TILE_SIZE, snakeY[i] * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }
    }

    private void drawScore(Graphics g) {
        String msg = "Score: " + score;
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);
        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metr.stringWidth(msg)) / 2, TILE_SIZE);
    }

    private void drawGameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);
        g.setColor(Color.RED);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    private void checkCollision() {
        // Check if snake collides with itself
        for (int i = snakeLength; i > 0; i--) {
            if ((i > 4) && (snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                gameOver = true;
            }
        }

        // Check if snake collides with the wall
        if (snakeX[0] >= BOARD_WIDTH || snakeX[0] < 0 || snakeY[0] >= BOARD_HEIGHT || snakeY[0] < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(char direction) {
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

    private void checkFood() {
        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    public void placeFood() {
        Random rand = new Random();
        foodX = rand.nextInt((int) (BOARD_WIDTH));
        foodY = rand.nextInt((int) (BOARD_HEIGHT));
    }

    public boolean selfTest() {
        // Basic self-test: Start game, move snake, and check collision
        startGame();
        moveSnake('R');
        checkCollision();
        return !gameOver;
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private void initGame() {
        snakeX[0] = 5;
        snakeY[0] = 5;
        for (int i = 1; i < snakeLength; i++) {
            snakeX[i] = snakeX[0] - i;
            snakeY[i] = snakeY[0];
        }
    }
}