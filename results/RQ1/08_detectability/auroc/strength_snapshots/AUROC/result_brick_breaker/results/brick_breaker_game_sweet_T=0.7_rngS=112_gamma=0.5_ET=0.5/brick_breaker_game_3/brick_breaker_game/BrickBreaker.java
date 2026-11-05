package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener {

    private static final int WIDTH = 300;
    private static final int HEIGHT = 400;
    private static final int DELAY = 15;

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
        addKeyListener(new TAdapter());
        setFocusable(true);
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));

        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle();
        ball = new Ball();

        initBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initBricks() {
        int rows = 5;
        int cols = 6;
        int brickWidth = 40;
        int brickHeight = 15;
        int padding = 5;
        int startX = (WIDTH - (cols * brickWidth + (cols - 1) * padding)) / 2;
        int startY = 50;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x = startX + col * (brickWidth + padding);
                int y = startY + row * (brickHeight + padding);
                bricks.add(new Brick(x, y, brickWidth, brickHeight));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (lives > 0) {
            drawScore(g);
            drawLives(g);
            drawPaddle(g);
            drawBall(g);
            drawBricks(g);
        } else {
            gameOver(g);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Score: " + score, 30, 20);
    }

    private void drawLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Lives: " + lives, WIDTH - 100, 20);
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, getHeight() - 30, paddle.width, paddle.height);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.positionX, ball.positionY, ball.size, ball.size);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.RED);
                g.fillRect(brick.x, brick.y, brick.width, brick.height);
            }
        }
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 24));
        g.drawString("Game Over", WIDTH / 2 - 50, HEIGHT / 2);
    }

    private void startGame() {
        lives = 3;
        score = 0;
        bricks.clear();
        initBricks();
        paddle.resetPosition();
        ball.resetPosition();
        timer.start();
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX >= getWidth() - ball.size) {
            ball.bounceHorizontal();
        }
        if (ball.positionY <= 0) {
            ball.bounceVertical();
        }

        // Check collision with paddle
        if (ball.positionY >= getHeight() - 30 - ball.size &&
            ball.positionX >= paddle.positionX &&
            ball.positionX <= paddle.positionX + paddle.width) {
            ball.bounceVertical();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.isBroken = true;
                score += 10;
                ball.bounceVertical();
            }
        }

        // Check if ball falls below the paddle
        if (ball.positionY > getHeight()) {
            lives--;
            if (lives == 0) {
                timer.stop();
            } else {
                ball.resetPosition();
            }
        }
    }

    private void restartGame() {
        startGame();
    }

    private void runTests() {
        // Placeholder for tests
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private class Paddle {
        private static final int WIDTH = 60;
        private static final int HEIGHT = 10;
        private int positionX;

        Paddle() {
            resetPosition();
        }

        void resetPosition() {
            positionX = (getWidth() - WIDTH) / 2;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        void moveRight() {
            if (positionX < getWidth() - WIDTH) {
                positionX += 10;
            }
        }
    }

    private class Ball {
        private static final int SIZE = 10;
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;
        private int size;

        Ball() {
            resetPosition();
            size = SIZE;
            velocityX = 1;
            velocityY = -1;
        }

        void resetPosition() {
            positionX = (getWidth() - SIZE) / 2;
            positionY = getHeight() - 50;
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

        boolean intersects(Brick brick) {
            return positionX < brick.x + brick.width &&
                   positionX + size > brick.x &&
                   positionY < brick.y + brick.height &&
                   positionY + size > brick.y;
        }
    }

    private class Brick {
        int x;
        int y;
        int width;
        int height;
        boolean isBroken;

        Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if (key == KeyEvent.VK_LEFT) {
                paddle.moveLeft();
            }

            if (key == KeyEvent.VK_RIGHT) {
                paddle.moveRight();
            }

            if (key == KeyEvent.VK_SPACE && !timer.isRunning()) {
                startGame();
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}