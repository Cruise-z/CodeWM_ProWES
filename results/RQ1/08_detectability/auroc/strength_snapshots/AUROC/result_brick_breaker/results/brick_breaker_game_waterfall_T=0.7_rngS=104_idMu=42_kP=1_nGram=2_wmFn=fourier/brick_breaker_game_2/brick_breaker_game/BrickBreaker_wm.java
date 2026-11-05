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
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROW_COUNT = 5;
    private static final int COLUMN_COUNT = 10;
    private static final int DELAY = 10;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int row = 0; row < ROW_COUNT; row++) {
            for (int col = 0; col < COLUMN_COUNT; col++) {
                bricks.add(new Brick(col * (BRICK_WIDTH + 5), row * (BRICK_HEIGHT + 5)));
            }
        }

        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void startGame() {
        // Reset game state and start the timer
        score = 0;
        lives = 3;
        bricks.clear();
        initGame();
        timer.start();
    }

    public void updateGame() {
        // Update ball position
        ball.move();

        // Check for collisions
        checkCollisions();

        // Repaint the game panel
        repaint();
    }

    public void drawGame(Graphics g) {
        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g.setColor(Color.RED);
        g.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

        // Draw score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);

        // Draw lives
        g.drawString("Lives: " + lives, WIDTH - 100, 30);

        // Game over condition
        if (lives == 0) {
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }

        // Win condition
        if (bricks.isEmpty()) {
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    public void checkCollisions() {
        // Ball collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_SIZE) {
            ball.bounce(true, false);
        }
        if (ball.positionY <= 0) {
            ball.bounce(false, true);
        }
        if (ball.positionY >= HEIGHT - BALL_SIZE) {
            lives--;
            ball.resetPosition();
        }

        // Ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounce(false, true);
        }

        // Ball collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                bricks.remove(brick);
                score += 10;
                ball.bounce(false, true);
                break;
            }
        }
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Self-test logic can be added here
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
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
        // Not used in this game
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used in this game
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker gamePanel = new BrickBreaker();
        frame.add(gamePanel);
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

        public void breakBrick() {
            isBroken = true;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    private class Paddle {
        private int positionX;
        private int velocityX = 10;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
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
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX = 2;
        private int velocityY = 2;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce(boolean horizontal, boolean vertical) {
            if (horizontal) {
                velocityX = -velocityX;
            }
            if (vertical) {
                velocityY = -velocityY;
            }
        }

        public boolean intersects(Paddle paddle) {
            return positionX + BALL_SIZE > paddle.positionX &&
                   positionX < paddle.positionX + PADDLE_WIDTH &&
                   positionY + BALL_SIZE > HEIGHT - PADDLE_HEIGHT - 10;
        }

        public boolean intersects(Brick brick) {
            return positionX + BALL_SIZE > brick.getX() &&
                   positionX < brick.getX() + BRICK_WIDTH &&
                   positionY + BALL_SIZE > brick.getY() &&
                   positionY < brick.getY() + BRICK_HEIGHT;
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
        }
    }
}