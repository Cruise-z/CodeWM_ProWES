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

        int brickXOffset = (WIDTH - BRICK_COLUMNS * BRICK_WIDTH) / 2;
        int brickYOffset = 50;
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                bricks.add(new Brick(brickXOffset + col * BRICK_WIDTH, brickYOffset + row * BRICK_HEIGHT));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);

        g.setColor(Color.RED);
        g.fillOval(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER);

        g.setColor(Color.GREEN);
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        g.setColor(Color.BLACK);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 60, 20);

        if (lives == 0) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        } else if (bricks.stream().allMatch(brick -> brick.isBroken)) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();
        ball.bounce();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.positionY + BALL_DIAMETER >= HEIGHT) {
            lives--;
            restartGame();
        }

        if (ball.positionY <= 0) {
            ball.velocityY = -ball.velocityY;
        }

        if (ball.positionX <= 0 || ball.positionX + BALL_DIAMETER >= WIDTH) {
            ball.velocityX = -ball.velocityX;
        }

        if (ball.positionY + BALL_DIAMETER >= paddle.positionY &&
            ball.positionX + BALL_DIAMETER >= paddle.positionX &&
            ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.velocityY = -ball.velocityY;
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionX + BALL_DIAMETER > brick.positionX &&
                ball.positionX < brick.positionX + BRICK_WIDTH &&
                ball.positionY + BALL_DIAMETER > brick.positionY &&
                ball.positionY < brick.positionY + BRICK_HEIGHT) {
                brick.breakBrick();
                score += 10;
                ball.bounce();
            }
        }
    }

    private void restartGame() {
        ball.positionX = WIDTH / 2 - BALL_DIAMETER / 2;
        ball.positionY = HEIGHT / 2;
        ball.velocityX = 2;
        ball.velocityY = 2;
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
            if (positionY <= 0 || positionY + BALL_DIAMETER >= HEIGHT) {
                velocityY = -velocityY;
            }
            if (positionX <= 0 || positionX + BALL_DIAMETER >= WIDTH) {
                velocityX = -velocityX;
            }
        }
    }
}