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
    private static final int DELAY = 140;
    private static final int TILE_SIZE = 15;
    private static final int ALL_TILES = BOARD_WIDTH * BOARD_HEIGHT;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final int[] snakeX = new int[ALL_TILES];
    private final int[] snakeY = new int[ALL_TILES];

    private int snakeLength;
    private int foodX;
    private int foodY;
    private int score;
    private boolean gameOver;
    private boolean running;
    private char direction;

    private Timer timer;
    private Random random;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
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
            System.exit(1);
        }
    }

    public void startGame() {
        snakeLength = 3;
        score = 0;
        gameOver = false;
        running = true;
        direction = 'R';
        timer = new Timer(DELAY, this);
        timer.start();
        placeFood();
    }

    public void updateGame() {
        if (running) {
            moveSnake(direction);
            checkCollision();
        }
    }

    public void renderGame() {
        if (running) {
            Graphics g = getGraphics();
            draw(g);
            g.dispose();
        } else {
            gameOver();
        }
    }

    public void checkCollision() {
        // Check if snake collides with itself
        for (int i = snakeLength; i > 0; i--) {
            if ((i > 4) && (snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                running = false;
            }
        }

        // Check if snake collides with left or right border
        if (snakeX[0] < 0 || snakeX[0] >= BOARD_WIDTH) {
            running = false;
        }

        // Check if snake collides with top or bottom border
        if (snakeY[0] < 0 || snakeY[0] >= BOARD_HEIGHT) {
            running = false;
        }

        if (!running) {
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
        random = new Random();
        foodX = random.nextInt((int) (BOARD_WIDTH));
        foodY = random.nextInt((int) (BOARD_HEIGHT));
    }

    private void initializeGame() {
        startGame();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (running) {
            // Draw food
            g.setColor(Color.RED);
            g.fillOval(foodX * TILE_SIZE, foodY * TILE_SIZE, TILE_SIZE, TILE_SIZE);

            // Draw snake
            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[i] * TILE_SIZE, snakeY[i] * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }

            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver();
        }
    }

    private void gameOver() {
        gameOver = true;
        Graphics g = getGraphics();
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 75));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH * TILE_SIZE - metrics1.stringWidth("Game Over")) / 2, BOARD_HEIGHT * TILE_SIZE / 2);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics2.stringWidth("Score: " + score)) / 2, BOARD_HEIGHT * TILE_SIZE / 2 + g.getFont().getSize());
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

    public boolean selfTest() {
        // Basic self-test: Start game, move snake, eat food, increase score, and stop game.
        startGame();

        // Move snake right
        moveSnake('R');
        if (snakeX[0] != 1 || snakeY[0] != 0) return false;

        // Place food at position (1, 0)
        foodX = 1;
        foodY = 0;
        moveSnake('R'); // Snake should eat food and grow
        if (snakeLength != 4 || score != 1) return false;

        // Place food at position (2, 0)
        foodX = 2;
        foodY = 0;
        moveSnake('R'); // Snake should eat food and grow
        if (snakeLength != 5 || score != 2) return false;

        // Move snake up
        moveSnake('U');
        if (snakeX[0] != 2 || snakeY[0] != -1) return false; // Snake should go out of bounds and die
        if (running || !gameOver) return false;

        return true;
    }
}