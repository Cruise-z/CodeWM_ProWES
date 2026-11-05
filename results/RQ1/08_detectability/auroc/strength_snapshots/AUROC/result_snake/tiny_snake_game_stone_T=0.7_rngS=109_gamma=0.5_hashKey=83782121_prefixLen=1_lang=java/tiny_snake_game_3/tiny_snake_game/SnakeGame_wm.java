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
    private static final int SCALE = 15;
    private static final int DELAY = 140;
    private static final int MAX_FRUITS = 15;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final int[] snakeX = new int[MAX_FRUITS * MAX_FRUITS];
    private final int[] snakeY = new int[MAX_FRUITS * MAX_FRUITS];
    private int snakeLength;
    private int fruitX;
    private int fruitY;
    private char direction = 'R';
    private boolean running = false;
    private boolean gameOver = false;
    private int score = 0;
    private Timer timer;
    private Random random;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initGame();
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
        snakeGame.selfTest(); // Self-test to ensure functionality
    }

    public void startGame() {
        snakeLength = 3;
        direction = 'R';
        running = true;
        score = 0;

        random = new Random();
        placeFruit();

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
        if (direction == 'R') snakeX[0]++;
        if (direction == 'L') snakeX[0]--;
        if (direction == 'U') snakeY[0]--;
        if (direction == 'D') snakeY[0]++;

        for (int i = snakeLength; i > 0; i--) {
            snakeX[i] = snakeX[(i - 1)];
            snakeY[i] = snakeY[(i - 1)];
        }

        if (snakeX[0] == fruitX && snakeY[0] == fruitY) {
            snakeLength++;
            score += 10;
            placeFruit();
        }
    }

    public void renderGame(Graphics g) {
        if (running) {
            g.setColor(Color.RED);
            g.fillOval(fruitX * SCALE, fruitY * SCALE, SCALE, SCALE);

            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[i] * SCALE, snakeY[i] * SCALE, SCALE, SCALE);
            }

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * SCALE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    public void checkCollision() {
        for (int i = snakeLength; i > 0; i--) {
            if ((i > 4) && (snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                running = false;
            }
        }

        if (snakeX[0] < 0 || snakeX[0] >= BOARD_WIDTH || snakeY[0] < 0 || snakeY[0] >= BOARD_HEIGHT) {
            running = false;
        }

        if (!running) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        this.direction = direction.charAt(0);
    }

    public void placeFruit() {
        fruitX = random.nextInt((int) (BOARD_WIDTH));
        fruitY = random.nextInt((int) (BOARD_HEIGHT));

        for (int i = bodyParts; i > 0; i--) {
            if ((fruitX == x[i]) && (fruitY == y[i])) {
                placeFruit();
            }
        }
    }

    public void gameOver(Graphics g) {
        gameOver = true;
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 75));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH * SCALE - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * SCALE / 2);

        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (BOARD_WIDTH * SCALE - metrics.stringWidth("Score: " + score)) / 2, BOARD_HEIGHT * SCALE / 2 + g.getFont().getSize());
    }

    public boolean selfTest() {
        // Basic self-test: Check if the snake can grow when eating a fruit
        snakeLength = 1;
        snakeX[0] = 5;
        snakeY[0] = 5;
        fruitX = 6;
        fruitY = 5;
        updateGame();
        if (snakeLength != 2) {
            System.err.println("Self-test failed: Snake did not grow after eating fruit.");
            return false;
        }

        // Basic self-test: Check collision with wall
        snakeX[0] = -1;
        snakeY[0] = 5;
        checkCollision();
        if (running) {
            System.err.println("Self-test failed: Collision with wall not detected.");
            return false;
        }

        System.out.println("Self-test passed successfully.");
        return true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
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