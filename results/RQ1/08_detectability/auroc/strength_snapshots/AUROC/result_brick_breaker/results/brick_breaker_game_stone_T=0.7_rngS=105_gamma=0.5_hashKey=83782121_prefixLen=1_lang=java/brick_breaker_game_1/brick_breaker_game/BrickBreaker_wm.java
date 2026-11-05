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
    private static final int BRICK_WIDTH = 50;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        createBricks();
    }

    private void createBricks() {
        bricks.clear();
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 50, i * BRICK_HEIGHT + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        drawBricks(g);
        drawPaddle(g);
        drawBall(g);
        drawScoreAndLives(g);
    }

    private void drawBricks(Graphics g) {
        g.setColor(Color.RED);
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_DIAMETER, BALL_DIAMETER);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        paddle.update();
        ball.move();
    }

    private void checkCollisions() {
        checkBallCollisionWithPaddle();
        checkBallCollisionWithBricks();
        checkBallCollisionWithWalls();
    }

    private void checkBallCollisionWithPaddle() {
        if (ball.getBounds().intersects(paddle.getBounds())) {
            ball.bounceY();
        }
    }

    private void checkBallCollisionWithBricks() {
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.getBounds().intersects(brick.getBounds())) {
                brick.breakBrick();
                score += 10;
                ball.bounce();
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
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition();
            }
        }
    }

    private void restartGame() {
        initializeGame();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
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
        private int velocityX;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = 10;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= velocityX;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += velocityX;
            }
        }

        public void update() {
            // Additional logic can be added here if needed
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = 2;
            this.velocityY = 2;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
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

        public void bounce() {
            bounceX();
            bounceY();
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
        }
    }
}