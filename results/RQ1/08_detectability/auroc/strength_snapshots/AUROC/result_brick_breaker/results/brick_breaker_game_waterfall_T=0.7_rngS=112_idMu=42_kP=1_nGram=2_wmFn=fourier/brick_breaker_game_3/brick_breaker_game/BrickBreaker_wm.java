package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_DIAMETER = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROW_COUNT = 5;
    private static final int COLUMN_COUNT = 10;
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
        createBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);

        score = 0;
        lives = 3;

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        for (int row = 0; row < ROW_COUNT; row++) {
            for (int col = 0; col < COLUMN_COUNT; col++) {
                bricks.add(new Brick(col * (BRICK_WIDTH + 5) + 30, row * (BRICK_HEIGHT + 5) + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBricks(g);
        drawPaddle(g);
        drawBall(g);
        showScoreAndLives(g);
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
        g.fillOval(ball.getX(), ball.getY(), BALL_DIAMETER, BALL_DIAMETER);
    }

    private void showScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    public void updateGame() {
        ball.move();

        if (ball.getY() + BALL_DIAMETER >= HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                resetBallPosition();
            }
        }

        if (ball.getY() <= 0) {
            ball.bounce('y');
        }
        if (ball.getX() <= 0 || ball.getX() + BALL_DIAMETER >= WIDTH) {
            ball.bounce('x');
        }
    }

    private void resetBallPosition() {
        ball.setX(WIDTH / 2 - BALL_DIAMETER / 2);
        ball.setY(HEIGHT / 2 - BALL_DIAMETER / 2);
    }

    public void checkCollisions() {
        // Check collision with paddle
        if (ball.getY() + BALL_DIAMETER >= paddle.getY()
                && ball.getX() + BALL_DIAMETER >= paddle.getX()
                && ball.getX() <= paddle.getX() + PADDLE_WIDTH) {
            ball.bounce('y');
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                Rectangle brickRect = new Rectangle(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
                Rectangle ballRect = new Rectangle(ball.getX(), ball.getY(), BALL_DIAMETER, BALL_DIAMETER);

                if (brickRect.intersects(ballRect)) {
                    brick.breakBrick();
                    score += 10;
                    ball.bounce('y');
                }
            }
        }
    }

    public void restartGame() {
        bricks.clear();
        createBricks();
        paddle.resetPosition(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        resetBallPosition();
        score = 0;
        lives = 3;
    }

    public void runTests() {
        // Self-tests can be added here if necessary
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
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
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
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

    private class Paddle {
        private int x;
        private int y;
        private int speed;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
            this.speed = 15;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void moveLeft() {
            if (x > 0) {
                x -= speed;
            }
        }

        public void moveRight() {
            if (x < WIDTH - PADDLE_WIDTH) {
                x += speed;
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
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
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

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            } else if (axis == 'y') {
                velocityY = -velocityY;
            }
        }
    }
}