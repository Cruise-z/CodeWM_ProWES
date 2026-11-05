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

public class SnakeGame extends JPanel implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DELAY = 140;
    private static final int UNIT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private final int[] x = new int[ALL_DOTS];
    private final int[] y = new int[ALL_DOTS];
    private int dots;
    private int apple_x;
    private int apple_y;
    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private boolean inGame = true;
    private Timer timer;
    private int score = 0;
    private boolean gameOver = false;
    private List<String> testResults;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);
        setPreferredSize(new Dimension(BOARD_WIDTH * UNIT_SIZE, BOARD_HEIGHT * UNIT_SIZE));
        loadImages();
        initGameObjects();
    }

    private void loadImages() {
        // Load images here if needed
    }

    private void initGameObjects() {
        dots = 3;

        for (int z = 0; z < dots; z++) {
            x[z] = 50 - z * 10;
            y[z] = 50;
        }

        locateApple();

        timer = new Timer(DELAY, this);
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
            g.fillOval(apple_x, apple_y, UNIT_SIZE, UNIT_SIZE);

            for (int z = 0; z < dots; z++) {
                if (z == 0) {
                    g.setColor(Color.green);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(x[z], y[z], UNIT_SIZE, UNIT_SIZE);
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
        g.drawString(msg, (BOARD_WIDTH * UNIT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * UNIT_SIZE / 2);
    }

    private void checkApple() {
        if ((x[0] == apple_x) && (y[0] == apple_y)) {
            dots++;
            score++;
            locateApple();
        }
    }

    private void move() {
        for (int z = dots; z > 0; z--) {
            x[z] = x[(z - 1)];
            y[z] = y[(z - 1)];
        }

        if (leftDirection) {
            x[0] -= UNIT_SIZE;
        }

        if (rightDirection) {
            x[0] += UNIT_SIZE;
        }

        if (upDirection) {
            y[0] -= UNIT_SIZE;
        }

        if (downDirection) {
            y[0] += UNIT_SIZE;
        }
    }

    private void checkCollision() {
        for (int z = dots; z > 0; z--) {
            if ((z > 4) && (x[0] == x[z]) && (y[0] == y[z])) {
                inGame = false;
            }
        }

        if (y[0] >= BOARD_HEIGHT * UNIT_SIZE) {
            inGame = false;
        }

        if (y[0] < 0) {
            inGame = false;
        }

        if (x[0] >= BOARD_WIDTH * UNIT_SIZE) {
            inGame = false;
        }

        if (x[0] < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
            gameOver = true;
        }
    }

    private void locateApple() {
        Random random = new Random();
        int r = random.nextInt(RAND_POS);
        apple_x = ((r * UNIT_SIZE));

        r = random.nextInt(RAND_POS);
        apple_y = ((r * UNIT_SIZE));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            checkApple();
            checkCollision();
            move();
        }

        repaint();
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

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);

            if (!game.selfTest()) {
                System.err.println("Self-test failed.");
            }
        });
    }

    public void startGame() {
        initGameObjects();
        inGame = true;
        gameOver = false;
        score = 0;
        timer.start();
    }

    public void updateGame() {
        if (inGame) {
            checkApple();
            checkCollision();
            move();
        }
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Already implemented in checkCollision()
    }

    public void moveSnake(String direction) {
        switch (direction.toLowerCase()) {
            case "left":
                if (!rightDirection) {
                    leftDirection = true;
                    upDirection = false;
                    downDirection = false;
                }
                break;
            case "right":
                if (!leftDirection) {
                    rightDirection = true;
                    upDirection = false;
                    downDirection = false;
                }
                break;
            case "up":
                if (!downDirection) {
                    upDirection = true;
                    rightDirection = false;
                    leftDirection = false;
                }
                break;
            case "down":
                if (!upDirection) {
                    downDirection = true;
                    rightDirection = false;
                    leftDirection = false;
                }
                break;
        }
    }

    public void placeFood() {
        locateApple();
    }

    public boolean selfTest() {
        testResults = new ArrayList<>();
        try {
            // Test initial game state
            assert dots == 3 : "Initial snake length is incorrect.";
            assert score == 0 : "Initial score is incorrect.";

            // Test apple placement
            placeFood();
            assert apple_x >= 0 && apple_x < BOARD_WIDTH * UNIT_SIZE : "Apple X-coordinate out of bounds.";
            assert apple_y >= 0 && apple_y < BOARD_HEIGHT * UNIT_SIZE : "Apple Y-coordinate out of bounds.";

            // Test snake movement
            moveSnake("right");
            updateGame();
            assert x[0] == 50 + UNIT_SIZE : "Snake did not move right correctly.";

            moveSnake("down");
            updateGame();
            assert y[0] == 50 + UNIT_SIZE : "Snake did not move down correctly.";

            // Test collision detection
            x[1] = x[0];
            y[1] = y[0];
            checkCollision();
            assert !inGame : "Collision detection failed.";

            // Test game restart
            startGame();
            assert dots == 3 : "Snake length after restart is incorrect.";
            assert score == 0 : "Score after restart is incorrect.";
            assert inGame : "Game not restarted correctly.";

            return true;
        } catch (AssertionError e) {
            testResults.add(e.getMessage());
            return false;
        }
    }
}