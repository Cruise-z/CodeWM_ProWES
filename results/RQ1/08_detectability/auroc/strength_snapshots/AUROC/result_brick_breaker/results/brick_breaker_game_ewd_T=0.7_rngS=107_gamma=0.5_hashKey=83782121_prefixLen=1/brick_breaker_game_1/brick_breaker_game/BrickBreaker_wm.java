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
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_SIZE = 15;
    private static final int DELAY = 10;

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker gamePanel = new BrickBreaker();
        frame.add(gamePanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setResizable(false);

        gamePanel.startGame();
    }

    public BrickBreaker() {
        setFocusable(true);
        addKeyListener(this);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);

        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2 - BALL_SIZE / 2);

        initializeBricks();
        timer = new Timer(DELAY, this);
    }

    private void initializeBricks() {
        bricks.clear();
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 10; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH + 50, row * BRICK_HEIGHT + 50));
            }
        }
    }

    public void startGame() {
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        drawGame();
    }

    private void updateGame() {
        ball.move();
        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                restartGame();
            } else {
                ball.setPosition(WIDTH / 2, HEIGHT / 2 - BALL_SIZE / 2);
            }
        }
    }

    private void checkCollisions() {
        // Check collision with walls
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - BALL_SIZE) {
            ball.bounceX();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceY();
        }

        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        // Check collision with bricks
        for (Brick brick : new ArrayList<>(bricks)) {
            if (ball.intersects(brick)) {
                ball.bounceY();
                brick.breakBrick();
                bricks.remove(brick);
                score += 10;
            }
        }

        // Win condition
        if (bricks.isEmpty()) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "Congratulations! You won! Your score: " + score, "Victory", JOptionPane.YES_NO_OPTION);
            restartGame();
        }
    }

    private void drawGame() {
        repaint();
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
        g.setColor(Color.RED);
        for (Brick brick : bricks) {
            g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getX(), paddle.getY(), PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.getX(), ball.getY(), BALL_SIZE, BALL_SIZE);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 50, 30);
        g.drawString("Lives: " + lives, WIDTH - 150, 30);
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        initializeBricks();
        paddle.setPosition(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball.setPosition(WIDTH / 2, HEIGHT / 2 - BALL_SIZE / 2);
        timer.start();
    }

    public void runTests() {
        // Placeholder for tests
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    class Brick {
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

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
        }
    }

    class Paddle {
        private int x;
        private int y;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void moveLeft() {
            if (x > 0) {
                x -= 10;
            }
        }

        public void moveRight() {
            if (x < WIDTH - PADDLE_WIDTH) {
                x += 10;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    class Ball {
        private int x;
        private int y;
        private int velocityX = 2;
        private int velocityY = -2;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounceX() {
            velocityX = -velocityX;
        }

        public void bounceY() {
            velocityY = -velocityY;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BALL_SIZE, BALL_SIZE);
        }

        public boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}