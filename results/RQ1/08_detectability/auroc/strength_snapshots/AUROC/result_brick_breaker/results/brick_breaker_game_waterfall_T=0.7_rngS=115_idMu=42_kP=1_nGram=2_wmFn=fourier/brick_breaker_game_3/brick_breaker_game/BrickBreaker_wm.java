package com.example.games;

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
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = WIDTH / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        createBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 20);
        ball = new Ball(WIDTH / 2 - BALL_SIZE / 2, HEIGHT / 2 - BALL_SIZE / 2);
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(10, this);
        timer.start();
    }

    private void createBricks() {
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH, i * BRICK_HEIGHT + 50));
            }
        }
    }

    public void startGame() {
        // Game initialization logic
        initGame();
        repaint();
    }

    public void updateGame() {
        ball.move();

        if (ball.getPositionY() + ball.getSize() > getHeight()) {
            lives--;
            if (lives == 0) {
                timer.stop();
                restartGame();
            } else {
                resetBallAndPaddle();
            }
        }
    }

    private void resetBallAndPaddle() {
        ball.setPosition(WIDTH / 2 - BALL_SIZE / 2, HEIGHT / 2 - BALL_SIZE / 2);
        paddle.setPosition(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 20);
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLUE);
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g2d.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.getX(), paddle.getY(), PADDLE_WIDTH, PADDLE_HEIGHT);
        g2d.setColor(Color.RED);
        g2d.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_SIZE, BALL_SIZE);

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 20, 20);
        g2d.drawString("Lives: " + lives, WIDTH - 100, 20);
    }

    public void checkCollisions() {
        if (ball.getPositionY() <= 0) {
            ball.reverseVerticalDirection();
        }
        if (ball.getPositionX() <= 0 || ball.getPositionX() + ball.getSize() >= getWidth()) {
            ball.reverseHorizontalDirection();
        }
        if (ball.intersects(paddle)) {
            ball.reverseVerticalDirection();
        }
        for (Brick brick : bricks) {
            if (brick.isBroken()) continue;
            if (ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.reverseVerticalDirection();
            }
        }
    }

    public void restartGame() {
        initGame();
        timer.start();
    }

    public void runTests() {
        // Self-test logic can be added here
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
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
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker gamePanel = new BrickBreaker();
        frame.add(gamePanel);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            this.isBroken = true;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    private class Paddle {
        private int x;
        private int y;
        private int velocityX;
        private static final int SPEED = 10;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocityX = 0;
        }

        public void moveLeft() {
            if (x > 0) {
                x -= SPEED;
            }
        }

        public void moveRight() {
            if (x + PADDLE_WIDTH < WIDTH) {
                x += SPEED;
            }
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    private class Ball {
        private int x;
        private int y;
        private int velocityX;
        private int velocityY;
        private int size;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocityX = 2;
            this.velocityY = -2;
            this.size = BALL_SIZE;
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounce() {
            velocityX = -velocityX;
            velocityY = -velocityY;
        }

        public void reverseVerticalDirection() {
            velocityY = -velocityY;
        }

        public void reverseHorizontalDirection() {
            velocityX = -velocityX;
        }

        public boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.getX(), paddle.getY(), PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, size, size);
        }

        public int getPositionX() {
            return x;
        }

        public int getPositionY() {
            return y;
        }

        public int getSize() {
            return size;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}