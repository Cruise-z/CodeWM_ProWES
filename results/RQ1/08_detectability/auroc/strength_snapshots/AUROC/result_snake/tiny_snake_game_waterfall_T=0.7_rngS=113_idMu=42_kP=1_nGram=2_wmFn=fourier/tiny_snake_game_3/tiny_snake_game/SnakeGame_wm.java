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
    private static final int SCALE = 20;
    private static final int DELAY = 150;
    private static final int MAX_POINTS = BOARD_WIDTH * BOARD_HEIGHT;
    private final int[] x = new int[MAX_POINTS];
    private final int[] y = new int[MAX_POINTS];
    private int dots;
    private int foodX;
    private int foodY;
    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private boolean inGame = true;
    private Timer timer;
    private int score = 0;
    private boolean gameOver = false;
    private boolean headlessMode = false;

    public SnakeGame() {
        initGame();
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--headless")) {
            SnakeGame game = new SnakeGame();
            game.setHeadlessMode(true);
            game.selfTest();
        } else {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
            game.startGame();
        }
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.BLACK);
        setFocusable(true);
        setPreferredSize(new Dimension(BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE));
        loadImages();
        initGameObjects();
    }

    private void loadImages() {
        // This method can be used to load images if needed in future enhancements
    }

    private void initGameObjects() {
        dots = 3;

        for (int z = 0; z < dots; z++) {
            x[z] = 50 - z * 10;
            y[z] = 50;
        }

        locateFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (inGame) {
            draw(g);
        } else {
            gameOver(g);
        }
    }

    private void draw(Graphics g) {
        if (!headlessMode) {
            g.setColor(Color.RED);
            g.fillRect(foodX, foodY, SCALE, SCALE);

            for (int z = 0; z < dots; z++) {
                if (z == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(x[z], y[z], SCALE, SCALE);
            }

            Toolkit.getDefaultToolkit().sync();
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * SCALE - metr.stringWidth(msg)) / 2, (BOARD_HEIGHT * SCALE) / 2);
    }

    private void checkCollision() {
        for (int z = dots; z > 0; z--) {
            if ((z > 4) && (x[0] == x[z]) && (y[0] == y[z])) {
                inGame = false;
            }
        }

        if (y[0] >= BOARD_HEIGHT * SCALE) {
            inGame = false;
        }

        if (y[0] < 0) {
            inGame = false;
        }

        if (x[0] >= BOARD_WIDTH * SCALE) {
            inGame = false;
        }

        if (x[0] < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
        }
    }

    private void locateFood() {
        Random rand = new Random();
        int r = rand.nextInt(BOARD_HEIGHT);
        foodY = ((r * SCALE));

        r = rand.nextInt(BOARD_WIDTH);
        foodX = ((r * SCALE));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            checkFood();
            checkCollision();
            moveSnake();
        }

        repaint();
    }

    private void checkFood() {
        if ((x[0] == foodX) && (y[0] == foodY)) {
            dots++;
            score += 10;
            locateFood();
        }
    }

    private void moveSnake() {
        for (int z = dots; z > 0; z--) {
            x[z] = x[(z - 1)];
            y[z] = y[(z - 1)];
        }

        if (leftDirection) {
            x[0] -= SCALE;
        }

        if (rightDirection) {
            x[0] += SCALE;
        }

        if (upDirection) {
            y[0] -= SCALE;
        }

        if (downDirection) {
            y[0] += SCALE;
        }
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
        checkFood();
        checkCollision();
        moveSnake();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // This method is already implemented
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                if (!downDirection) {
                    upDirection = true;
                    rightDirection = false;
                    leftDirection = false;
                }
                break;
            case "DOWN":
                if (!upDirection) {
                    downDirection = true;
                    rightDirection = false;
                    leftDirection = false;
                }
                break;
            case "LEFT":
                if (!rightDirection) {
                    leftDirection = true;
                    upDirection = false;
                    downDirection = false;
                }
                break;
            case "RIGHT":
                if (!leftDirection) {
                    rightDirection = true;
                    upDirection = false;
                    downDirection = false;
                }
                break;
        }
    }

    public void placeFood() {
        locateFood();
    }

    public boolean selfTest() {
        // Basic self-test: Check if the snake grows when it eats food
        initGameObjects();
        checkFood(); // Place initial food
        x[0] = foodX;
        y[0] = foodY;
        checkFood(); // Snake should grow by 1

        if (dots != 4) {
            return false;
        }

        // Test collision with wall
        x[0] = -SCALE;
        checkCollision();

        if (inGame) {
            return false;
        }

        // Reset game state
        initGameObjects();
        inGame = true;

        // Test collision with itself
        x[1] = x[0];
        y[1] = y[0];
        checkCollision();

        if (inGame) {
            return false;
        }

        return true;
    }

    public void setHeadlessMode(boolean headlessMode) {
        this.headlessMode = headlessMode;
    }
}