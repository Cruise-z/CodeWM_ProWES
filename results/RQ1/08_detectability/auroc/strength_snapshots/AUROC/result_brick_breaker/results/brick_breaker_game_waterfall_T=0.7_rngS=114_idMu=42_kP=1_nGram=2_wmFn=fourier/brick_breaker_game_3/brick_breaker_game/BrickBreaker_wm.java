package com.example.games;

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
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker gamePanel = new BrickBreaker();
        frame.add(gamePanel);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public BrickBreaker() {
        initBricks();
        initPaddle();
        initBall();
        addKeyListener(this);
        setFocusable(true);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initBricks() {
        bricks = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j 5; j++) {
                bricks.add(new Brick(i * 75 + 20, j * 20 + 50));
            }
        }
    }

    private void initPaddle() {
        paddle = new Paddle(350, 550);
    }

    private void initBall() {
        ball = new Ball(400, 300);
    }

    public void startGame() {
        // Reset game state
        score = 0;
        lives = 3;
        initBricks();
        initPaddle();
        initBall();
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void drawGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }
        paddle.draw(g);
        ball.draw(g);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, 10, 40);
    }

    public void checkCollisions() {
        // Check ball collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounce();
                score += 10;
            }
        }

        // Check ball collision with walls
        if (ball.getX() <= 0 || ball.getX() >= getWidth() - Ball.WIDTH) {
            ball.reverseX();
        }
        if (ball.getY() <= 0) {
            ball.reverseY();
        }
        if (ball.getY() >= getHeight() - Ball.HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                initBall();
            }
        }

        // Check ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.reverseY();
        }
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Self-testing logic here
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        drawGame();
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

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    private class Brick {
        private int x;
        private int y;
        public boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, 70, 20);
        }

        public boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, 70, 20);
            g.setColor(Color.BLACK);
            g.drawRect(x, y, 70, 20);
        }
    }

    private class Paddle {
        private int positionX;
        private static final int WIDTH = 100;
        private static final int HEIGHT = 20;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        public void moveLeft() {
            positionX -= 20;
            if (positionX < 0) {
                positionX = 0;
            }
        }

        public void moveRight() {
            positionX += 20;
            if (positionX > getWidth() - WIDTH) {
                positionX = getWidth() - WIDTH;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, getHeight() - 20, WIDTH, HEIGHT);
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, getHeight() - 20, WIDTH, HEIGHT);
            g.setColor(Color.BLACK);
            g.drawRect(positionX, getHeight() - 20, WIDTH, HEIGHT);
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX = 2;
        private int velocityY = -2;
        public static final int WIDTH = 20;
        public static final int HEIGHT = 20;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce() {
            reverseX();
            reverseY();
        }

        public void reverseX() {
            velocityX = -velocityX;
        }

        public void reverseY() {
            velocityY = -velocityY;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, WIDTH, HEIGHT);
        }

        public boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.getBounds());
        }

        public boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, WIDTH, HEIGHT);
            g.setColor(Color.BLACK);
            g.drawOval(positionX, positionY, WIDTH, HEIGHT);
        }
    }
}