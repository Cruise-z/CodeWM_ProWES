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
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(400, 600));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        createBricks();
        paddle = new Paddle();
        ball = new Ball();

        timer = new Timer(10, this);
        timer.start();
    }

    private void createBricks() {
        final int brickWidth = 50;
        final int brickHeight = 20;
        final int cols = 7;
        final int rows = 5;
        final int padding = 5;
        final int startX = (getWidth() - (cols * (brickWidth + padding))) / 2;
        final int startY = 50;

        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                bricks.add(new Brick(startX + i * (brickWidth + padding), startY + j * (brickHeight + padding), brickWidth, brickHeight));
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
                g.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
                g.setColor(Color.WHITE);
                g.drawRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getX(), getHeight() - 50, paddle.getWidth(), paddle.getHeight());
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(ball.getX(), ball.getY(), ball.getDiameter(), ball.getDiameter());
    }

    private void drawScoreAndLives(Graphics g) {
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, getWidth() - 100, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
    }

    private void checkCollisions() {
        if (ball.getY() + ball.getDiameter() >= getHeight() - 50 && ball.getX() + ball.getDiameter() >= paddle.getX() && ball.getX() <= paddle.getX() + paddle.getWidth()) {
            ball.bounce('Y');
        } else if (ball.getY() + ball.getDiameter() > getHeight()) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.reset();
            }
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                if (ball.intersects(brick)) {
                    brick.breakBrick();
                    score += 10;
                    ball.bounce('Y');
                }
            }
        }
    }

    private void restartGame() {
        score = 0;
        lives = 3;
        bricks.clear();
        createBricks();
        paddle.reset();
        ball.reset();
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
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker gamePanel = new BrickBreaker();
        frame.add(gamePanel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    static class Brick {
        private int x, y, width, height;
        private boolean isBroken;

        public Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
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
    }

    static class Paddle {
        private int x, y, width, height;
        private int speed;

        public Paddle() {
            this.x = 175;
            this.y = 550;
            this.width = 150;
            this.height = 10;
            this.speed = 15;
        }

        public void moveLeft() {
            if (x > 0) {
                x -= speed;
            }
        }

        public void moveRight() {
            if (x < 250) { // Adjusted to fit within the window width
                x += speed;
            }
        }

        public void reset() {
            x = 175;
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
    }

    static class Ball {
        private int x, y, diameter;
        private int velocityX, velocityY;

        public Ball() {
            this.x = 200;
            this.y = 300;
            this.diameter = 20;
            this.velocityX = 2;
            this.velocityY = -2;
        }

        public void move() {
            x += velocityX;
            y += velocityY;

            if (x <= 0 || x >= 380) { // Adjusted to fit within the window width
                velocityX = -velocityX;
            }
            if (y <= 0) {
                velocityY = -velocityY;
            }
        }

        public void bounce(char axis) {
            if (axis == 'X') {
                velocityX = -velocityX;
            } else if (axis == 'Y') {
                velocityY = -velocityY;
            }
        }

        public boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, diameter, diameter);
        }

        public void reset() {
            x = 200;
            y = 300;
            velocityX = 2;
            velocityY = -2;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getDiameter() {
            return diameter;
        }
    }
}