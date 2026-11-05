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
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
    private static final int DELAY = 10;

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
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                int x = col * (BRICK_WIDTH + 5) + 30;
                int y = row * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT));
            }
        }

        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, BALL_SIZE, BALL_SIZE);

        score = 0;
        lives = 3;

        timer = new Timer(DELAY, this);
        timer.start();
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
                g2d.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            }
        }

        // Draw paddle
        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());

        // Draw ball
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(ball.getX(), ball.getY(), ball.getWidth(), ball.getHeight());

        // Draw score
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Verdana", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 30, 30);

        // Draw lives
        g2d.drawString("Lives: " + lives, WIDTH - 120, 30);

        // Game over or win condition
        if (lives == 0 || bricks.stream().allMatch(Brick::isBroken)) {
            timer.stop();
            String message = (lives == 0) ? "Game Over" : "You Win!";
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Verdana", Font.BOLD, 40));
            FontMetrics fm = g2d.getFontMetrics();
            int centerX = (WIDTH - fm.stringWidth(message)) / 2;
            g2d.drawString(message, centerX, HEIGHT / 2);
            g2d.drawString("Press Enter to Restart", centerX, HEIGHT / 2 + 50);
        }
    }

    private void updateGame() {
        ball.move();

        if (ball.getX() <= 0 || ball.getX() >= WIDTH - ball.getWidth()) {
            ball.bounceX();
        }

        if (ball.getY() <= 0) {
            ball.bounceY();
        } else if (ball.getY() >= HEIGHT - ball.getHeight()) {
            lives--;
            restartGame();
        }

        checkCollisions();
    }

    private void checkCollisions() {
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        // Check collision with bricks
        bricks.forEach(brick -> {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounceY();
                score += 10;
            }
        });
    }

    private void restartGame() {
        ball.reset(WIDTH / 2, HEIGHT / 2);
        paddle.reset((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);

        if (lives == 0) {
            score = 0;
            bricks.clear();
            for (int row = 0; row < BRICK_ROWS; row++) {
                for (int col = 0; col < BRICK_COLUMNS; col++) {
                    int x = col * (BRICK_WIDTH + 5) + 30;
                    int y = row * (BRICK_HEIGHT + 5) + 50;
                    bricks.add(new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT));
                }
            }
            lives = 3;
        }
    }

    private void runTests() {
        // Placeholder for self-tests
        System.out.println("Running tests...");
        // Add test cases here
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        } else if (key == KeyEvent.VK_ENTER && (lives == 0 || bricks.stream().allMatch(Brick::isBroken))) {
            restartGame();
            timer.start();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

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

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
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

        public boolean intersects(Rectangle rect) {
            return new Rectangle(x, y, width, height).intersects(rect);
        }
    }

    private class Paddle {
        private int x;
        private int y;
        private int width;
        private int height;

        public Paddle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        public void moveLeft() {
            if (x > 0) {
                x -= 10;
            }
        }

        public void moveRight() {
            if (x < WIDTH - width) {
                x += 10;
            }
        }

        public void reset(int x, int y) {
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
            return width;
        }

        public int getHeight() {
            return height;
        }
    }

    private class Ball {
        private int x;
        private int y;
        private int width;
        private int height;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.velocityX = 2;
            this.velocityY = 2;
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

        public void reset(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocityX = 2;
            this.velocityY = 2;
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

        public boolean intersects(Rectangle rect) {
            return new Rectangle(x, y, width, height).intersects(rect);
        }
    }
}