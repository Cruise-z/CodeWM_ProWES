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
    private static final int TIMER_DELAY = 10;

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks = new ArrayList<>();
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(TIMER_DELAY, this);
        timer.start();
    }

    private void initializeBricks() {
        bricks.clear();
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLUMNS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 50, i * BRICK_HEIGHT + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBricks(g);
        drawPaddle(g);
        drawBall(g);
        drawScoreAndLives(g);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.BLUE);
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_DIAMETER, BALL_DIAMETER);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 100, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
        if (lives == 0) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
            restartGame();
        }
    }

    private void checkCollisions() {
        checkBallCollisionWithPaddle();
        checkBallCollisionWithBricks();
        checkBallCollisionWithWalls();
    }

    private void checkBallCollisionWithPaddle() {
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
    }

    private void checkBallCollisionWithBricks() {
        for (Brick brick : bricks) {
            if (brick.isBroken()) {
                continue;
            }
            if (ball.intersects(brick)) {
                ball.bounceY();
                brick.breakBrick();
                score += 10;
            }
        }
    }

    private void checkBallCollisionWithWalls() {
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - BALL_DIAMETER) {
            ball.bounceX();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceY();
        }
        if (ball.getPositionY() >= HEIGHT - BALL_DIAMETER) {
            lives--;
            ball.resetPosition(WIDTH / 2, HEIGHT / 2);
        }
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

    public void startGame() {
        initializeBricks();
        paddle.resetPosition(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball.resetPosition(WIDTH / 2, HEIGHT / 2);
        score = 0;
        lives = 3;
        timer.start();
    }

    public void restartGame() {
        int option = JOptionPane.showConfirmDialog(this, "Restart Game?", "Restart", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            startGame();
        } else {
            System.exit(0);
        }
    }

    public void runTests() {
        // Placeholder for tests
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

    private class Brick {
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    private class Paddle {
        private int positionX;
        private int positionY;

        public Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 10;
            }
        }

        public void resetPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 2;
            this.velocityY = -2;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceX() {
            velocityX = -velocityX;
        }

        public void bounceY() {
            velocityY = -velocityY;
        }

        public void resetPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 2;
            this.velocityY = -2;
        }

        public boolean intersects(Brick brick) {
            return new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER)
                    .intersects(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
        }

        public boolean intersects(Paddle paddle) {
            return new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER)
                    .intersects(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }
}