package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks = new ArrayList<>();
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int DELAY = 10;

    public BrickBreaker() {
        initializeGame();
    }

    private void initializeGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle(WIDTH / 2, HEIGHT - 40);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        createBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        int brickWidth = 75;
        int brickHeight = 20;
        int rows = 5;
        int cols = WIDTH / brickWidth;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                bricks.add(new Brick(col * brickWidth, row * brickHeight + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        drawScore(g);
        drawLives(g);
        drawPaddle(g);
        drawBall(g);
        drawBricks(g);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Serif", Font.BOLD, 24));
        g.drawString("Score: " + score, 20, 30);
    }

    private void drawLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Serif", Font.BOLD, 24));
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, getHeight() - paddle.height, paddle.width, paddle.height);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.positionX, ball.positionY, ball.size, ball.size);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.RED);
                g.fillRect(brick.positionX, brick.positionY, brick.width, brick.height);
            }
        }
    }

    public void startGame() {
        // Initialize game components and start the game loop
        initializeGame();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void checkCollisions() {
        checkPaddleCollision();
        checkBrickCollision();
        checkWallCollision();
    }

    private void checkPaddleCollision() {
        if (ball.positionY + ball.size >= getHeight() - paddle.height &&
            ball.positionX + ball.size >= paddle.positionX &&
            ball.positionX <= paddle.positionX + paddle.width) {
            ball.bounce(0, -1);
        }
    }

    private void checkBrickCollision() {
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounce(-1, 1);
                break;
            }
        }
    }

    private void checkWallCollision() {
        if (ball.positionX <= 0 || ball.positionX + ball.size >= getWidth()) {
            ball.bounce(-1, 0);
        }
        if (ball.positionY <= 0) {
            ball.bounce(0, 1);
        }
        if (ball.positionY + ball.size >= getHeight()) {
            lives--;
            if (lives > 0) {
                resetBall();
            } else {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                restartGame();
            }
        }
    }

    private void resetBall() {
        ball.positionX = getWidth() / 2;
        ball.positionY = getHeight() / 2;
        ball.velocityX = -1;
        ball.velocityY = -1;
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        createBricks();
        resetBall();
        timer.start();
    }

    public void runTests() {
        // Implement test cases here
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                paddle.moveLeft();
                break;
            case KeyEvent.VK_RIGHT:
                paddle.moveRight();
                break;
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
        int width = 75;
        int height = 20;
        boolean isBroken = false;

        Brick(int x, int y) {
            positionX = x;
            positionY = y;
        }

        void breakBrick() {
            isBroken = true;
        }

        boolean intersects(Ball ball) {
            return ball.positionX + ball.size > positionX &&
                   ball.positionX < positionX + width &&
                   ball.positionY + ball.size > positionY &&
                   ball.positionY < positionY + height;
        }
    }

    class Paddle {
        int positionX;
        int velocity = 20;
        int width = 100;
        int height = 10;

        Paddle(int x, int y) {
            positionX = x;
        }

        void moveLeft() {
            if (positionX - velocity > 0) {
                positionX -= velocity;
            }
        }

        void moveRight() {
            if (positionX + velocity < getWidth() - width) {
                positionX += velocity;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX = -1;
        int velocityY = -1;
        int size = 20;

        Ball(int x, int y) {
            positionX = x;
            positionY = y;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce(int xDirection, int yDirection) {
            velocityX *= xDirection;
            velocityY *= yDirection;
        }
    }
}