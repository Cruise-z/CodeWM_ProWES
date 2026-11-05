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
    private static final int BALL_DIAMETER = 20;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;
    private static final int DELAY = 10;

    private Timer timer;
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public BrickBreaker() {
        initializeGame();
        setFocusable(true);
        addKeyListener(this);
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 50, i * BRICK_HEIGHT + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (lives > 0) {
            drawBricks(g);
            drawPaddle(g);
            drawBall(g);
            drawScoreAndLives(g);
        } else {
            drawGameOver(g);
        }
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(brick.x, brick.y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 70, 20);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        if (lives > 0) {
            paddle.update();
            ball.move();
        }
    }

    private void checkCollisions() {
        if (ball.positionY + BALL_DIAMETER >= HEIGHT) {
            lives--;
            restartGame();
        }

        if (ball.positionX <= 0 || ball.positionX + BALL_DIAMETER >= WIDTH) {
            ball.bounceX();
        }

        if (ball.positionY <= 0) {
            ball.bounceY();
        }

        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounceY();
                score += 10;
            }
        }
    }

    private void restartGame() {
        ball.resetPosition(WIDTH / 2, HEIGHT / 2);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.leftPressed = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.rightPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.leftPressed = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.rightPressed = false;
        }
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

    private static class Brick {
        int x;
        int y;
        boolean isBroken;

        Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }

        boolean intersects(Ball ball) {
            return ball.positionX + ball.diameter > x &&
                   ball.positionX < x + BRICK_WIDTH &&
                   ball.positionY + ball.diameter > y &&
                   ball.positionY < y + BRICK_HEIGHT;
        }
    }

    private static class Paddle {
        int positionX;
        int positionY;
        boolean leftPressed;
        boolean rightPressed;
        static final int SPEED = 10;

        Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.leftPressed = false;
            this.rightPressed = false;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= SPEED;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += SPEED;
            }
        }

        void update() {
            if (leftPressed) {
                moveLeft();
            }
            if (rightPressed) {
                moveRight();
            }
        }
    }

    private static class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;
        int diameter;

        Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 2;
            this.velocityY = -2;
            this.diameter = BALL_DIAMETER;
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

        void resetPosition(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = 2;
            velocityY = -2;
        }

        boolean intersects(Paddle paddle) {
            return positionX + diameter > paddle.positionX &&
                   positionX < paddle.positionX + PADDLE_WIDTH &&
                   positionY + diameter > paddle.positionY &&
                   positionY < paddle.positionY + PADDLE_HEIGHT;
        }
    }
}