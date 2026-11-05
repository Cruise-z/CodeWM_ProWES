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
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private Timer timer;
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int direction = KeyEvent.VK_RIGHT;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SnakeGame::new);
    }

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        snake.add(new Point(50, 50));
        placeFood();

        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gameOver) {
                    updateGame();
                    renderGame();
                    checkCollision();
                } else {
                    timer.stop();
                }
            }
        });
        timer.start();

        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.addKeyListener(new TAdapter());
        frame.add(new GamePanel());
        frame.setVisible(true);
    }

    public void startGame() {
        // Initialization already handled in initGame()
    }

    public void updateGame() {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case KeyEvent.VK_UP:
                head.y -= DOT_SIZE;
                break;
            case KeyEvent.VK_DOWN:
                head.y += DOT_SIZE;
                break;
            case KeyEvent.VK_LEFT:
                head.x -= DOT_SIZE;
                break;
            case KeyEvent.VK_RIGHT:
                head.x += DOT_SIZE;
                break;
        }
        snake.add(0, head);

        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame() {
        // Rendering handled by GamePanel
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH * DOT_SIZE || head.y < 0 || head.y >= BOARD_HEIGHT * DOT_SIZE) {
            gameOver = true;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                this.direction = KeyEvent.VK_UP;
                break;
            case "DOWN":
                this.direction = KeyEvent.VK_DOWN;
                break;
            case "LEFT":
                this.direction = KeyEvent.VK_LEFT;
                break;
            case "RIGHT":
                this.direction = KeyEvent.VK_RIGHT;
                break;
        }
    }

    public void placeFood() {
        Random rand = new Random();
        int x = ((rand.nextInt(RAND_POS) * DOT_SIZE));
        int y = ((rand.nextInt(RAND_POS) * DOT_SIZE));
        food = new Point(x, y);
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        snake.clear();
        snake.add(new Point(50, 50));
        direction = KeyEvent.VK_RIGHT;
        updateGame();
        return snake.size() == 2 && snake.get(0).x == 60;
    }

    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            doDrawing(g);
        }

        private void doDrawing(Graphics g) {
            if (!gameOver) {
                g.setColor(Color.RED);
                g.fillOval(food.x, food.y, DOT_SIZE, DOT_SIZE);

                for (Point dot : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(dot.x, dot.y, DOT_SIZE, DOT_SIZE);
                }

                Toolkit.getDefaultToolkit().sync();
            } else {
                gameOverMessage(g);
            }
        }

        private void gameOverMessage(Graphics g) {
            String msg = "Game Over";
            Font small = new Font("Helvetica", Font.BOLD, 14);
            FontMetrics metr = getFontMetrics(small);

            g.setColor(Color.WHITE);
            g.setFont(small);
            g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
        }
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != KeyEvent.VK_RIGHT)) {
                direction = KeyEvent.VK_LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != KeyEvent.VK_LEFT)) {
                direction = KeyEvent.VK_RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (direction != KeyEvent.VK_DOWN)) {
                direction = KeyEvent.VK_UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != KeyEvent.VK_UP)) {
                direction = KeyEvent.VK_DOWN;
            }
        }
    }
}