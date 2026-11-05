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
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = WIDTH / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;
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

        bricks = new ArrayList<>();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH, row * BRICK_HEIGHT));
            }
        }

        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_SIZE / 2, HEIGHT / 2 - BALL_SIZE / 2);

        score = 0;
        lives = 3;

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g2d.setColor(Color.RED);
                g2d.fillRect(brick.x, brick.y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g2d.setColor(Color.BLUE);
        g2d.fillRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g2d.setColor(Color.WHITE);
        g2d.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

        // Draw score and lives
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 20, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 100, 30);

        // Game over or victory message
        if (lives == 0) {
            g2d.setFont(new Font("Arial", Font.BOLD, 40));
            g2d.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        } else if (bricks.stream().noneMatch(brick -> !brick.isBroken)) {
            g2d.setFont(new Font("Arial", Font.BOLD, 40));
            g2d.drawString("Victory!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();

        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_SIZE) {
            ball.bounce('x');
        }
        if (ball.positionY <= 0) {
            ball.bounce('y');
        }
        if (ball.positionY >= HEIGHT - BALL_SIZE) {
            lives--;
            restartGame();
        }

        checkCollisions();
    }

    private void checkCollisions() {
        // Check collision with paddle
        if (ball.positionY + BALL_SIZE >= paddle.positionY &&
            ball.positionX + BALL_SIZE > paddle.positionX &&
            ball.positionX < paddle.positionX + PADDLE_WIDTH) {
            ball.bounce('y');
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionX + BALL_SIZE > brick.x &&
                ball.positionX < brick.x + BRICK_WIDTH &&
                ball.positionY + BALL_SIZE > brick.y &&
                ball.positionY < brick.y + BRICK_HEIGHT) {
                brick.breakBrick();
                score += 10;
                ball.bounce('y');
                break;
            }
        }
    }

    private void restartGame() {
        ball.positionX = WIDTH / 2 - BALL_SIZE / 2;
        ball.positionY = HEIGHT / 2 - BALL_SIZE / 2;
        ball.velocityX = 1;
        ball.velocityY = -1;
    }

    private void runTests() {
        // Placeholder for any self-tests
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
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
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    class Brick {
        int x, y;
        boolean isBroken;

        Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        int positionX, positionY;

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
        int positionX, positionY;
        int velocityX, velocityY;

        Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 1;
            this.velocityY = -1;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce(char axis) {
            if (axis == 'x') {
                velocityX *= -1;
            } else if (axis == 'y') {
                velocityY *= -1;
            }
        }
    }
}