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

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks = new ArrayList<>();
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, BALL_DIAMETER, BALL_SPEED);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeBricks() {
        bricks.clear();
        for (int i = 0; i < BRICK_COLUMNS; i++) {
            for (int j = 0; j < BRICK_ROWS; j++) {
                bricks.add(new Brick(i * BRICK_WIDTH + 50, j * BRICK_HEIGHT + 50, BRICK_WIDTH, BRICK_HEIGHT));
            }
        }
    }

    public void startGame() {
        lives = 3;
        score = 0;
        initializeBricks();
        paddle.resetPosition(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball.resetPosition(WIDTH / 2, HEIGHT / 2);
        repaint();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void drawGame(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        g.setColor(Color.GREEN);
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            }
        }

        g.setColor(Color.BLUE);
        g.fillRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());

        g.setColor(Color.YELLOW);
        g.fillOval(ball.getX(), ball.getY(), ball.getDiameter(), ball.getDiameter());

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 70, 20);

        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }

        if (bricks.stream().allMatch(Brick::isBroken)) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    public void checkCollisions() {
        if (ball.getX() <= 0 || ball.getX() >= WIDTH - ball.getDiameter()) {
            ball.reverseXDirection();
        }
        if (ball.getY() <= 0) {
            ball.reverseYDirection();
        }
        if (ball.getY() >= HEIGHT - ball.getDiameter()) {
            lives--;
            if (lives > 0) {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            } else {
                timer.stop();
            }
        }

        if (ball.intersects(paddle)) {
            ball.reverseYDirection();
        }

        bricks.removeIf(brick -> {
            if (ball.intersects(brick) && !brick.isBroken()) {
                brick.breakBrick();
                ball.reverseYDirection();
                score += 10;
                return true;
            }
            return false;
        });
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Placeholder for self-testing logic
        System.out.println("Running tests...");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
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
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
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
    }

    private class Paddle {
        private int x;
        private int y;
        private int width;
        private int height;
        private static final int PADDLE_SPEED = 10;

        public Paddle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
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

        public void moveLeft() {
            if (x > 0) {
                x -= PADDLE_SPEED;
            }
        }

        public void moveRight() {
            if (x < WIDTH - width) {
                x += PADDLE_SPEED;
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
        private int diameter;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y, int diameter, int speed) {
            this.x = x;
            this.y = y;
            this.diameter = diameter;
            this.velocityX = speed;
            this.velocityY = -speed;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getDiameter() {
            return diameter;
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void reverseXDirection() {
            velocityX = -velocityX;
        }

        public void reverseYDirection() {
            velocityY = -velocityY;
        }

        public boolean intersects(Rectangle rect) {
            return getBounds().intersects(rect);
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, diameter, diameter);
        }

        public void resetPosition(int x, int y) {
            this.x = x;
            this.y = y;
            velocityX = BALL_SPEED;
            velocityY = -BALL_SPEED;
        }
    }
}