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
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 20) / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;
    private static final int DELAY = 10;

    private Timer timer;
    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        game.startGame();
    }

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        createBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        addKeyListener(this);
        setFocusable(true);
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = 10 + col * BRICK_WIDTH;
                int y = 50 + row * BRICK_HEIGHT;
                bricks.add(new Brick(x, y));
            }
        }
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, WIDTH, HEIGHT);

        g2d.setColor(Color.BLUE);
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g2d.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);

        g2d.setColor(Color.RED);
        g2d.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 20, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 100, 30);

        if (lives == 0) {
            g2d.setFont(new Font("Arial", Font.BOLD, 48));
            g2d.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        } else if (bricks.stream().allMatch(brick -> brick.isBroken)) {
            g2d.setFont(new Font("Arial", Font.BOLD, 48));
            g2d.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    public void checkCollisions() {
        // Check for collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_SIZE) {
            ball.velocityX = -ball.velocityX;
        }
        if (ball.positionY <= 0) {
            ball.velocityY = -ball.velocityY;
        }
        if (ball.positionY >= HEIGHT - BALL_SIZE) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
        }

        // Check for collision with paddle
        if (ball.positionY + BALL_SIZE >= paddle.positionY &&
            ball.positionY + BALL_SIZE <= paddle.positionY + PADDLE_HEIGHT &&
            ball.positionX + BALL_SIZE >= paddle.positionX &&
            ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounce();
        }

        // Check for collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionX + BALL_SIZE > brick.positionX &&
                ball.positionX < brick.positionX + BRICK_WIDTH &&
                ball.positionY + BALL_SIZE > brick.positionY &&
                ball.positionY < brick.positionY + BRICK_HEIGHT) {
                brick.isBroken = true;
                score += 10;
                ball.bounce();
            }
        }
    }

    public void restartGame() {
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        timer.start();
    }

    public void runTests() {
        // Placeholder for self-testing
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }
        if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    class Brick {
        int positionX;
        int positionY;
        boolean isBroken;

        Brick(int x, int y) {
            positionX = x;
            positionY = y;
            isBroken = false;
        }
    }

    class Paddle {
        int positionX;
        int positionY;

        Paddle(int x, int y) {
            positionX = x;
            positionY = y;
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
            positionX = x;
            positionY = y;
            velocityX = 2;
            velocityY = 2;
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