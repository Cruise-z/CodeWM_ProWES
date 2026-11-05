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
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        this.score = 0;
        this.lives = 3;
        this.bricks = new ArrayList<>();
        this.paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        this.ball = new Ball(WIDTH / 2, HEIGHT / 2);
        initBricks();
        addKeyListener(this);
        setFocusable(true);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initBricks() {
        bricks.clear();
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                bricks.add(new Brick(j * (BRICK_WIDTH + 5) + 30, i * (BRICK_HEIGHT + 5) + 50));
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        drawGame();
    }

    private void updateGame() {
        ball.move();
        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition();
            }
        }
        repaint();
    }

    private void checkCollisions() {
        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.getBounds().intersects(brick.getBounds())) {
                brick.breakBrick();
                ball.bounce();
                score += 10;
            }
        }

        // Check collision with walls
        if (ball.getPositionX() - BALL_SIZE / 2 <= 0 || ball.getPositionX() + BALL_SIZE / 2 >= WIDTH) {
            ball.reverseX();
        }
        if (ball.getPositionY() - BALL_SIZE / 2 <= 0) {
            ball.reverseY();
        }

        // Check collision with paddle
        if (ball.getBounds().intersects(paddle.getBounds())) {
            ball.reverseY();
        }
    }

    private void drawGame() {
        Graphics g = this.getGraphics();
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getPositionX(), brick.getPositionY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g.setColor(Color.YELLOW);
        g.fillOval(ball.getPositionX() - BALL_SIZE / 2, ball.getPositionY() - BALL_SIZE / 2, BALL_SIZE, BALL_SIZE);

        // Draw score and lives
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);

        g.dispose();
    }

    private void restartGame() {
        score = 0;
        lives = 3;
        initBricks();
        ball.resetPosition();
    }

    public void runTests() {
        // Add test cases here
        System.out.println("Running tests...");
        // Example test: Check if ball bounces correctly when hitting a wall
        Ball testBall = new Ball(BALL_SIZE / 2, HEIGHT / 2);
        testBall.setVelocity(5, 5);
        testBall.move();
        testBall.bounce(); // Should reverse Y velocity
        assert testBall.getVelocityY() == -5 : "Test failed: Ball did not bounce off top wall";

        // More tests can be added here
        System.out.println("All tests passed!");
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        game.runTests();
    }

    private class Brick {
        private int positionX;
        private int positionY;
        private boolean isBroken;

        public Brick(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.isBroken = false;
        }

        public void breakBrick() {
            this.isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public boolean isBroken() {
            return isBroken;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }
    }

    private class Paddle {
        private int positionX;
        private int positionY;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 10;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = 2;
            this.velocityY = 2;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce() {
            velocityY *= -1;
        }

        public void reverseX() {
            velocityX *= -1;
        }

        public void reverseY() {
            velocityY *= -1;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX - BALL_SIZE / 2, positionY - BALL_SIZE / 2, BALL_SIZE, BALL_SIZE);
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public int getVelocityX() {
            return velocityX;
        }

        public int getVelocityY() {
            return velocityY;
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
        }

        public void setVelocity(int velocityX, int velocityY) {
            this.velocityX = velocityX;
            this.velocityY = velocityY;
        }
    }
}