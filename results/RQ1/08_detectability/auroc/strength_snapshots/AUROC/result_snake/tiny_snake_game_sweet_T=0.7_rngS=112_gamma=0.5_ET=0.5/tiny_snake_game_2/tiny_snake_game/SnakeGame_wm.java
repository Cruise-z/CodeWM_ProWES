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
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private char direction = 'R';
    private boolean inGame = true;
    private Timer timer;
    private final Random random = new Random();

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.initGame();
        });
    }

    public void initGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        inGame = true;
        direction = 'R';

        for (int z = 0; z < 3; z++) {
            snake.add(new Point(50 - z * 10, 50));
        }

        locateFood();

        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        if (!inGame) {
            return;
        }

        checkCollision();
        moveSnake(direction);

        if (snake.get(0).equals(food)) {
            score++;
            locateFood();
        }
    }

    public void renderGame(Graphics g) {
        if (!inGame) {
            drawGameOver(g);
            return;
        }

        g.setColor(Color.RED);
        g.fillRect(food.x, food.y, DOT_SIZE, DOT_SIZE);

        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
        }

        Toolkit.getDefaultToolkit().sync();
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check collision with body
        for (int z = snake.size() - 1; z > 0; z--) {
            if (head.equals(snake.get(z))) {
                inGame = false;
            }
        }

        // Check collision with borders
        if (head.x >= BOARD_WIDTH * DOT_SIZE) {
            inGame = false;
        }
        if (head.x < 0) {
            inGame = false;
        }
        if (head.y >= BOARD_HEIGHT * DOT_SIZE) {
            inGame = false;
        }
        if (head.y < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "L":
                if (this.direction != 'R') {
                    this.direction = 'L';
                }
                break;
            case "R":
                if (this.direction != 'L') {
                    this.direction = 'R';
                }
                break;
            case "U":
                if (this.direction != 'D') {
                    this.direction = 'U';
                }
                break;
            case "D":
                if (this.direction != 'U') {
                    this.direction = 'D';
                }
                break;
        }

        Point head = new Point(snake.get(0));
        switch (this.direction) {
            case 'L':
                head.x -= DOT_SIZE;
                break;
            case 'R':
                head.x += DOT_SIZE;
                break;
            case 'U':
                head.y -= DOT_SIZE;
                break;
            case 'D':
                head.y += DOT_SIZE;
                break;
        }

        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        locateFood();
    }

    private void locateFood() {
        int r = (int) (random.nextInt(RAND_POS) * DOT_SIZE);
        int c = (int) (random.nextInt(RAND_POS) * DOT_SIZE);

        food = new Point(c, r);
    }

    public boolean selfTest() {
        // Simple self-test: check if snake can move and grow when eating food
        initGame();

        // Move right and eat food
        moveSnake("R");
        moveSnake("R");
        moveSnake("R");

        // Place food at next position
        food = new Point(40, 50);
        updateGame();

        // Check if snake grew
        if (snake.size() != 4) {
            return false;
        }

        // Check if score increased
        if (score != 1) {
            return false;
        }

        return true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private void drawGameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!direction.equals("R"))) {
                direction = "L";
            }

            if ((key == KeyEvent.VK_RIGHT) && (!direction.equals("L"))) {
                direction = "R";
            }

            if ((key == KeyEvent.VK_UP) && (!direction.equals("D"))) {
                direction = "U";
            }

            if ((key == KeyEvent.VK_DOWN) && (!direction.equals("U"))) {
                direction = "D";
            }
        }
    }

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (inGame) {
                updateGame();
            }

            repaint();
        }
    }
}