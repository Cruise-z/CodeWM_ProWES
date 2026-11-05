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
    private static final int DELAY = 10;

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
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 40);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        // Initialize bricks
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 10; col++) {
                bricks.add(new Brick(col * 75 + 20, row * 25 + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g2d.setColor(Color.RED);
                g2d.fillRect(brick.getX(), brick.getY(), Brick.WIDTH, Brick.HEIGHT);
            }
        }

        // Draw paddle
        g2d.setColor(Color.BLUE);
        g2d.fillRect(paddle.getX(), paddle.getY(), Paddle.WIDTH, Paddle.HEIGHT);

        // Draw ball
        g2d.setColor(Color.GREEN);
        g2d.fillOval(ball.getX(), ball.getY(), Ball.SIZE, Ball.SIZE);

        // Draw score and lives
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 20, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 120, 30);

        // Check for game over or win
        if (lives == 0) {
            g2d.drawString("Game Over", WIDTH / 2 - 60, HEIGHT / 2);
            timer.stop();
        } else if (bricks.stream().noneMatch(brick -> !brick.isBroken())) {
            g2d.drawString("You Win!", WIDTH / 2 - 60, HEIGHT / 2);
            timer.stop();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        ball.move();

        // Check for collisions with walls
        if (ball.getX() <= 0 || ball.getX() >= WIDTH - Ball.SIZE) {
            ball.bounceHorizontal();
        }
        if (ball.getY() <= 0) {
            ball.bounceVertical();
        } else if (ball.getY() >= HEIGHT - Ball.SIZE) {
            lives--;
            ball.resetPosition();
            paddle.resetPosition();
        }

        // Check for collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceVertical();
        }

        // Check for collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounceVertical();
            }
        }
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
            case KeyEvent.VK_R:
                restartGame();
                break;
            default:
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

    public void restartGame() {
        initializeGame();
        timer.start();
    }

    public void runTests() {
        // Placeholder for running tests
        System.out.println("Running tests...");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Run tests
        game.runTests();
    }

    class Brick {
        static final int WIDTH = 70;
        static final int HEIGHT = 20;
        private int x;
        private int y;
        private boolean isBroken;

        Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        int getX() {
            return x;
        }

        int getY() {
            return y;
        }

        boolean isBroken() {
            return isBroken;
        }

        void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        static final int WIDTH = 100;
        static final int HEIGHT = 20;
        private int x;
        private int y;

        Paddle(int x, int y) {
            this.x = x;
            this.y = y;
        }

        int getX() {
            return x;
        }

        int getY() {
            return y;
        }

        void moveLeft() {
            if (x > 0) {
                x -= 20;
            }
        }

        void moveRight() {
            if (x < WIDTH - WIDTH) {
                x += 20;
            }
        }

        void resetPosition() {
            x = WIDTH / 2;
            y = HEIGHT - 40;
        }
    }

    class Ball {
        static final int SIZE = 20;
        private int x;
        private int y;
        private int velocityX;
        private int velocityY;

        Ball(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocityX = 2;
            this.velocityY = 2;
        }

        int getX() {
            return x;
        }

        int getY() {
            return y;
        }

        void move() {
            x += velocityX;
            y += velocityY;
        }

        void bounceHorizontal() {
            velocityX = -velocityX;
        }

        void bounceVertical() {
            velocityY = -velocityY;
        }

        boolean intersects(Brick brick) {
            return new Rectangle(x, y, SIZE, SIZE).intersects(brick.getX(), brick.getY(), Brick.WIDTH, Brick.HEIGHT);
        }

        boolean intersects(Paddle paddle) {
            return new Rectangle(x, y, SIZE, SIZE).intersects(paddle.getX(), paddle.getY(), Paddle.WIDTH, Paddle.HEIGHT);
        }

        void resetPosition() {
            x = WIDTH / 2;
            y = HEIGHT / 2;
        }
    }
}