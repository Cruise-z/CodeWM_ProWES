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
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks = new ArrayList<>();
    private Paddle paddle;
    private Ball ball;

    public BrickBreaker() {
        initializeGame();
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2, BALL_DIAMETER, BALL_DIAMETER, BALL_SPEED);
        createBricks();
    }

    private void createBricks() {
        bricks.clear();
        for (int i = 0; i < BRICK_COLUMNS; i++) {
            for (int j = 0; j < BRICK_ROWS; j++) {
                bricks.add(new Brick(50 + i * BRICK_WIDTH, 50 + j * BRICK_HEIGHT, BRICK_WIDTH, BRICK_HEIGHT));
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

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);

        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - ball.getDiameter()) {
            ball.bounceX();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceY();
        }
        if (ball.getPositionY() >= HEIGHT) {
            lives--;
            if (lives > 0) {
                resetBallAndPaddle();
            } else {
                timer.stop();
            }
        }

        if (paddle.intersects(ball)) {
            ball.bounceY();
        }

        bricks.removeIf(brick -> brick.intersects(ball) && brick.breakBrick());
        if (bricks.isEmpty()) {
            timer.stop();
        }
    }

    private void resetBallAndPaddle() {
        paddle.reset(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball.reset(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);
    }

    private void restartGame() {
        initializeGame();
        timer.start();
    }

    private void runTests() {
        // Placeholder for self-tests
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
        private boolean isBroken;
        private final Rectangle bounds;

        public Brick(int x, int y, int width, int height) {
            isBroken = false;
            bounds = new Rectangle(x, y, width, height);
        }

        public void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }
        }

        public boolean intersects(Ball ball) {
            return !isBroken && bounds.intersects(ball.getBounds());
        }

        public boolean breakBrick() {
            if (!isBroken) {
                isBroken = true;
                score += 10;
                return true;
            }
            return false;
        }
    }

    private class Paddle {
        private final Rectangle bounds;
        private static final int SPEED = 10;

        public Paddle(int x, int y, int width, int height) {
            bounds = new Rectangle(x, y, width, height);
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
        }

        public void moveLeft() {
            if (bounds.x > 0) {
                bounds.x -= SPEED;
            }
        }

        public void moveRight() {
            if (bounds.x < WIDTH - bounds.width) {
                bounds.x += SPEED;
            }
        }

        public void reset(int x, int y) {
            bounds.setLocation(x, y);
        }

        public Rectangle getBounds() {
            return bounds;
        }

        public boolean intersects(Ball ball) {
            return bounds.intersects(ball.getBounds());
        }
    }

    private class Ball {
        private final Rectangle bounds;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y, int diameter, int diameter2, int speed) {
            bounds = new Rectangle(x, y, diameter, diameter2);
            velocityX = speed;
            velocityY = -speed;
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(bounds.x, bounds.y, bounds.width, bounds.height);
        }

        public void move() {
            bounds.x += velocityX;
            bounds.y += velocityY;
        }

        public void bounceX() {
            velocityX = -velocityX;
        }

        public void bounceY() {
            velocityY = -velocityY;
        }

        public void reset(int x, int y) {
            bounds.setLocation(x, y);
            velocityX = BALL_SPEED;
            velocityY = -BALL_SPEED;
        }

        public Rectangle getBounds() {
            return bounds;
        }

        public int getPositionX() {
            return bounds.x;
        }

        public int getPositionY() {
            return bounds.y;
        }

        public int getDiameter() {
            return bounds.width;
        }
    }
}