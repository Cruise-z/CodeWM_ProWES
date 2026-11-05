package com.example.games;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    private static final int WIDTH = 600;
    private static final int HEIGHT = 800;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 60;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROW_COUNT = 5;
    private static final int COL_COUNT = 10;
    private static final int DELAY = 10;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        for (int i = 0; i < ROW_COUNT; i++) {
            for (int j = 0; j < COL_COUNT; j++) {
                bricks.add(new Brick(j * (BRICK_WIDTH + 5), i * (BRICK_HEIGHT + 5)));
            }
        }

        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball((WIDTH - BALL_SIZE) / 2, (HEIGHT - BALL_SIZE) / 2);

        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void startGame() {
        // Start or resume the game
        timer.start();
    }

    public void updateGame() {
        // Update game state
        ball.move();

        if (ball.getPositionY() + ball.getSize() >= HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                resetBallPosition();
            }
        }
    }

    public void drawGame() {
        // Draw game components
        Graphics g = this.getGraphics();
        if (g != null) {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, WIDTH, HEIGHT);

            g.setColor(Color.GREEN);
            g.fillRect(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);

            g.setColor(Color.WHITE);
            g.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_SIZE, BALL_SIZE);

            for (Brick brick : bricks) {
                if (!brick.isBroken()) {
                    g.setColor(Color.RED);
                    g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
                }
            }

            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, 20, 20);
            g.drawString("Lives: " + lives, WIDTH - 100, 20);

            g.dispose();
        }
    }

    public void checkCollisions() {
        // Check for collisions
        if (ball.getPositionY() <= 0) {
            ball.bounce('y');
        }
        if (ball.getPositionX() <= 0 || ball.getPositionX() + ball.getSize() >= WIDTH) {
            ball.bounce('x');
        }
        if (ball.intersects(paddle)) {
            ball.bounce('y');
        }
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounce('y');
                if (bricks.stream().noneMatch(Brick::isBroken)) {
                    restartGame();
                }
            }
        }
    }

    public void restartGame() {
        // Restart the game
        bricks.clear();
        for (int i = 0; i < ROW_COUNT; i++) {
            for (int j = 0; j < COL_COUNT; j++) {
                bricks.add(new Brick(j * (BRICK_WIDTH + 5), i * (BRICK_HEIGHT + 5)));
            }
        }
        score = 0;
        lives = 3;
        resetBallPosition();
    }

    public void runTests() {
        // Self-test the game components
        System.out.println("Running tests...");

        // Example test: Check ball collision with paddle
        ball.setPositionX(paddle.getPositionX() + PADDLE_WIDTH / 2 - BALL_SIZE / 2);
        ball.setPositionY(paddle.getPositionY() - BALL_SIZE);
        checkCollisions();
        if (ball.getVelocityY() > 0) {
            System.out.println("Test passed: Ball correctly bounces off paddle.");
        } else {
            System.out.println("Test failed: Ball does not bounce off paddle.");
        }

        // Reset ball position after test
        resetBallPosition();
    }

    private void resetBallPosition() {
        ball.setPositionX((WIDTH - BALL_SIZE) / 2);
        ball.setPositionY((HEIGHT - BALL_SIZE) / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Game loop
        updateGame();
        checkCollisions();
        drawGame();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        // Handle key presses for paddle movement
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        game.runTests(); // Run self-tests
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
            isBroken = true;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    private class Paddle {
        private int positionX;
        private int positionY;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void moveLeft() {
            positionX = Math.max(positionX - 10, 0);
        }

        public void moveRight() {
            positionX = Math.min(positionX + 10, WIDTH - PADDLE_WIDTH);
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;
        private int size;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = 2;
            this.velocityY = -2;
            this.size = BALL_SIZE;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public int getSize() {
            return size;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            } else if (axis == 'y') {
                velocityY = -velocityY;
            }
        }

        public boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
        }

        private Rectangle getBounds() {
            return new Rectangle(positionX, positionY, size, size);
        }
    }
}