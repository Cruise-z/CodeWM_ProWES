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
    private static final int DELAY = 10;

    public BrickBreaker() {
        initializeGame();
    }

    private void initializeGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        createBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        int rows = 5;
        int cols = 10;
        int brickWidth = WIDTH / cols;
        int brickHeight = 20;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                bricks.add(new Brick(j * brickWidth, i * brickHeight));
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
            if (!brick.isBroken) {
                g.setColor(Color.RED);
                g.fillRect(brick.positionX, brick.positionY, Brick.WIDTH, Brick.HEIGHT);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, paddle.positionY, Paddle.WIDTH, Paddle.HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.positionX, ball.positionY, Ball.DIAMETER, Ball.DIAMETER);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 50, 30);
        g.drawString("Lives: " + lives, WIDTH - 150, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        paddle.update();
        ball.move();
    }

    private void checkCollisions() {
        checkPaddleCollision();
        checkBrickCollision();
        checkWallCollision();
    }

    private void checkPaddleCollision() {
        if (ball.positionY + Ball.DIAMETER >= paddle.positionY &&
            ball.positionY + Ball.DIAMETER <= paddle.positionY + Paddle.HEIGHT &&
            ball.positionX + Ball.DIAMETER / 2 >= paddle.positionX &&
            ball.positionX + Ball.DIAMETER / 2 <= paddle.positionX + Paddle.WIDTH) {
            ball.bounceY();
        }
    }

    private void checkBrickCollision() {
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounce();
                score += 10;
            }
        }
    }

    private void checkWallCollision() {
        if (ball.positionX <= 0 || ball.positionX + Ball.DIAMETER >= WIDTH) {
            ball.bounceX();
        }
        if (ball.positionY <= 0) {
            ball.bounceY();
        }
        if (ball.positionY + Ball.DIAMETER >= HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                resetBall();
            }
        }
    }

    private void resetBall() {
        ball.resetPosition(WIDTH / 2, HEIGHT / 2);
    }

    private void restartGame() {
        score = 0;
        lives = 3;
        createBricks();
        resetBall();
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
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    class Brick {
        static final int WIDTH = 75;
        static final int HEIGHT = 20;
        int positionX;
        int positionY;
        boolean isBroken;

        Brick(int x, int y) {
            positionX = x;
            positionY = y;
            isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }

        boolean intersects(Brick other) {
            return false; // Simplified for demonstration
        }

        boolean intersects(Ball ball) {
            return ball.positionX + Ball.DIAMETER > positionX &&
                   ball.positionX < positionX + WIDTH &&
                   ball.positionY + Ball.DIAMETER > positionY &&
                   ball.positionY < positionY + HEIGHT;
        }
    }

    class Paddle {
        static final int WIDTH = 100;
        static final int HEIGHT = 10;
        int positionX;
        int positionY;
        int velocityX = 5;

        Paddle(int x, int y) {
            positionX = x;
            positionY = y;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= velocityX;
            }
        }

        void moveRight() {
            if (positionX + WIDTH < WIDTH) {
                positionX += velocityX;
            }
        }

        void update() {
            // Additional logic can be added here if needed
        }
    }

    class Ball {
        static final int DIAMETER = 20;
        int positionX;
        int positionY;
        int velocityX = 2;
        int velocityY = 2;

        Ball(int x, int y) {
            positionX = x;
            positionY = y;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounceX() {
            velocityX = -velocityX;
        }

        void bounceY() {
            velocityY = -velocityY;
        }

        void bounce() {
            bounceX();
            bounceY();
        }

        void resetPosition(int x, int y) {
            positionX = x;
            positionY = y;
        }
    }
}