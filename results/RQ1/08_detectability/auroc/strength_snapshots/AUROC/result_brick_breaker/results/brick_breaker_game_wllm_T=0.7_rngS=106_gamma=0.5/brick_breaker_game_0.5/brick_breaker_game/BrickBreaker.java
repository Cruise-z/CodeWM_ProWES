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
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, BALL_SIZE, BALL_SIZE);

        int brickXOffset = (WIDTH - (BRICK_WIDTH * COLS)) / 2;
        int brickYOffset = 50;
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                bricks.add(new Brick(brickXOffset + j * BRICK_WIDTH, brickYOffset + i * BRICK_HEIGHT, BRICK_WIDTH, BRICK_HEIGHT));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.RED);
                g.fillRect(brick.positionX, brick.positionY, brick.width, brick.height);
            }
        }

        // Draw paddle
        g.setColor(Color.BLUE);
        g.fillRect(paddle.positionX, paddle.positionY, paddle.width, paddle.height);

        // Draw ball
        g.setColor(Color.GREEN);
        g.fillOval(ball.positionX, ball.positionY, ball.width, ball.height);

        // Draw score and lives
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);

        // Game over condition
        if (lives == 0 || bricks.stream().noneMatch(brick -> !brick.isBroken)) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();

        // Check for collisions with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - ball.width) {
            ball.bounce('x');
        }
        if (ball.positionY <= 0) {
            ball.bounce('y');
        }
        if (ball.positionY >= HEIGHT - ball.height) {
            lives--;
            restartGame();
        }

        // Check for collision with paddle
        if (ball.positionY + ball.height >= paddle.positionY &&
            ball.positionX + ball.width >= paddle.positionX &&
            ball.positionX <= paddle.positionX + paddle.width) {
            ball.bounce('y');
        }

        // Check for collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionX + ball.width > brick.positionX &&
                ball.positionX < brick.positionX + brick.width &&
                ball.positionY + ball.height > brick.positionY &&
                ball.positionY < brick.positionY + brick.height) {
                brick.breakBrick();
                ball.bounce('y');
                score += 10;
            }
        }
    }

    private void checkCollisions() {
        // Collision checks are handled in updateGame method
    }

    private void restartGame() {
        ball.positionX = WIDTH / 2;
        ball.positionY = HEIGHT / 2;
        ball.velocityX = 2;
        ball.velocityY = 2;
    }

    private void runTests() {
        // Placeholder for self-tests
    }

    public void startGame() {
        initializeGame();
        repaint();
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
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    class Brick {
        int positionX;
        int positionY;
        int width;
        int height;
        boolean isBroken;

        Brick(int x, int y, int w, int h) {
            this.positionX = x;
            this.positionY = y;
            this.width = w;
            this.height = h;
            this.isBroken = false;
        }

        void breakBrick() {
            this.isBroken = true;
        }
    }

    class Paddle {
        int positionX;
        int positionY;
        int width;
        int height;

        Paddle(int x, int y, int w, int h) {
            this.positionX = x;
            this.positionY = y;
            this.width = w;
            this.height = h;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - width) {
                positionX += 10;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int width;
        int height;
        int velocityX;
        int velocityY;

        Ball(int x, int y, int w, int h) {
            this.positionX = x;
            this.positionY = y;
            this.width = w;
            this.height = h;
            this.velocityX = 2;
            this.velocityY = 2;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            } else if (axis == 'y') {
                velocityY = -velocityY;
            }
        }
    }
}