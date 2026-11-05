package com.example;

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
    private ArrayList<Brick> bricks = new ArrayList<>();
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_DIAMETER = 20;
    private static final int BALL_SPEED = 2;
    private static final int PADDLE_SPEED = 5;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = WIDTH / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;

    public BrickBreaker() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        initGame();
        timer = new Timer(10, this);
        timer.start();
    }

    private void initGame() {
        bricks.clear();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH, row * BRICK_HEIGHT + 50, BRICK_WIDTH, BRICK_HEIGHT));
            }
        }
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball((WIDTH - BALL_DIAMETER) / 2, (HEIGHT - BALL_DIAMETER) / 2, BALL_DIAMETER, BALL_DIAMETER, BALL_SPEED);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBricks(g);
        drawPaddle(g);
        drawBall(g);
        drawScoreAndLives(g);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.RED);
                g.fillRect(brick.x, brick.y, brick.width, brick.height);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(paddle.positionX, paddle.positionY, paddle.width, paddle.height);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillOval(ball.positionX, ball.positionY, ball.diameter, ball.diameter);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        drawGame();
    }

    private void updateGame() {
        ball.move();
        if (ball.positionY > HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition();
            }
        }
    }

    private void checkCollisions() {
        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounce(brick);
                score += 10;
            }
        }

        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - ball.diameter) {
            ball.bounceHorizontal();
        }
        if (ball.positionY <= 0) {
            ball.bounceVertical();
        }

        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceVertical();
        }
    }

    private void drawGame() {
        repaint();
    }

    private void restartGame() {
        initGame();
        score = 0;
        lives = 3;
    }

    public void runTests() {
        // Self-test logic can be added here
        System.out.println("Running tests...");
        // Example test: Check if the ball bounces off a brick correctly
        Brick testBrick = new Brick(50, 50, BRICK_WIDTH, BRICK_HEIGHT);
        Ball testBall = new Ball(75, 60, BALL_DIAMETER, BALL_DIAMETER, BALL_SPEED);
        testBall.bounce(testBrick);
        if (testBall.velocityY < 0) {
            System.out.println("Test passed: Ball bounces off brick.");
        } else {
            System.out.println("Test failed: Ball did not bounce off brick.");
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);

        // Run tests
        game.runTests();
    }

    class Brick {
        int x, y, width, height;
        boolean isBroken;

        Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }

        boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
        }

        void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        int positionX, positionY, width, height;

        Paddle(int positionX, int positionY, int width, int height) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.width = width;
            this.height = height;
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, width, height);
        }

        void moveLeft() {
            positionX = Math.max(positionX - PADDLE_SPEED, 0);
        }

        void moveRight() {
            positionX = Math.min(positionX + PADDLE_SPEED, WIDTH - width);
        }
    }

    class Ball {
        int positionX, positionY, diameter, velocityX, velocityY;

        Ball(int positionX, int positionY, int diameter, int velocityX, int velocityY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.diameter = diameter;
            this.velocityX = velocityX;
            this.velocityY = -velocityY; // Start moving upwards
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, diameter, diameter);
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void resetPosition() {
            positionX = (WIDTH - diameter) / 2;
            positionY = (HEIGHT - diameter) / 2;
            velocityX = BALL_SPEED;
            velocityY = -BALL_SPEED;
        }

        void bounce(Brick brick) {
            if (positionY + diameter <= brick.y || positionY >= brick.y + brick.height) {
                bounceHorizontal();
            } else {
                bounceVertical();
            }
        }

        void bounceHorizontal() {
            velocityX = -velocityX;
        }

        void bounceVertical() {
            velocityY = -velocityY;
        }
    }
}