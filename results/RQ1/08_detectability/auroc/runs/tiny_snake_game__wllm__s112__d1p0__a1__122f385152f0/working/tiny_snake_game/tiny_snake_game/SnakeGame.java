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

public class SnakeGame {
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;
    private static final int DOT_SIZE = 20;
    private static final int ALL_DOTS = BOARD_WIDTH * BOARD_HEIGHT;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private boolean inGraphicsMode;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.initGame();
        });
    }

    public void initGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';

        snake.add(new Point(5, 5));
        placeFood();

        if (inGraphicsMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.addKeyListener(new TAdapter());
            frame.add(this);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            timer = new Timer(DELAY, new GameCycle());
            timer.start();
        } else {
            // Headless mode initialization
            startGame();
        }
    }

    public void startGame() {
        while (!gameOver) {
            updateGame();
            try {
                Thread.sleep(DELAY);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        selfTest();
    }

    public void updateGame() {
        if (!gameOver) {
            checkCollision();
            moveSnake(direction);
            if (snake.get(0).equals(food)) {
                score++;
                placeFood();
            }
        }
    }

    public void renderGame() {
        // This method is used for graphics rendering
        repaint();
    }

    public void checkCollision() {
        Point head = snake.get(0);
        for (int i = snake.size() - 1; i > 0; i--) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
    }

    public void moveSnake(String direction) {
        Point head = snake.get(0);
        Point newHead = new Point(head.x, head.y);

        switch (direction) {
            case "UP":
                newHead.y--;
                break;
            case "DOWN":
                newHead.y++;
                break;
            case "LEFT":
                newHead.x--;
                break;
            case "RIGHT":
                newHead.x++;
                break;
        }

        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        Random random = new Random();
        int x = random.nextInt(RAND_POS) + 1;
        int y = random.nextInt(RAND_POS) + 1;

        food = new Point(x, y);
        for (Point segment : snake) {
            if (segment.equals(food)) {
                placeFood();
            }
        }
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        snake.clear();
        snake.add(new Point(5, 5));
        direction = "RIGHT";
        moveSnake(direction);
        if (!snake.get(0).equals(new Point(6, 5))) {
            return false;
        }
        direction = "DOWN";
        moveSnake(direction);
        if (!snake.get(0).equals(new Point(6, 6))) {
            return false;
        }
        return true;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (!gameOver) {
            draw(g);
        } else {
            gameOverMessage(g);
        }
    }

    private void draw(Graphics g) {
        if (food != null) {
            g.setColor(Color.RED);
            g.fillRect(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
        }

        for (Point segment : snake) {
            g.setColor(Color.BLUE);
            g.fillRect(segment.x * DOT_SIZE, segment.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
        }

        Toolkit.getDefaultToolkit().sync();
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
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

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!gameOver) {
                updateGame();
                renderGame();
            } else {
                timer.stop();
            }
        }
    }
}