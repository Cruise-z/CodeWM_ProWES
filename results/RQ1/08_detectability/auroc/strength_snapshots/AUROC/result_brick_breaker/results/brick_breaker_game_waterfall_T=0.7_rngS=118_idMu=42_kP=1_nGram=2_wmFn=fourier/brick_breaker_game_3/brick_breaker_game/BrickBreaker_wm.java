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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(400, 600);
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
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j  < 5; j++) {
                bricks.add(new Brick(i * 40 + 30, j * 20 + 50));
            }
        }
    }

    private void initPaddle() {
        paddle = new Paddle(150, 550);
    }

    private void initBall() {
        ball = new Ball(200, 500);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        drawGame();
    }

    private void updateGame() {
        ball.move();
    }

    private void checkCollisions() {
        // Check collision with bricks
        for (int i = 0; i < bricks.size(); i++) {
            Brick brick = bricks.get(i);
            if (ball.intersects(brick)) {
                brick.breakBrick();
                bricks.remove(brick);
                ball.bounce();
                score += 10;
                i--;
            }
        }

        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= 390) {
            ball.bounceHorizontal();
        }
        if (ball.getY() <= 0) {
            ball.bounceVertical();
        }
        if (ball.getY() >= 590) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                initBall();
            }
        }

        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceVertical();
        }
    }

    private void drawGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Brick brick : bricks) {
            brick.draw(g);
        }
        paddle.draw(g);
        ball.draw(g);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 20);
        g.drawString("Lives: " + lives, 20, 40);
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        bricks.clear();
        initBricks();
        initPaddle();
        initBall();
    }

    public void runTests() {
        // Self-tests can be added here if necessary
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
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    private class Brick {
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public boolean intersects(Brick other) {
            return false; // This method should not be here; intersection checks should be done in BrickBreaker
        }

        public boolean intersects(Ball ball) {
            return ball.getX() > x && ball.getX() < x + 30 && ball.getY() > y && ball.getY() < y + 15;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(Color.RED);
                g.fillRect(x, y, 30, 15);
            }
        }
    }

    private class Paddle {
        private int positionX;
        private final int width = 60;
        private final int height = 10;

        public Paddle(int x, int y) {
            this.positionX = x;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        public void moveRight() {
            if (positionX < 340) {
                positionX += 10;
            }
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(positionX, 550, width, height);
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX = 2;
        private int velocityY = -2;
        private final int diameter = 10;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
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

        public boolean intersects(Paddle paddle) {
            return positionX > paddle.positionX && positionX < paddle.positionX + paddle.width &&
                   positionY + diameter > paddle.height;
        }

        public boolean intersects(Brick brick) {
            return positionX > brick.x && positionX < brick.x + 30 &&
                   positionY > brick.y && positionY < brick.y + 15;
        }

        public int getX() {
            return positionX;
        }

        public int getY() {
            return positionY;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillOval(positionX, positionY, diameter, diameter);
        }
    }
}