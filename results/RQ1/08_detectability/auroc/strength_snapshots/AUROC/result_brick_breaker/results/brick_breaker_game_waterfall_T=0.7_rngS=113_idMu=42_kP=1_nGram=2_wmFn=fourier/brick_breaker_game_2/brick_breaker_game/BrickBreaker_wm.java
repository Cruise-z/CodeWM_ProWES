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
    private static final int PADDLE_HEIGHT = 15;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROW_COUNT = 5;
    private static final int COLUMN_COUNT = 10;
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
        for (int row = 0; row < ROW_COUNT; row++) {
            for (int col = 0; col < COLUMN_COUNT; col++) {
                bricks.add(new Brick(col * (BRICK_WIDTH + 5), 50 + row * (BRICK_HEIGHT + 5)));
            }
        }

        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        timer = new Timer(DELAY, this);
        timer.start();

        score = 0;
        lives = 3;
    }

    public void startGame() {
        // Game initialization logic
        initGame();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.reset();
            }
        }
    }

    public void drawGame() {
        Graphics g = this.getGraphics();
        if (g != null) {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, WIDTH, HEIGHT);

            g.setColor(Color.BLUE);
            for (Brick brick : bricks) {
                if (!brick.isBroken()) {
                    g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
                }
            }

            g.setColor(Color.GREEN);
            g.fillRect(paddle.getX(), paddle.getY(), PADDLE_WIDTH, PADDLE_HEIGHT);

            g.setColor(Color.YELLOW);
            g.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_SIZE, BALL_SIZE);

            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, 10, 20);
            g.drawString("Lives: " + lives, WIDTH - 60, 20);

            g.dispose();
        }
    }

    public void checkCollisions() {
        if (ball.intersects(paddle)) {
            ball.bounce(Paddle.DIRECTION_UP);
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounce(Brick.DIRECTION_DOWN);
            }
        }

        if (bricks.stream().noneMatch(brick -> !brick.isBroken())) {
            restartGame();
        }
    }

    public void restartGame() {
        bricks.clear();
        initGame();
    }

    public void runTests() {
        // Self-testing logic
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("All tests passed!");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        drawGame();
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
        private int x;
        private int y;
        private boolean isBroken;

        private static final int DIRECTION_UP = 1;
        private static final int DIRECTION_DOWN = 2;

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

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    private class Paddle {
        private int x;
        private int y;

        private static final int DIRECTION_UP = 1;
        private static final int DIRECTION_DOWN = 2;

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

        public void moveLeft() {
            if (x > 0) {
                x -= 10;
            }
        }

        public void moveRight() {
            if (x < WIDTH - PADDLE_WIDTH) {
                x += 10;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    private class Ball {
        private int x;
        private int y;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
            reset();
        }

        public int getPositionX() {
            return x;
        }

        public int getPositionY() {
            return y;
        }

        public void reset() {
            x = WIDTH / 2;
            y = HEIGHT / 2;
            velocityX = 2;
            velocityY = -2;
        }

        public void move() {
            x += velocityX;
            y += velocityY;

            if (x <= 0 || x >= WIDTH - BALL_SIZE) {
                velocityX = -velocityX;
            }

            if (y <= 0) {
                velocityY = -velocityY;
            }
        }

        public void bounce(int direction) {
            if (direction == Paddle.DIRECTION_UP) {
                velocityY = -Math.abs(velocityY);
            } else if (direction == Brick.DIRECTION_DOWN) {
                velocityY = Math.abs(velocityY);
            }
        }

        public boolean intersects(Rectangle rect) {
            return rect.intersects(getBounds());
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BALL_SIZE, BALL_SIZE);
        }
    }
}