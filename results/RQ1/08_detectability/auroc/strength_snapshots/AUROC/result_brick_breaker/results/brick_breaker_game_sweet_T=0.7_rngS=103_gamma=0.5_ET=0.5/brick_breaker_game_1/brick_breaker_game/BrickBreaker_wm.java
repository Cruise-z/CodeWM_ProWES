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
    private static final int DELAY = 10;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 40);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        // Initialize bricks
        int brickWidth = 75;
        int brickHeight = 20;
        int rows = 5;
        int cols = WIDTH / brickWidth;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x = col * brickWidth;
                int y = row * brickHeight + 50;
                bricks.add(new Brick(x, y, brickWidth, brickHeight));
            }
        }
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g2d.setColor(Color.RED);
                g2d.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            }
        }

        // Draw paddle
        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());

        // Draw ball
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(ball.getX(), ball.getY(), ball.getDiameter(), ball.getDiameter());

        // Draw score and lives
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 20, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 120, 30);

        // Check for game over or win
        if (lives == 0) {
            g2d.drawString("Game Over", WIDTH / 2 - 60, HEIGHT / 2);
            timer.stop();
        } else if (bricks.stream().allMatch(Brick::isBroken)) {
            g2d.drawString("You Win!", WIDTH / 2 - 40, HEIGHT / 2);
            timer.stop();
        }
    }

    public void checkCollisions() {
        // Ball collision with walls
        if (ball.getX() <= 0 || ball.getX() >= WIDTH - ball.getDiameter()) {
            ball.reverseXVelocity();
        }
        if (ball.getY() <= 0) {
            ball.reverseYVelocity();
        }
        if (ball.getY() >= HEIGHT - ball.getDiameter()) {
            lives--;
            ball.resetPosition(WIDTH / 2, HEIGHT / 2);
        }

        // Ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.reverseYVelocity();
        }

        // Ball collision with bricks
        for (Brick brick : bricks) {
            if (brick.intersects(ball) && !brick.isBroken()) {
                brick.breakBrick();
                score += 10;
                ball.reverseYVelocity();
            }
        }
    }

    public void restartGame() {
        initializeGame();
        startGame();
    }

    public void runTests() {
        // Placeholder for running tests
        System.out.println("Running tests...");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                paddle.moveLeft();
                break;
            case KeyEvent.VK_RIGHT:
                paddle.moveRight();
                break;
            case KeyEvent.VK_R:
                restartGame();
                break;
            default:
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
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

    class Brick {
        private int x;
        private int y;
        private int width;
        private int height;
        private boolean isBroken;

        public Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean intersects(Ball ball) {
            Rectangle brickRect = new Rectangle(x, y, width, height);
            Rectangle ballRect = new Rectangle(ball.getX(), ball.getY(), ball.getDiameter(), ball.getDiameter());
            return brickRect.intersects(ballRect);
        }
    }

    class Paddle {
        private static final int WIDTH = 100;
        private static final int HEIGHT = 20;
        private static final int SPEED = 10;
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

        public int getWidth() {
            return WIDTH;
        }

        public int getHeight() {
            return HEIGHT;
        }

        public void moveLeft() {
            if (x > 0) {
                x -= SPEED;
            }
        }

        public void moveRight() {
            if (x < WIDTH - WIDTH) {
                x += SPEED;
            }
        }
    }

    class Ball {
        private static final int DIAMETER = 20;
        private int x;
        private int y;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocityX = 2;
            this.velocityY = -2;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getDiameter() {
            return DIAMETER;
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void reverseXVelocity() {
            velocityX = -velocityX;
        }

        public void reverseYVelocity() {
            velocityY = -velocityY;
        }

        public void resetPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public boolean intersects(Paddle paddle) {
            Rectangle ballRect = new Rectangle(x, y, DIAMETER, DIAMETER);
            Rectangle paddleRect = new Rectangle(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
            return ballRect.intersects(paddleRect);
        }
    }
}