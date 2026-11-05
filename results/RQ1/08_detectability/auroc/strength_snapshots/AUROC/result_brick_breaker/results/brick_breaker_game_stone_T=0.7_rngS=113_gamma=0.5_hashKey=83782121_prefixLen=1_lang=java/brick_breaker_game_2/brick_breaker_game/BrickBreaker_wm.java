package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements KeyListener, ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_DIAMETER = 20;
    private static final int BALL_SPEED = 5;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 100) / BRICK_COLUMNS;
    private static final int BRICK_HEIGHT = 20;

    private Timer timer;
    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public BrickBreaker() {
        initializeGame();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, BALL_SPEED, -BALL_SPEED);

        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLUMNS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 50, i * BRICK_HEIGHT + 50));
            }
        }

        timer = new Timer(10, this);
        timer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
        if (ball.positionY > HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Score: " + score);
                restartGame();
            } else {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            }
        }
    }

    private void checkCollisions() {
        // Check collision with paddle
        if (ball.positionY + BALL_DIAMETER >= paddle.positionY &&
                ball.positionY + BALL_DIAMETER <= paddle.positionY + PADDLE_HEIGHT &&
                ball.positionX + BALL_DIAMETER >= paddle.positionX &&
                ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounceY();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounceY();
                break;
            }
        }

        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX + BALL_DIAMETER >= WIDTH) {
            ball.bounceX();
        }
        if (ball.positionY <= 0) {
            ball.bounceY();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        g.setColor(Color.GREEN);
        paddle.draw(g);

        g.setColor(Color.YELLOW);
        ball.draw(g);

        g.setColor(Color.RED);
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 50, 25);
        g.drawString("Lives: " + lives, 700, 25);
    }

    private void restartGame() {
        initializeGame();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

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
    public void keyReleased(KeyEvent e) {}

    private class Brick {
        int positionX;
        int positionY;
        boolean isBroken;

        Brick(int x, int y) {
            positionX = x;
            positionY = y;
            isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }

        void draw(Graphics g) {
            g.fillRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
        }

        boolean intersects(Ball ball) {
            return ball.positionX + BALL_DIAMETER > positionX &&
                   ball.positionX < positionX + BRICK_WIDTH &&
                   ball.positionY + BALL_DIAMETER > positionY &&
                   ball.positionY < positionY + BRICK_HEIGHT;
        }
    }

    private class Paddle {
        int positionX;
        int positionY;

        Paddle(int x, int y) {
            positionX = x;
            positionY = y;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        void moveRight() {
            if (positionX + PADDLE_WIDTH < WIDTH) {
                positionX += 10;
            }
        }

        void draw(Graphics g) {
            g.fillRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    private class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int x, int y, int vx, int vy) {
            positionX = x;
            positionY = y;
            velocityX = vx;
            velocityY = vy;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounceX() {
            velocityX = -velocityX;
        }

        void bounceY() {
            velocityY = -velocityY;
        }

        void resetPosition(int x, int y) {
            positionX = x;
            positionY = y;
        }

        void draw(Graphics g) {
            g.fillOval(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }

        boolean intersects(Brick brick) {
            return positionX + BALL_DIAMETER > brick.positionX &&
                   positionX < brick.positionX + BRICK_WIDTH &&
                   positionY + BALL_DIAMETER > brick.positionY &&
                   positionY < brick.positionY + BRICK_HEIGHT;
        }
    }
}