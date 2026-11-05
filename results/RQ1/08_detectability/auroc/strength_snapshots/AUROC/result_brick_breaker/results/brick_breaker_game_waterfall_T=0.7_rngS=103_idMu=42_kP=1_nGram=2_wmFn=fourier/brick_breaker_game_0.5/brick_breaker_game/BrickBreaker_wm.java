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
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        // Initialize bricks
        int brickWidth = 75;
        int brickHeight = 20;
        int rows = 5;
        int columns = WIDTH / brickWidth;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                int x = col * brickWidth;
                int y = row * brickHeight + 50;
                bricks.add(new Brick(x, y, brickWidth, brickHeight));
            }
        }
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        ball.move();

        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            }
        }

        checkCollisions();
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g2d.setColor(Color.RED);
                g2d.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            }
        }

        // Draw paddle
        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.getPositionX(), paddle.getPositionY(), paddle.getWidth(), paddle.getHeight());

        // Draw ball
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(ball.getPositionX(), ball.getPositionY(), ball.getDiameter(), ball.getDiameter());

        // Draw score and lives
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 20, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    public void checkCollisions() {
        // Ball collision with walls
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - ball.getDiameter()) {
            ball.bounceHorizontal();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceVertical();
        }

        // Ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceVertical();
        }

        // Ball collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounceVertical();
                score += 10;
            }
        }

        // Check if all bricks are broken
        if (bricks.stream().allMatch(Brick::isBroken)) {
            restartGame();
        }
    }

    public void restartGame() {
        initializeGame();
    }

    public void runTests() {
        // Placeholder for running tests
        System.out.println("Running tests...");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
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
        private int width;
        private int height;
        private boolean isBroken;

        public Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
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
        private int width;
        private int height;
        private int speed;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.width = 100;
            this.height = 10;
            this.speed = 10;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public int getWidth() {
            return width;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= speed;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - width) {
                positionX += speed;
            }
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;
        private int diameter;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = 2;
            this.velocityY = -2;
            this.diameter = 20;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public int getDiameter() {
            return diameter;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceHorizontal() {
            velocityX = -velocityX;
        }

        public void bounceVertical() {
            velocityY = -velocityY;
        }

        public boolean intersects(Brick brick) {
            Rectangle ballRect = new Rectangle(positionX, positionY, diameter, diameter);
            Rectangle brickRect = new Rectangle(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            return ballRect.intersects(brickRect);
        }

        public boolean intersects(Paddle paddle) {
            Rectangle ballRect = new Rectangle(positionX, positionY, diameter, diameter);
            Rectangle paddleRect = new Rectangle(paddle.getPositionX(), paddle.getPositionY(), paddle.getWidth(), paddle.getHeight());
            return ballRect.intersects(paddleRect);
        }

        public void resetPosition(int x, int y) {
            positionX = x;
            positionY = y;
        }
    }
}