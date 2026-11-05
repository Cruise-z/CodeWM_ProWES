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
    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[HEIGHT][WIDTH];
    private final List<Point> snakeDots = new ArrayList<>();
    private int apple_x;
    private int apple_y;

    private int dots;
    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private boolean inGame = true;
    private int score = 0;

    private Timer timer;
    private final Random random = new Random();

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 420);
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            // Headless mode check (for testing purposes)
            if (GraphicsEnvironment.isHeadless()) {
                System.out.println("Running in headless mode.");
                if (!game.selfTest()) {
                    System.err.println("Self-test failed.");
                } else {
                    System.out.println("Self-test passed.");
                }
            }
        });
    }

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);

        dots = 3;

        for (int z = 0; z < dots; z++) {
            snakeDots.add(new Point(50 - z * 10, 50));
        }

        locateApple();

        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (inGame) {

            g.setColor(Color.red);
            g.fillOval(apple_x, apple_y, DOT_SIZE, DOT_SIZE);

            for (Point dot : snakeDots) {
                g.setColor(Color.green);
                g.fillRect(dot.x, dot.y, DOT_SIZE, DOT_SIZE);
            }

            Toolkit.getDefaultToolkit().sync();

        } else {

            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, HEIGHT * DOT_SIZE / 2);
    }

    private void checkApple() {
        if (snakeDots.get(0).x == apple_x && snakeDots.get(0).y == apple_y) {

            dots++;
            score += 10;
            locateApple();
        }
    }

    private void move() {
        for (int z = dots; z > 0; z--) {
            snakeDots.set(z, snakeDots.get((z - 1)));
        }

        if (leftDirection) {
            snakeDots.get(0).x -= DOT_SIZE;
        }

        if (rightDirection) {
            snakeDots.get(0).x += DOT_SIZE;
        }

        if (upDirection) {
            snakeDots.get(0).y -= DOT_SIZE;
        }

        if (downDirection) {
            snakeDots.get(0).y += DOT_SIZE;
        }
    }

    private void checkCollision() {
        for (int z = dots; z > 0; z--) {

            if ((z > 4) && (snakeDots.get(0).x == snakeDots.get(z).x) && (snakeDots.get(0).y == snakeDots.get(z).y)) {
                inGame = false;
            }
        }

        if (snakeDots.get(0).y >= HEIGHT * DOT_SIZE) {
            inGame = false;
        }

        if (snakeDots.get(0).y < 0) {
            inGame = false;
        }

        if (snakeDots.get(0).x >= WIDTH * DOT_SIZE) {
            inGame = false;
        }

        if (snakeDots.get(0).x < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
        }
    }

    private void locateApple() {
        int r = (int) (Math.random() * RAND_POS);
        apple_x = ((r * DOT_SIZE));

        r = (int) (Math.random() * RAND_POS);
        apple_y = ((r * DOT_SIZE));
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {

            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!rightDirection)) {
                leftDirection = true;
                upDirection = false;
                downDirection = false;
            }

            if ((key == KeyEvent.VK_RIGHT) && (!leftDirection)) {
                rightDirection = true;
                upDirection = false;
                downDirection = false;
            }

            if ((key == KeyEvent.VK_UP) && (!downDirection)) {
                upDirection = true;
                rightDirection = false;
                leftDirection = false;
            }

            if ((key == KeyEvent.VK_DOWN) && (!upDirection)) {
                downDirection = true;
                rightDirection = false;
                leftDirection = false;
            }
        }
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        checkApple();
        checkCollision();
        move();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Already defined above
    }

    public void moveSnake(String direction) {
        switch (direction.toLowerCase()) {
            case "left":
                leftDirection = true;
                rightDirection = false;
                upDirection = false;
                downDirection = false;
                break;
            case "right":
                leftDirection = false;
                rightDirection = true;
                upDirection = false;
                downDirection = false;
                break;
            case "up":
                leftDirection = false;
                rightDirection = false;
                upDirection = true;
                downDirection = false;
                break;
            case "down":
                leftDirection = false;
                rightDirection = false;
                upDirection = false;
                downDirection = true;
                break;
            default:
                // No valid direction provided
                break;
        }
    }

    public void placeFood() {
        locateApple();
    }

    public boolean selfTest() {
        // Simple test to ensure basic functionality
        initGame();
        moveSnake("right");
        move(); // Move right once
        moveSnake("down");
        move(); // Move down once
        return !gameOver && snakeDots.size() == dots;
    }
}