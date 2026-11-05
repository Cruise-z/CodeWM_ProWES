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
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;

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
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2);

        int offsetX = (WIDTH - BRICK_COLUMNS * BRICK_WIDTH) / 2;
        int offsetY = 50;
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                bricks.add(new Brick(offsetX + col * BRICK_WIDTH, offsetY + row * BRICK_HEIGHT));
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
                g.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g.setColor(Color.BLUE);
        g.fillRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g.setColor(Color.GREEN);
        g.fillOval(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER);

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);

        // Draw lives
        g.drawString("Lives: " + lives, WIDTH - 120, 30);

        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        if (lives > 0 && !bricks.isEmpty()) {
            ball.move();
        }
    }

    private void checkCollisions() {
        // Check ball collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_DIAMETER) {
            ball.velocityX = -ball.velocityX;
        }
        if (ball.positionY <= 0) {
            ball.velocityY = -ball.velocityY;
        }
        if (ball.positionY >= HEIGHT - BALL_DIAMETER) {
            lives--;
            restartGame();
        }

        // Check ball collision with paddle
        if (ball.positionY + BALL_DIAMETER >= paddle.positionY &&
            ball.positionX + BALL_DIAMETER >= paddle.positionX &&
            ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounce();
        }

        // Check ball collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken &&
                ball.positionX + BALL_DIAMETER > brick.positionX &&
                ball.positionX < brick.positionX + BRICK_WIDTH &&
                ball.positionY + BALL_DIAMETER > brick.positionY &&
                ball.positionY < brick.positionY + BRICK_HEIGHT) {
                ball.bounce();
                brick.breakBrick();
                score += 10;
            }
        }

        // Remove broken bricks
        bricks.removeIf(brick -> brick.isBroken);
    }

    private void restartGame() {
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2);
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
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    class Brick {
        int positionX;
        int positionY;
        boolean isBroken;

        Brick(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.isBroken = false;
        }

        void breakBrick() {
            this.isBroken = true;
        }
    }

    class Paddle {
        int positionX;
        int positionY;

        Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 10;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 2;
            this.velocityY = 2;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce() {
            velocityY = -velocityY;
        }
    }
}