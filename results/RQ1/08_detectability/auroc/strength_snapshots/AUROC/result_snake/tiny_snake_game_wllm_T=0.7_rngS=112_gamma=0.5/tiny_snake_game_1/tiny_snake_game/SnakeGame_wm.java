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
    private boolean inGame;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.startGame();
        });
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        direction = 'R';
        inGame = true;
        gameOver = false;
        score = 0;
        placeFood();
        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    public void updateGame() {
        if (!inGame) {
            return;
        }
        moveSnake(String.valueOf(direction));
        checkCollision();
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (inGame) {
            drawFood(g);
            drawSnake(g);

            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOver(g);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    public void checkCollision() {
        // Check for collision with the board boundaries
        Point head = snake.get(0);
        if (head.x >= BOARD_WIDTH || head.x < 0 || head.y >= BOARD_HEIGHT || head.y < 0) {
            inGame = false;
        }

        // Check for collision with the snake itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                inGame = false;
            }
        }

        if (!inGame) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case "U":
                head.y--;
                break;
            case "D":
                head.y++;
                break;
            case "L":
                head.x--;
                break;
            case "R":
                head.x++;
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

    public void placeFood() {
        Random rand = new Random();
        int x = rand.nextInt(RAND_POS);
        int y = rand.nextInt(RAND_POS);
        food = new Point(x, y);
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        startGame();
        moveSnake("R");
        moveSnake("R");
        moveSnake("D");
        moveSnake("D");
        return !gameOver && score == 0;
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
            if (inGame) {
                updateGame();
            }
            renderGame();
        }
    }
}