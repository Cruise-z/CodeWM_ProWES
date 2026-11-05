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

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private boolean isGameOver;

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
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 10, i * BRICK_HEIGHT + 50));
            }
        }
        isGameOver = false;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        if (!isGameOver) {
            ball.move();
            ball.bounce();
            checkCollisions();
        }
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g2d.setColor(Color.RED);
                g2d.fillRect(brick.x, brick.y, BRICK_WIDTH, BRICK_HEIGHT);
                g2d.setColor(Color.WHITE);
                g2d.drawRect(brick.x, brick.y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g2d.setColor(Color.BLUE);
        g2d.fillRect(paddle.positionX, HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

        // Draw score and lives
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.setColor(Color.WHITE);
        g2d.drawString("Score: " + score, 20, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 120, 30);

        // Game over message
        if (isGameOver) {
            g2d.setFont(new Font("Arial", Font.BOLD, 48));
            g2d.drawString("Game Over", WIDTH / 2 - 120, HEIGHT / 2);
        }
    }

    public void checkCollisions() {
        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX + BALL_SIZE >= WIDTH) {
            ball.velocityX *= -1;
        }
        if (ball.positionY <= 0) {
            ball.velocityY *= -1;
        }
        if (ball.positionY + BALL_SIZE >= HEIGHT) {
            lives--;
            if (lives == 0) {
                isGameOver = true;
                timer.stop();
            } else {
                resetBall();
            }
        }

        // Check collision with paddle
        if (ball.positionY + BALL_SIZE >= HEIGHT - 50 &&
            ball.positionX + BALL_SIZE >= paddle.positionX &&
            ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.velocityY *= -1;
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.isBroken = true;
                score += 10;
                ball.bounceOffBrick(brick);
                break;
            }
        }
    }

    public void restartGame() {
        initializeGame();
        repaint();
    }

    public void runTests() {
        // Placeholder for running tests
    }

    private void resetBall() {
        ball.positionX = WIDTH / 2;
        ball.positionY = HEIGHT / 2;
        ball.velocityX = 2;
        ball.velocityY = -2;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (key == KeyEvent.VK_RIGHT) {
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

    class Brick {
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
            return ball.positionX < x + BRICK_WIDTH &&
                   ball.positionX + BALL_SIZE > x &&
                   ball.positionY < y + BRICK_HEIGHT &&
                   ball.positionY + BALL_SIZE > y;
        }
    }

    class Paddle {
        int positionX;
        int velocity;

        Paddle(int positionX, int velocity) {
            this.positionX = positionX;
            this.velocity = 10;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= velocity;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += velocity;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = 2;
            this.velocityY = -2;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce() {
            if (positionX <= 0 || positionX + BALL_SIZE >= WIDTH) {
                velocityX *= -1;
            }
            if (positionY <= 0) {
                velocityY *= -1;
            }
        }

        void bounceOffBrick(Brick brick) {
            if (positionY + BALL_SIZE <= brick.y || positionY >= brick.y + BRICK_HEIGHT) {
                velocityY *= -1;
            } else {
                velocityX *= -1;
            }
        }
    }
}