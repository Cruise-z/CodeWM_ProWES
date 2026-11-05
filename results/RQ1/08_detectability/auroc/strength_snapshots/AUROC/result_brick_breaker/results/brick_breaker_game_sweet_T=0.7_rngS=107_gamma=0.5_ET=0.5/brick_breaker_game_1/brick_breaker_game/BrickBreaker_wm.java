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
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_SIZE = 20;
    private static final int INITIAL_BALL_SPEED = 3;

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
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_SIZE / 2, HEIGHT / 2 - BALL_SIZE / 2, INITIAL_BALL_SPEED);

        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 10; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH, row * BRICK_HEIGHT));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }
        paddle.draw(g);
        ball.draw(g);
        g.setColor(Color.BLACK);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 60, 20);
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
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
                restartGame();
            } else {
                ball.resetPosition();
            }
        }

        // Check collision with paddle
        if (ball.positionY + BALL_SIZE >= paddle.positionY &&
            ball.positionX + BALL_SIZE >= paddle.positionX &&
            ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounceVertical();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionY + BALL_SIZE > brick.y &&
                ball.positionY < brick.y + BRICK_HEIGHT &&
                ball.positionX + BALL_SIZE > brick.x &&
                ball.positionX < brick.x + BRICK_WIDTH) {
                brick.breakBrick();
                score += 10;
                ball.bounceVertical();
                break;
            }
        }
    }

    private void restartGame() {
        initializeGame();
        repaint();
    }

    public void runTests() {
        // Placeholder for unit tests
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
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

        void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    class Paddle {
        int positionX;
        int speed;

        Paddle(int positionX, int speed) {
            this.positionX = positionX;
            this.speed = 10;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= speed;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += speed;
            }
        }

        void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int positionX, int positionY, int initialSpeed) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = initialSpeed;
            this.velocityY = -initialSpeed;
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
            positionX = WIDTH / 2 - BALL_SIZE / 2;
            positionY = HEIGHT / 2 - BALL_SIZE / 2;
        }

        void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillOval(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }
    }
}