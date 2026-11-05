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

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        addKeyListener(this);
        setFocusable(true);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);

        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        createBricks();
        timer = new Timer(DELAY, this);
        timer.start();
        inGame = true;
    }

    private void createBricks() {
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = col * (BRICK_WIDTH + 5) + 30;
                int y = row * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(x, y));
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
            g.setColor(Color.BLUE);
            g.fillRect(paddle.positionX, getHeight() - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);

            g.setColor(Color.RED);
            g.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

            for (Brick brick : bricks) {
                if (!brick.isBroken) {
                    g.setColor(Color.GREEN);
                    g.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
                }
            }

            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, 30, 30);
            g.drawString("Lives: " + lives, WIDTH - 100, 30);
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over. Your Score: " + score;
        Font smallFont = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(smallFont);

        g.setColor(Color.WHITE);
        g.setFont(smallFont);
        g.drawString(msg, (WIDTH - metr.stringWidth(msg)) / 2, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        if (lives <= 0 || bricks.isEmpty()) {
            inGame = false;
            timer.stop();
            return;
        }

        ball.move();
        paddle.move();
    }

    private void checkCollisions() {
        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX >= getWidth() - BALL_SIZE) {
            ball.bounceHorizontal();
        }
        if (ball.positionY <= 0) {
            ball.bounceVertical();
        }
        if (ball.positionY >= getHeight() - BALL_SIZE) {
            lives--;
            ball.resetPosition();
            paddle.resetPosition();
        }

        // Check collision with paddle
        if (ball.positionY >= getHeight() - PADDLE_HEIGHT - BALL_SIZE &&
            ball.positionX + BALL_SIZE > paddle.positionX &&
            ball.positionX < paddle.positionX + PADDLE_WIDTH) {
            ball.bounceVertical();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionY < brick.positionY + BRICK_HEIGHT &&
                ball.positionY + BALL_SIZE > brick.positionY &&
                ball.positionX + BALL_SIZE > brick.positionX &&
                ball.positionX < brick.positionX + BRICK_WIDTH) {
                brick.breakBrick();
                score += 10;
                ball.bounceVertical();
            }
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            paddle.setMoveLeft(true);
        } else if (key == KeyEvent.VK_RIGHT) {
            paddle.setMoveRight(true);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            paddle.setMoveLeft(false);
        } else if (key == KeyEvent.VK_RIGHT) {
            paddle.setMoveRight(false);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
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

    class Brick {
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

    class Paddle {
        int positionX;
        private boolean moveLeft;
        private boolean moveRight;

        Paddle(int x, int y) {
            positionX = x;
            moveLeft = false;
            moveRight = false;
        }

        void move() {
            if (moveLeft && positionX > 0) {
                positionX -= 5;
            }
            if (moveRight && positionX < getWidth() - PADDLE_WIDTH) {
                positionX += 5;
            }
        }

        void resetPosition() {
            positionX = WIDTH / 2 - PADDLE_WIDTH / 2;
        }

        void setMoveLeft(boolean moveLeft) {
            this.moveLeft = moveLeft;
        }

        void setMoveRight(boolean moveRight) {
            this.moveRight = moveRight;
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

        void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = -2;
        }
    }
}