package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    private static final int WIDTH = 600;
    private static final int HEIGHT = 400;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 15;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = WIDTH / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH, i * BRICK_HEIGHT + 30));
            }
        }

        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        timer = new Timer(10, this);
        timer.start();
    }

    public void startGame() {
        // Game initialization logic if needed
    }

    public void updateGame() {
        ball.move();

        if (ball.getPositionY() + ball.getSize() >= HEIGHT || ball.collidesWith(paddle)) {
            ball.bounce('y');
        }

        if (ball.getPositionX() <= 0 || ball.getPositionX() + ball.getSize() >= WIDTH) {
            ball.bounce('x');
        }

        for (Brick brick : new ArrayList<>(bricks)) {
            if (brick.isBroken()) {
                bricks.remove(brick);
            } else if (ball.collidesWith(brick)) {
                brick.breakBrick();
                ball.bounce('y');
                score += 10;
            }
        }

        if (ball.getPositionY() + ball.getSize() >= HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.reset();
            }
        }
    }

    public void drawGame() {
        Graphics g = this.getGraphics();
        if (g != null) {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, WIDTH, HEIGHT);

            g.setColor(Color.BLUE);
            for (Brick brick : bricks) {
                brick.draw(g);
            }

            g.setColor(Color.GREEN);
            paddle.draw(g);

            g.setColor(Color.RED);
            ball.draw(g);

            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, 10, 20);
            g.drawString("Lives: " + lives, WIDTH - 70, 20);

            g.dispose();
        }
    }

    public void checkCollisions() {
        // Collision detection logic if needed
    }

    public void restartGame() {
        bricks.clear();
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH, i * BRICK_HEIGHT + 30));
            }
        }
        score = 0;
        lives = 3;
        ball.reset();
    }

    public void runTests() {
        // Self-test logic if needed
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        drawGame();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private class Brick {
        private int positionX;
        private int positionY;
        private boolean isBroken;

        public Brick(int x, int y) {
            positionX = x;
            positionY = y;
            isBroken = false;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public void draw(Graphics g) {
            if (!isBroken) {
                g.fillRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    private class Paddle {
        private int positionX;
        private int positionY;
        private int velocityX = 15;

        public Paddle(int x, int y) {
            positionX = x;
            positionY = y;
        }

        public void moveLeft() {
            positionX = Math.max(positionX - velocityX, 0);
        }

        public void moveRight() {
            positionX = Math.min(positionX + velocityX, WIDTH - PADDLE_WIDTH);
        }

        public void draw(Graphics g) {
            g.fillRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX = 2;
        private int velocityY = 2;
        private int size;

        public Ball(int x, int y) {
            positionX = x;
            positionY = y;
            size = BALL_SIZE;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public int getSize() {
            return size;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            } else if (axis == 'y') {
                velocityY = -velocityY;
            }
        }

        public boolean collidesWith(Paddle paddle) {
            return positionX + size > paddle.positionX &&
                   positionX < paddle.positionX + PADDLE_WIDTH &&
                   positionY + size > paddle.positionY &&
                   positionY < paddle.positionY + PADDLE_HEIGHT;
        }

        public boolean collidesWith(Brick brick) {
            return positionX + size > brick.positionX &&
                   positionX < brick.positionX + BRICK_WIDTH &&
                   positionY + size > brick.positionY &&
                   positionY < brick.positionY + BRICK_HEIGHT;
        }

        public void reset() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = 2;
        }

        public void draw(Graphics g) {
            g.fillOval(positionX, positionY, size, size);
        }
    }
}