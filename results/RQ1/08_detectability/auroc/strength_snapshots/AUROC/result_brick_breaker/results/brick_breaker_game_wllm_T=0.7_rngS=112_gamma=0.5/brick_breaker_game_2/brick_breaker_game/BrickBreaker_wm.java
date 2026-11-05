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
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int DELAY = 10;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private boolean inGame;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setResizable(false);
    }

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        setBackground(Color.BLACK);

        createBricks();

        timer = new Timer(DELAY, this);
        timer.start();

        inGame = true;
    }

    private void createBricks() {
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH, i * BRICK_HEIGHT));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (inGame) {
            g.setColor(Color.GRAY);
            g.fillRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);

            g.setColor(Color.YELLOW);
            g.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

            for (Brick brick : bricks) {
                if (!brick.isBroken) {
                    g.setColor(Color.BLUE);
                    g.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
                }
            }

            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, 20, 20);
            g.drawString("Lives: " + lives, WIDTH - 100, 20);
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font smallFont = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = this.getFontMetrics(smallFont);

        g.setColor(Color.WHITE);
        g.setFont(smallFont);
        g.drawString(msg, (WIDTH - metr.stringWidth(msg)) / 2, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            updateGame();
            checkCollisions();
        }
        repaint();
    }

    private void updateGame() {
        paddle.move();
        ball.move();
    }

    private void checkCollisions() {
        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_SIZE) {
            ball.bounceHorizontal();
        }
        if (ball.positionY <= 0) {
            ball.bounceVertical();
        }
        if (ball.positionY >= HEIGHT - BALL_SIZE) {
            lives--;
            if (lives == 0) {
                inGame = false;
            }
            ball.resetPosition(WIDTH / 2, HEIGHT / 2);
        }

        // Check collision with paddle
        if (ball.positionY + BALL_SIZE >= paddle.positionY && ball.positionY + BALL_SIZE <= paddle.positionY + PADDLE_HEIGHT &&
            ball.positionX + BALL_SIZE >= paddle.positionX && ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounceVertical();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionX + BALL_SIZE > brick.positionX && ball.positionX < brick.positionX + BRICK_WIDTH &&
                ball.positionY + BALL_SIZE > brick.positionY && ball.positionY < brick.positionY + BRICK_HEIGHT) {
                brick.breakBrick();
                score += 10;
                ball.bounceVertical();
            }
        }

        // Check if all bricks are broken
        if (bricks.stream().allMatch(brick -> brick.isBroken)) {
            inGame = false;
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        paddle.keyPressed(e);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        paddle.keyReleased(e);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    private class Brick {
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
    }

    private class Paddle {
        int positionX;
        int positionY;
        int velocity;

        Paddle(int x, int y) {
            positionX = x;
            positionY = y;
            velocity = 0;
        }

        void move() {
            positionX += velocity;

            if (positionX <= 0) {
                positionX = 0;
            }
            if (positionX >= WIDTH - PADDLE_WIDTH) {
                positionX = WIDTH - PADDLE_WIDTH;
            }
        }

        void moveLeft() {
            velocity = -5;
        }

        void moveRight() {
            velocity = 5;
        }

        void stop() {
            velocity = 0;
        }

        void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                moveLeft();
            }
            if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                moveRight();
            }
        }

        void keyReleased(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_RIGHT) {
                stop();
            }
        }
    }

    private class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = 2;
            velocityY = -2;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounceHorizontal() {
            velocityX = -velocityX;
        }

        void bounceVertical() {
            velocityY = -velocityY;
        }

        void resetPosition(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = 2;
            velocityY = -2;
        }
    }
}