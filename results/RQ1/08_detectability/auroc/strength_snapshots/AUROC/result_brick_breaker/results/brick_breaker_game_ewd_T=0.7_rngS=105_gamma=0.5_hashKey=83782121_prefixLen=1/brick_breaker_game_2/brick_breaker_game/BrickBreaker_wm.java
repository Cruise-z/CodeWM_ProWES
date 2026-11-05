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
    private static final int BALL_SIZE = 20;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;
    private static final int DELAY = 10;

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
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 50, i * BRICK_HEIGHT + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        paddle.draw(g);
        ball.draw(g);
        for (Brick brick : bricks) {
            brick.draw(g);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 50, 30);
        g.drawString("Lives: " + lives, WIDTH - 150, 30);

        if (lives == 0) {
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }

        if (bricks.isEmpty()) {
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.positionY + BALL_SIZE > HEIGHT) {
            lives--;
            restartGame();
        }

        if (ball.positionX <= 0 || ball.positionX + BALL_SIZE >= WIDTH) {
            ball.bounceX();
        }

        if (ball.positionY <= 0) {
            ball.bounceY();
        }

        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        bricks.removeIf(brick -> brick.intersects(ball) && brick.breakBrick());
        if (!bricks.isEmpty()) {
            for (Brick brick : bricks) {
                if (brick.intersects(ball) && brick.breakBrick()) {
                    score += 10;
                    ball.bounceY();
                    break;
                }
            }
        }
    }

    private void restartGame() {
        if (lives > 0) {
            ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            paddle.resetPosition(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        }
    }

    public void startGame() {
        initializeGame();
        timer.start();
    }

    public void runTests() {
        // Placeholder for self-testing logic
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
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
        private final Rectangle shape;
        private boolean isBroken;

        public Brick(int x, int y) {
            shape = new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            isBroken = false;
        }

        public boolean intersects(Ball ball) {
            return shape.intersects(ball.shape);
        }

        public boolean breakBrick() {
            if (!isBroken) {
                isBroken = true;
                return true;
            }
            return false;
        }

        public void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(Color.RED);
                g.fillRect(shape.x, shape.y, shape.width, shape.height);
            }
        }
    }

    private class Paddle {
        private final Rectangle shape;
        private final int speed = 10;

        public Paddle(int x, int y) {
            shape = new Rectangle(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void moveLeft() {
            if (shape.x > 0) {
                shape.x -= speed;
            }
        }

        public void moveRight() {
            if (shape.x < WIDTH - PADDLE_WIDTH) {
                shape.x += speed;
            }
        }

        public void resetPosition(int x, int y) {
            shape.setLocation(x, y);
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(shape.x, shape.y, shape.width, shape.height);
        }
    }

    private class Ball {
        public final Rectangle shape;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            shape = new Rectangle(x, y, BALL_SIZE, BALL_SIZE);
            velocityX = 2;
            velocityY = -2;
        }

        public void move() {
            shape.x += velocityX;
            shape.y += velocityY;
        }

        public void bounceX() {
            velocityX = -velocityX;
        }

        public void bounceY() {
            velocityY = -velocityY;
        }

        public boolean intersects(Paddle paddle) {
            return shape.intersects(paddle.shape);
        }

        public void resetPosition(int x, int y) {
            shape.setLocation(x, y);
            velocityX = 2;
            velocityY = -2;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(shape.x, shape.y, shape.width, shape.height);
        }
    }
}