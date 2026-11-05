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
    private static final int BALL_DIAMETER = 20;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;

    private Timer timer;
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);

        game.startGame();
    }

    public BrickBreaker() {
        setFocusable(true);
        addKeyListener(this);
        setLayout(null);
        initializeBricks();
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        timer = new Timer(10, this);
    }

    private void initializeBricks() {
        bricks = new ArrayList<>();
        for (int i = 0; i < BRICK_COLUMNS; i++) {
            for (int j = 0; j < BRICK_ROWS; j++) {
                bricks.add(new Brick(i * BRICK_WIDTH + 50, j * BRICK_HEIGHT + 50));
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

    public void drawGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g2d.setColor(Color.RED);
                g2d.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g2d.setColor(Color.BLUE);
        g2d.fillRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g2d.setColor(Color.GREEN);
        g2d.fillOval(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER);

        // Draw score
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 18));
        g2d.drawString("Score: " + score, 10, 20);

        // Draw lives
        g2d.drawString("Lives: " + lives, WIDTH - 90, 20);

        if (lives == 0) {
            timer.stop();
            g2d.setColor(Color.RED);
            g2d.setFont(new Font("Arial", Font.BOLD, 36));
            g2d.drawString("Game Over", WIDTH / 2 - 70, HEIGHT / 2);
        }

        if (bricks.stream().allMatch(brick -> brick.isBroken)) {
            timer.stop();
            g2d.setColor(Color.GREEN);
            g2d.setFont(new Font("Arial", Font.BOLD, 36));
            g2d.drawString("You Win!", WIDTH / 2 - 70, HEIGHT / 2);
        }
    }

    public void checkCollisions() {
        // Ball collision with top and side walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_DIAMETER) {
            ball.velocityX *= -1;
        }
        if (ball.positionY <= 0) {
            ball.velocityY *= -1;
        }

        // Ball collision with bottom wall
        if (ball.positionY >= HEIGHT - BALL_DIAMETER) {
            lives--;
            if (lives > 0) {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            } else {
                timer.stop();
            }
        }

        // Ball collision with paddle
        if (new Rectangle(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER)
                .intersects(new Rectangle(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT))) {
            ball.bounce();
        }

        // Ball collision with bricks
        bricks.removeIf(brick -> {
            if (new Rectangle(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER)
                    .intersects(new Rectangle(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT))) {
                ball.bounce();
                brick.breakBrick();
                score += 10;
                return true;
            }
            return false;
        });
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        initializeBricks();
        paddle.resetPosition((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball.resetPosition(WIDTH / 2, HEIGHT / 2);
        timer.start();
    }

    public void runTests() {
        // Self-testing logic can be added here
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        drawGame();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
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
    public void keyReleased(KeyEvent e) {
        // Not used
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
            isBroken = true;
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

        void resetPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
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
            this.velocityY = -2;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce() {
            velocityY *= -1;
        }

        void resetPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 2;
            this.velocityY = -2;
        }
    }
}