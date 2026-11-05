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
    private ArrayList<Brick> bricks = new ArrayList<>();
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = WIDTH / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(WIDTH / 2 - BALL_SIZE / 2, HEIGHT / 2 - BALL_SIZE / 2, BALL_SIZE, BALL_SIZE);
        createBricks();
    }

    private void createBricks() {
        bricks.clear();
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH, i * BRICK_HEIGHT + 50, BRICK_WIDTH, BRICK_HEIGHT));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.RED);
                g.fillRect(brick.positionX, brick.positionY, brick.width, brick.height);
            }
        }

        // Draw paddle
        g.setColor(Color.BLUE);
        g.fillRect(paddle.positionX, paddle.positionY, paddle.width, paddle.height);

        // Draw ball
        g.setColor(Color.GREEN);
        g.fillOval(ball.positionX, ball.positionY, ball.width, ball.height);

        // Draw score and lives
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);

        // Game over or victory message
        if (lives == 0) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        } else if (bricks.isEmpty()) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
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
    }

    private void checkCollisions() {
        // Check ball collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - ball.width) {
            ball.velocityX = -ball.velocityX;
        }
        if (ball.positionY <= 0) {
            ball.velocityY = -ball.velocityY;
        }
        if (ball.positionY >= HEIGHT - ball.height) {
            lives--;
            restartGame();
        }

        // Check ball collision with paddle
        if (ball.positionY + ball.height >= paddle.positionY &&
                ball.positionX + ball.width >= paddle.positionX &&
                ball.positionX <= paddle.positionX + paddle.width) {
            ball.bounce('y');
        }

        // Check ball collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionY + ball.height >= brick.positionY &&
                    ball.positionX + ball.width >= brick.positionX &&
                    ball.positionX <= brick.positionX + brick.width &&
                    ball.positionY <= brick.positionY + brick.height) {
                brick.breakBrick();
                score += 10;
                ball.bounce('y');
                break;
            }
        }
    }

    private void restartGame() {
        if (lives > 0) {
            ball = new Ball(WIDTH / 2 - BALL_SIZE / 2, HEIGHT / 2 - BALL_SIZE / 2, BALL_SIZE, BALL_SIZE);
            paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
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
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public void runTests() {
        // Self-test logic can be added here
    }

    private class Brick {
        int positionX;
        int positionY;
        int width;
        int height;
        boolean isBroken;

        Brick(int x, int y, int width, int height) {
            this.positionX = x;
            this.positionY = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }
    }

    private class Paddle {
        int positionX;
        int positionY;
        int width;
        int height;
        private static final int MOVE_SPEED = 10;

        Paddle(int x, int y, int width, int height) {
            this.positionX = x;
            this.positionY = y;
            this.width = width;
            this.height = height;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= MOVE_SPEED;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - width) {
                positionX += MOVE_SPEED;
            }
        }
    }

    private class Ball {
        int positionX;
        int positionY;
        int width;
        int height;
        int velocityX;
        int velocityY;
        private static final int MOVE_SPEED = 2;

        Ball(int x, int y, int width, int height) {
            this.positionX = x;
            this.positionY = y;
            this.width = width;
            this.height = height;
            this.velocityX = MOVE_SPEED;
            this.velocityY = MOVE_SPEED;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            } else if (axis == 'y') {
                velocityY = -velocityY;
            }
        }
    }
}