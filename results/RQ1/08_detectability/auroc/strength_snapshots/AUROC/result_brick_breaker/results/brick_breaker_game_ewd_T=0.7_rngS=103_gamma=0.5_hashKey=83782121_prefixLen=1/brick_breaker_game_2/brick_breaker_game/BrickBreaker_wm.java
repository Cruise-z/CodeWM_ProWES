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
        bricks = createBricks();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
    }

    private ArrayList<Brick> createBricks() {
        ArrayList<Brick> bricks = new ArrayList<>();
        int rows = 5;
        int cols = 10;
        int brickWidth = 75;
        int brickHeight = 20;
        int padding = 5;
        int offsetX = (WIDTH - (cols * (brickWidth + padding))) / 2;
        int offsetY = 50;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x = offsetX + col * (brickWidth + padding);
                int y = offsetY + row * (brickHeight + padding);
                bricks.add(new Brick(x, y, brickWidth, brickHeight));
            }
        }
        return bricks;
    }

    public void startGame() {
        initializeGame();
        repaint();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.WHITE);
        g2d.drawString("Score: " + score, 10, 20);
        g2d.drawString("Lives: " + lives, WIDTH - 70, 20);

        paddle.draw(g2d);
        ball.draw(g2d);

        for (Brick brick : bricks) {
            brick.draw(g2d);
        }
    }

    public void checkCollisions() {
        if (ball.getPositionY() + ball.getRadius() >= HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                restartGame();
            } else {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            }
        }

        if (ball.getPositionY() - ball.getRadius() <= 0) {
            ball.bounceY();
        }

        if (ball.getPositionX() + ball.getRadius() >= WIDTH || ball.getPositionX() - ball.getRadius() <= 0) {
            ball.bounceX();
        }

        if (paddle.intersects(ball)) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken() && brick.intersects(ball)) {
                brick.breakBrick();
                ball.bounceY();
                score += 10;
            }
        }

        bricks.removeIf(Brick::isBroken);
    }

    public void restartGame() {
        startGame();
        timer.start();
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
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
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
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
        private final int x;
        private final int y;
        private final int width;
        private final int height;
        private boolean isBroken;

        public Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        public void draw(Graphics2D g2d) {
            if (!isBroken) {
                g2d.setColor(Color.BLUE);
                g2d.fillRect(x, y, width, height);
            }
        }

        public boolean intersects(Ball ball) {
            return !isBroken && ball.getPositionX() > x && ball.getPositionX() < x + width &&
                   ball.getPositionY() > y && ball.getPositionY() < y + height;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }
    }

    private class Paddle {
        private static final int WIDTH = 100;
        private static final int HEIGHT = 10;
        private static final int SPEED = 10;
        private int positionX;

        public Paddle(int x, int y) {
            this.positionX = x;
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.GREEN);
            g2d.fillRect(positionX, HEIGHT, WIDTH, HEIGHT);
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= SPEED;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - WIDTH) {
                positionX += SPEED;
            }
        }

        public boolean intersects(Ball ball) {
            return ball.getPositionX() > positionX && ball.getPositionX() < positionX + WIDTH &&
                   ball.getPositionY() + ball.getRadius() >= HEIGHT;
        }
    }

    private class Ball {
        private static final int RADIUS = 10;
        private static final int SPEED = 5;
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = SPEED;
            this.velocityY = -SPEED;
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.RED);
            g2d.fillOval(positionX - RADIUS, positionY - RADIUS, 2 * RADIUS, 2 * RADIUS);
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

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public int getRadius() {
            return RADIUS;
        }

        public void resetPosition(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = SPEED;
            velocityY = -SPEED;
        }
    }
}