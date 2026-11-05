package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {
    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int DELAY = 10;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle();
        ball = new Ball();

        createBricks();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = col * (BRICK_WIDTH + 5) + 30;
                int y = row * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        drawPaddle(g);
        drawBall(g);
        drawBricks(g);
        drawScoreAndLives(g);

        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Serif", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        } else if (bricks.isEmpty()) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Serif", Font.BOLD, 48));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(paddle.positionX, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.RED);
                g.fillRect(brick.x, brick.y, brick.width, brick.height);
            }
        }
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Serif", Font.BOLD, 24));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);
    }

    private void updateGame() {
        ball.move();

        if (ball.positionY >= HEIGHT - BALL_SIZE) {
            lives--;
            if (lives > 0) {
                restartGame();
            } else {
                timer.stop();
            }
        }

        if (ball.positionY <= 0 || ball.bounceOffWall()) {
            ball.velocityY = -ball.velocityY;
        }

        if (ball.bounceOffPaddle(paddle)) {
            ball.velocityY = -ball.velocityY;
        }

        checkCollisions();
    }

    private void checkCollisions() {
        for (Brick brick : bricks) {
            if (!brick.isBroken && brick.intersects(ball)) {
                brick.isBroken = true;
                ball.velocityY = -ball.velocityY;
                score += 10;
                if (bricks.stream().noneMatch(b -> !b.isBroken)) {
                    timer.stop();
                }
                break;
            }
        }
    }

    private void restartGame() {
        ball = new Ball();
        paddle = new Paddle();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (lives > 0 && !bricks.isEmpty()) {
            updateGame();
            repaint();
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
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
        int x, y, width, height;
        boolean isBroken;

        Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        boolean intersects(Ball ball) {
            return ball.positionX + ball.velocityX >= x &&
                   ball.positionX + ball.velocityX <= x + width &&
                   ball.positionY + ball.velocityY >= y &&
                   ball.positionY + ball.velocityY <= y + height;
        }
    }

    private class Paddle {
        int positionX;

        Paddle() {
            positionX = WIDTH / 2 - PADDLE_WIDTH / 2;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= 15;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 15;
            }
        }
    }

    private class Ball {
        int positionX, positionY;
        int velocityX, velocityY;

        Ball() {
            positionX = WIDTH / 2 - BALL_SIZE / 2;
            positionY = HEIGHT / 2 - BALL_SIZE / 2;
            velocityX = 2;
            velocityY = -2;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        boolean bounceOffWall() {
            return positionX <= 0 || positionX >= WIDTH - BALL_SIZE;
        }

        boolean bounceOffPaddle(Paddle paddle) {
            return positionY >= HEIGHT - PADDLE_HEIGHT - BALL_SIZE &&
                   positionX >= paddle.positionX &&
                   positionX <= paddle.positionX + PADDLE_WIDTH;
        }
    }
}