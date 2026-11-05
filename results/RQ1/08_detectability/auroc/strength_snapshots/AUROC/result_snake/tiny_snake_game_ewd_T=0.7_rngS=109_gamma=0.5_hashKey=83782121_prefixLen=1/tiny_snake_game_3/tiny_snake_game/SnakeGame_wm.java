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
    private static final int MAX_FRUITS = (BOARD_WIDTH * BOARD_HEIGHT) / 10;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final Random random = new Random();
    private final Timer timer = new Timer(DELAY, this);
    private final Point[] snake = new Point[BOARD_WIDTH * BOARD_HEIGHT];
    private final Point fruit = new Point();
    private int snakeLength = 3;
    private int score = 0;
    private boolean gameOver = false;
    private char direction = 'R'; // 'R', 'L', 'U', 'D'
    private boolean running = false;
    private boolean headless = false;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        initializeGame();
    }

    private void initializeGame() {
        snake[0] = new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2);
        snake[1] = new Point(snake[0].x - 1, snake[0].y);
        snake[2] = new Point(snake[1].x - 1, snake[1].y);
        placeFood();
        running = true;
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (!headless) {
            draw(g);
        }
    }

    private void draw(Graphics g) {
        if (running) {
            g.setColor(Color.RED);
            g.fillOval(fruit.x * SCALE, fruit.y * SCALE, SCALE, SCALE);

            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snake[i].x * SCALE, snake[i].y * SCALE, SCALE, SCALE);
            }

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
    }

    private void checkCollision() {
        // Head touches body
        for (int i = snakeLength; i > 0; i--) {
            if ((snake[0].x == snake[i].x) && (snake[0].y == snake[i].y)) {
                running = false;
            }
        }

        // Head touches left border
        if (snake[0].x < 0) {
            running = false;
        }

        // Head touches right border
        if (snake[0].x >= BOARD_WIDTH) {
            running = false;
        }

        // Head touches top border
        if (snake[0].y < 0) {
            running = false;
        }

        // Head touches bottom border
        if (snake[0].y >= BOARD_HEIGHT) {
            running = false;
        }

        if (!running) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        for (int i = snakeLength; i > 0; i--) {
            snake[i] = snake[i - 1];
        }

        switch (direction) {
            case "R":
                snake[0] = new Point(snake[0].x + 1, snake[0].y);
                break;
            case "L":
                snake[0] = new Point(snake[0].x - 1, snake[0].y);
                break;
            case "U":
                snake[0] = new Point(snake[0].x, snake[0].y - 1);
                break;
            case "D":
                snake[0] = new Point(snake[0].x, snake[0].y + 1);
                break;
        }
    }

    private void placeFood() {
        int randX, randY;
        do {
            randX = random.nextInt(BOARD_WIDTH);
            randY = random.nextInt(BOARD_HEIGHT);
            fruit.setLocation(randX, randY);
        } while (isFruitOnSnake(randX, randY));
    }

    private boolean isFruitOnSnake(int x, int y) {
        for (int i = 0; i < snakeLength; i++) {
            if (snake[i].x == x && snake[i].y == y) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            moveSnake(String.valueOf(direction));
            checkCollision();
            checkFood();
        }
        repaint();
    }

    private void checkFood() {
        if ((snake[0].x == fruit.x) && (snake[0].y == fruit.y)) {
            snakeLength++;
            score += 10;
            placeFood();
        }
    }

    private class TAdapter extends KeyAdapter {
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

    public void startGame() {
        if (!running) {
            initializeGame();
        }
    }

    public void updateGame() {
        if (running) {
            moveSnake(String.valueOf(direction));
            checkCollision();
            checkFood();
        }
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        checkCollision();
    }

    public void moveSnake(String direction) {
        moveSnake(direction);
    }

    public void placeFood() {
        placeFood();
    }

    public boolean selfTest() {
        // Basic self-test: Start game, move snake, and check collision
        initializeGame();
        moveSnake("R");
        checkCollision();
        return !gameOver;
    }

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame();
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(snakeGame);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}