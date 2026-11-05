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
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2, BALL_DIAMETER, BALL_SPEED);

        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeBricks() {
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
        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            return;
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            return;
        }

        paddle.draw(g);
        ball.draw(g);
        for (Brick brick : bricks) {
            brick.draw(g);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 25);
        g.drawString("Lives: " + lives, WIDTH - 100, 25);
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
        if (ball.y + ball.diameter >= HEIGHT) {
            lives--;
            if (lives > 0) {
                ball.resetPosition();
            } else {
                timer.stop();
            }
        }

        if (ball.y <= 0) {
            ball.reverseYDirection();
        }

        if (ball.x <= 0 || ball.x + ball.diameter >= WIDTH) {
            ball.reverseXDirection();
        }

        if (ball.intersects(paddle)) {
            ball.reverseYDirection();
        }

        ArrayList<Brick> bricksToRemove = new ArrayList<>();
        for (Brick brick : bricks) {
            if (ball.intersects(brick)) {
                ball.reverseYDirection();
                brick.breakBrick();
                bricksToRemove.add(brick);
                score += 10;
            }
        }

        bricks.removeAll(bricksToRemove);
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

    public void startGame() {
        initializeBricks();
        paddle.resetPosition();
        ball.resetPosition();
        score = 0;
        lives = 3;
        timer.start();
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Self-testing logic can be added here
        System.out.println("Running tests...");
        // Example test: Check if the ball bounces off the paddle correctly
        paddle.setPosition(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball.setPosition(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT - PADDLE_HEIGHT - BALL_DIAMETER);
        ball.setVelocity(0, -BALL_SPEED);
        updateGame();
        assert ball.getVelocityY() > 0 : "Ball did not bounce off the paddle correctly";
        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Brick Breaker");
            BrickBreaker game = new BrickBreaker();
            frame.add(game);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            game.runTests();
        });
    }

    private class Brick {
        private final int x;
        private final int y;
        private final int width;
        private final int height;
        private boolean isBroken;

        public Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        public void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(x, y, width, height);
            }
        }

        public void breakBrick() {
            isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }
    }

    private class Paddle {
        private int x;
        private final int y;
        private final int width;
        private final int height;

        public Paddle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, y, width, height);
        }

        public void moveLeft() {
            if (x > 0) {
                x -= 10;
            }
        }

        public void moveRight() {
            if (x + width < WIDTH) {
                x += 10;
            }
        }

        public void resetPosition() {
            x = WIDTH / 2 - PADDLE_WIDTH / 2;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }
    }

    private class Ball {
        private int x;
        private int y;
        private final int diameter;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y, int diameter, int speed) {
            this.x = x;
            this.y = y;
            this.diameter = diameter;
            this.velocityX = speed;
            this.velocityY = -speed;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, diameter, diameter);
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounce() {
            reverseXDirection();
            reverseYDirection();
        }

        public void reverseXDirection() {
            velocityX = -velocityX;
        }

        public void reverseYDirection() {
            velocityY = -velocityY;
        }

        public void resetPosition() {
            x = WIDTH / 2 - diameter / 2;
            y = HEIGHT / 2 - diameter / 2;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void setVelocity(int velocityX, int velocityY) {
            this.velocityX = velocityX;
            this.velocityY = velocityY;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getVelocityX() {
            return velocityX;
        }

        public int getVelocityY() {
            return velocityY;
        }

        public int getDiameter() {
            return diameter;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, diameter, diameter);
        }

        public boolean intersects(Rectangle rect) {
            return getBounds().intersects(rect);
        }
    }
}