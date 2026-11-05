package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_DIAMETER = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int DELAY = 10;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH, row * BRICK_HEIGHT));
            }
        }
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }
        paddle.draw(g);
        ball.draw(g);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);

        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
        if (bricks.stream().allMatch(brick -> brick.isBroken)) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_DIAMETER) {
            ball.bounceHorizontal();
        }
        if (ball.positionY <= 0) {
            ball.bounceVertical();
        }
        if (ball.positionY >= HEIGHT - BALL_DIAMETER) {
            lives--;
            restartGame();
        }
    }

    private void checkCollisions() {
        if (ball.intersects(paddle)) {
            ball.bounceVertical();
        }
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounceVertical();
                score += 10;
            }
        }
    }

    private void restartGame() {
        if (lives > 0) {
            ball = new Ball(WIDTH / 2, HEIGHT / 2);
            paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        }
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
        BrickBreaker gamePanel = new BrickBreaker();
        frame.add(gamePanel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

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
            g.setColor(Color.BLUE);
            g.fillRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
            g.setColor(Color.WHITE);
            g.drawRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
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
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 10;
            }
        }

        void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
            g.setColor(Color.WHITE);
            g.drawRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    private class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = 2;
            velocityY = -2;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounceHorizontal() {
            velocityX = -velocityX;
        }

        void bounceVertical() {
            velocityY = -velocityY;
        }

        boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.getBounds());
        }

        boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }

        void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
            g.setColor(Color.WHITE);
            g.drawOval(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }
    }
}