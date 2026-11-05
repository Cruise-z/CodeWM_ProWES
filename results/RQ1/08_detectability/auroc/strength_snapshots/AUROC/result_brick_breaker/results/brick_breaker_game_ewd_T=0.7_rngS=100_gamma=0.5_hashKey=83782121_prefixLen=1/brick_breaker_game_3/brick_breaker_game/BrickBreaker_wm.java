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
    private static final int PADDLE_SPEED = 10;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 100) / BRICK_COLUMNS;
    private static final int BRICK_HEIGHT = 20;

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
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, BALL_SPEED);

        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeBricks() {
        bricks.clear();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                bricks.add(new Brick(50 + col * BRICK_WIDTH, 50 + row * BRICK_HEIGHT, BRICK_WIDTH, BRICK_HEIGHT));
            }
        }
    }

    public void startGame() {
        score = 0;
        lives = 3;
        initializeBricks();
        paddle.resetPosition();
        ball.resetPosition();
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();

        if (lives == 0 || bricks.isEmpty()) {
            timer.stop();
            restartGame();
        }
    }

    public void drawGame(Graphics g) {
        g.setColor(Color.GRAY);
        paddle.draw(g);
        g.setColor(Color.GREEN);
        ball.draw(g);
        g.setColor(Color.RED);
        for (Brick brick : bricks) {
            brick.draw(g);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);
    }

    public void checkCollisions() {
        if (ball.getY() + ball.getDiameter() >= HEIGHT) {
            lives--;
            ball.resetPosition();
        }

        if (ball.getX() <= 0 || ball.getX() + ball.getDiameter() >= WIDTH) {
            ball.reverseX();
        }

        if (ball.getY() <= 0) {
            ball.reverseY();
        }

        if (paddle.intersects(ball)) {
            ball.reverseY();
        }

        for (Brick brick : bricks) {
            if (brick.isBroken()) {
                continue;
            }
            if (brick.intersects(ball)) {
                brick.breakBrick();
                ball.reverseY();
                score += 10;
            }
        }
    }

    public void restartGame() {
        String message = (bricks.isEmpty()) ? "You Win!" : "Game Over!";
        JOptionPane.showMessageDialog(this, message);
        startGame();
    }

    public void runTests() {
        // Placeholder for self-tests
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
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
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
        private final Rectangle shape;
        private boolean isBroken;

        public Brick(int x, int y, int width, int height) {
            shape = new Rectangle(x, y, width, height);
            isBroken = false;
        }

        public void draw(Graphics g) {
            if (!isBroken) {
                g.fillRect(shape.x, shape.y, shape.width, shape.height);
            }
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public boolean intersects(Ball ball) {
            return !isBroken && shape.intersects(ball.getShape());
        }
    }

    private class Paddle {
        private final Rectangle shape;
        private final int speed;

        public Paddle(int x, int y) {
            shape = new Rectangle(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
            speed = PADDLE_SPEED;
        }

        public void draw(Graphics g) {
            g.fillRect(shape.x, shape.y, shape.width, shape.height);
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

        public boolean intersects(Ball ball) {
            return shape.intersects(ball.getShape());
        }

        public void resetPosition() {
            shape.x = (WIDTH - PADDLE_WIDTH) / 2;
            shape.y = HEIGHT - PADDLE_HEIGHT - 10;
        }
    }

    private class Ball {
        private final Rectangle shape;
        private int dx, dy;

        public Ball(int x, int y, int speed) {
            shape = new Rectangle(x, y, BALL_DIAMETER, BALL_DIAMETER);
            dx = speed;
            dy = -speed;
        }

        public void draw(Graphics g) {
            g.fillOval(shape.x, shape.y, shape.width, shape.height);
        }

        public void move() {
            shape.x += dx;
            shape.y += dy;
        }

        public void reverseX() {
            dx = -dx;
        }

        public void reverseY() {
            dy = -dy;
        }

        public Rectangle getShape() {
            return shape;
        }

        public int getX() {
            return shape.x;
        }

        public int getY() {
            return shape.y;
        }

        public int getDiameter() {
            return shape.width;
        }

        public void resetPosition() {
            shape.x = WIDTH / 2;
            shape.y = HEIGHT / 2;
            dx = BALL_SPEED;
            dy = -BALL_SPEED;
        }
    }
}