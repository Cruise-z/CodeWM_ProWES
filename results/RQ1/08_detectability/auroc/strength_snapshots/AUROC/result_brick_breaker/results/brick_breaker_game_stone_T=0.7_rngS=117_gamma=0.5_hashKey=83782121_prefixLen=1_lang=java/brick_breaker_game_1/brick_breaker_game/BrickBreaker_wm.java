package com.example.games;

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
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH + 30, row * BRICK_HEIGHT + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void drawGame(Graphics g) {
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
        g.setColor(Color.YELLOW);
        g.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

        // Draw score and lives
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);

        if (lives == 0) {
            g.drawString("Game Over", WIDTH / 2 - 50, HEIGHT / 2);
            timer.stop();
        }

        if (bricks.isEmpty()) {
            g.drawString("You Win!", WIDTH / 2 - 50, HEIGHT / 2);
            timer.stop();
        }
    }

    public void checkCollisions() {
        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_SIZE) {
            ball.bounceX();
        }
        if (ball.positionY <= 0) {
            ball.bounceY();
        }
        if (ball.positionY >= HEIGHT - BALL_SIZE) {
            lives--;
            restartGame();
        }

        // Check collision with paddle
        if (ball.positionY + BALL_SIZE >= paddle.positionY &&
            ball.positionX + BALL_SIZE >= paddle.positionX &&
            ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounceY();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken &&
                ball.positionX + BALL_SIZE > brick.positionX &&
                ball.positionX < brick.positionX + BRICK_WIDTH &&
                ball.positionY + BALL_SIZE > brick.positionY &&
                ball.positionY < brick.positionY + BRICK_HEIGHT) {
                brick.breakBrick();
                score++;
                ball.bounceY();
            }
        }

        // Remove broken bricks
        bricks.removeIf(brick -> brick.isBroken);
    }

    public void restartGame() {
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
    }

    public void runTests() {
        // Placeholder for tests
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
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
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

    private class Paddle {
        int positionX;
        int positionY;
        private static final int MOVE_SPEED = 10;

        Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= MOVE_SPEED;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += MOVE_SPEED;
            }
        }
    }

    private class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;
        private static final int MOVE_SPEED = 2;

        Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = MOVE_SPEED;
            this.velocityY = -MOVE_SPEED;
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
    }
}