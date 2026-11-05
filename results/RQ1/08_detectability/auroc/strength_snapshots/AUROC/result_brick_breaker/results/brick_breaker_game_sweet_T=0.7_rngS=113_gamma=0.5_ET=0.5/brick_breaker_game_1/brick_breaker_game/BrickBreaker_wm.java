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
    private static final int PADDLE_HEIGHT = 10;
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

        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, -1, -1);

        createBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        for (int row = 0; row < ROW_COUNT; row++) {
            for (int col = 0; col < COLUMN_COUNT; col++) {
                int x = col * (BRICK_WIDTH + 5) + 30;
                int y = row * (BRICK_HEIGHT + 5) + 30;
                bricks.add(new Brick(x, y));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        drawBricks(g);
        drawPaddle(g);
        drawBall(g);
        drawScoreAndLives(g);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getX(), paddle.getY(), PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.getX(), ball.getY(), BALL_SIZE, BALL_SIZE);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
        paddle.move();
    }

    private void checkCollisions() {
        if (ball.getX() <= 0 || ball.getX() >= WIDTH - BALL_SIZE) {
            ball.bounceHorizontal();
        }
        if (ball.getY() <= 0) {
            ball.bounceVertical();
        }
        if (ball.getY() >= HEIGHT - BALL_SIZE) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition();
            }
        }

        if (ball.intersects(paddle)) {
            ball.bounceVertical();
        }

        for (Brick brick : bricks) {
            if (brick.isBroken()) continue;
            if (ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounceVertical();
                if (bricks.stream().noneMatch(Brick::isBroken)) {
                    restartGame();
                }
            }
        }
    }

    private void restartGame() {
        lives = 3;
        score = 0;
        createBricks();
        ball.resetPosition();
        paddle.resetPosition();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                paddle.setMoveLeft(true);
                break;
            case KeyEvent.VK_RIGHT:
                paddle.setMoveRight(true);
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                paddle.setMoveLeft(false);
                break;
            case KeyEvent.VK_RIGHT:
                paddle.setMoveRight(false);
                break;
        }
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

    class Brick {
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        private int x;
        private int y;
        private boolean moveLeft;
        private boolean moveRight;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
            this.moveLeft = false;
            this.moveRight = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void setMoveLeft(boolean moveLeft) {
            this.moveLeft = moveLeft;
        }

        public void setMoveRight(boolean moveRight) {
            this.moveRight = moveRight;
        }

        public void move() {
            if (moveLeft && x > 0) {
                x -= 10;
            }
            if (moveRight && x < WIDTH - PADDLE_WIDTH) {
                x += 10;
            }
        }

        public void resetPosition() {
            x = WIDTH / 2 - PADDLE_WIDTH / 2;
            y = HEIGHT - PADDLE_HEIGHT - 10;
        }
    }

    class Ball {
        private int x;
        private int y;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y, int velocityX, int velocityY) {
            this.x = x;
            this.y = y;
            this.velocityX = velocityX;
            this.velocityY = velocityY;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounceHorizontal() {
            velocityX = -velocityX;
        }

        public void bounceVertical() {
            velocityY = -velocityY;
        }

        public void resetPosition() {
            x = WIDTH / 2;
            y = HEIGHT / 2;
            velocityX = -1;
            velocityY = -1;
        }

        public boolean intersects(Rectangle rect) {
            return new Rectangle(x, y, BALL_SIZE, BALL_SIZE).intersects(rect);
        }

        public boolean intersects(Brick brick) {
            return intersects(new Rectangle(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT));
        }
    }
}