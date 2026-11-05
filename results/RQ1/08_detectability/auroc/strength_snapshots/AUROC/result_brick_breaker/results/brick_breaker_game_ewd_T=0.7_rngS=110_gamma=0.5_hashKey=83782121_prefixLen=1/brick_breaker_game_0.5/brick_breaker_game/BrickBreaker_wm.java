package com.example.games;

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
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_DIAMETER = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;

    private Timer timer;
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public BrickBreaker() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        initializeBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeBricks() {
        bricks.clear();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                int brickX = col * (BRICK_WIDTH + 5) + 30;
                int brickY = row * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(brickX, brickY));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g2d.setColor(Color.RED);
                g2d.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.getX(), paddle.getY(), PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(ball.getX(), ball.getY(), BALL_DIAMETER, BALL_DIAMETER);

        // Draw score and lives
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 10, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 120, 30);

        if (lives == 0) {
            g2d.drawString("Game Over", WIDTH / 2 - 50, HEIGHT / 2);
            timer.stop();
        } else if (bricks.isEmpty()) {
            g2d.drawString("You Win!", WIDTH / 2 - 50, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();

        // Check collisions
        checkCollisions();

        // Repaint the game
        repaint();
    }

    private void checkCollisions() {
        // Ball collision with top wall
        if (ball.getY() <= 0) {
            ball.bounceY();
        }

        // Ball collision with left and right walls
        if (ball.getX() <= 0 || ball.getX() >= WIDTH - BALL_DIAMETER) {
            ball.bounceX();
        }

        // Ball collision with bottom wall
        if (ball.getY() >= HEIGHT - BALL_DIAMETER) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
        }

        // Ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        // Ball collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounceY();
            }
        }

        // Remove broken bricks
        bricks.removeIf(Brick::isBroken);
    }

    private void restartGame() {
        ball.resetPosition(WIDTH / 2, HEIGHT / 2);
        paddle.resetPosition(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    public void startGame() {
        // Game starts automatically when the timer is started in the constructor
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
        // Add test cases here
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    private class Paddle {
        private int x;
        private int y;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void moveLeft() {
            if (x > 0) {
                x -= 10;
            }
        }

        public void moveRight() {
            if (x < WIDTH - PADDLE_WIDTH) {
                x += 10;
            }
        }

        public void resetPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    private class Ball {
        private int x;
        private int y;
        private int velocityX = 2;
        private int velocityY = -2;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounceX() {
            velocityX = -velocityX;
        }

        public void bounceY() {
            velocityY = -velocityY;
        }

        public void resetPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public boolean intersects(Brick brick) {
            return new Rectangle(x, y, BALL_DIAMETER, BALL_DIAMETER).intersects(
                    new Rectangle(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT));
        }

        public boolean intersects(Paddle paddle) {
            return new Rectangle(x, y, BALL_DIAMETER, BALL_DIAMETER).intersects(
                    new Rectangle(paddle.getX(), paddle.getY(), PADDLE_WIDTH, PADDLE_HEIGHT));
        }
    }
}