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
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 15;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = WIDTH / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;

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
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH, row * BRICK_HEIGHT));
            }
        }
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
    }

    public void startGame() {
        initializeGame();
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
                restartGame();
            } else {
                ball.resetPosition();
            }
        }
        if (bricks.isEmpty()) {
            timer.stop();
            restartGame();
        }
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Serif", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 10, 20);
        g2d.drawString("Lives: " + lives, WIDTH - 100, 20);

        for (Brick brick : bricks) {
            brick.draw(g2d);
        }
        paddle.draw(g2d);
        ball.draw(g2d);
    }

    public void checkCollisions() {
        if (ball.getPositionY() <= 0) {
            ball.bounceY();
        }
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - BALL_SIZE) {
            ball.bounceX();
        }
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }
        for (Brick brick : new ArrayList<>(bricks)) {
            if (ball.intersects(brick)) {
                ball.bounceY();
                brick.breakBrick();
                bricks.remove(brick);
                score += 10;
            }
        }
    }

    public void restartGame() {
        initializeGame();
        timer.start();
    }

    public void runTests() {
        // Placeholder for tests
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
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    class Brick {
        private int positionX;
        private int positionY;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.isBroken = false;
        }

        public void breakBrick() {
            this.isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public void draw(Graphics2D g2d) {
            if (!isBroken) {
                g2d.setColor(Color.BLUE);
                g2d.fillRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    class Paddle {
        private int positionX;
        private int positionY;

        public Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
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

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.GREEN);
            g2d.fillRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    class Ball {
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

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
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

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }

        public boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }

        public boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.getBounds());
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.RED);
            g2d.fillOval(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }
    }
}