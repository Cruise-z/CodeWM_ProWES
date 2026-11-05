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
        int cols = WIDTH / brickWidth;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                bricks.add(new Brick(col * brickWidth, row * brickHeight + 50, brickWidth, brickHeight));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        paddle.draw(g);
        ball.draw(g);
        for (Brick brick : bricks) {
            brick.draw(g);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);

        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.getPositionY() >= HEIGHT) {
            lives--;
            ball.restart();
        }

        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH) {
            ball.bounceX();
        }

        if (ball.getPositionY() <= 0) {
            ball.bounceY();
        }

        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (brick.isBroken()) continue;
            if (ball.intersects(brick)) {
                ball.bounceY();
                brick.breakBrick();
                score += 10;
            }
        }

        bricks.removeIf(Brick::isBroken);
    }

    public void restartGame() {
        initializeGame();
        timer.start();
    }

    public void runTests() {
        // Placeholder for running tests
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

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

        public void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(x, y, width, height);
            }
        }

        public boolean intersects(Ball ball) {
            return !isBroken && getBounds().intersects(ball.getBounds());
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }
    }

    private class Paddle {
        private int positionX;
        private int width;
        private int height;
        private int speed;

        public Paddle(int x, int y) {
            this.positionX = x;
            this.width = 100;
            this.height = 10;
            this.speed = 10;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, HEIGHT - height, width, height);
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
        private int radius;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.radius = 10;
            this.velocityX = 2;
            this.velocityY = 2;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(positionX, positionY, radius * 2, radius * 2);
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

        public void restart() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = 2;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, radius * 2, radius * 2);
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.getBounds());
        }

        public boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }
    }
}