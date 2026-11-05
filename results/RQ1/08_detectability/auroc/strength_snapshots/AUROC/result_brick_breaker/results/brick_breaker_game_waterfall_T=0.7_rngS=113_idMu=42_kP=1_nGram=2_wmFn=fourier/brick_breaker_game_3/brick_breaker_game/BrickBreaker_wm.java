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

    private static final int WIDTH = 600;
    private static final int HEIGHT = 400;
    private static final int DELAY = 15;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j  < 5; j++) {
                bricks.add(new Brick(i * 60 + 50, j * 20 + 50));
            }
        }

        paddle = new Paddle(WIDTH / 2 - 50, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2 - 10);

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (lives == 0) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Game Over! Score: " + score, WIDTH / 2 - 100, HEIGHT / 2);
            return;
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }

        paddle.draw(g);
        ball.draw(g);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 15));
        g.drawString("Score: " + score, 20, 20);
        g.drawString("Lives: " + lives, WIDTH - 100, 20);
    }

    private void updateGame() {
        ball.move();

        if (ball.y + ball.velocityY < 0 || ball.intersects(paddle)) {
            ball.bounce('y');
        }

        if (ball.x + ball.velocityX < 0 || ball.x + ball.width + ball.velocityX > WIDTH) {
            ball.bounce('x');
        }

        if (ball.y + ball.height + ball.velocityY > HEIGHT) {
            lives--;
            restartGame();
        }

        checkCollisions();
    }

    private void checkCollisions() {
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounce('y');
                score += 10;
            }
        }
    }

    private void restartGame() {
        if (lives == 0) {
            timer.stop();
        } else {
            ball = new Ball(WIDTH / 2, HEIGHT / 2 - 10);
            paddle = new Paddle(WIDTH / 2 - 50, HEIGHT - 50);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker gamePanel = new BrickBreaker();
        frame.add(gamePanel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
        private int x;
        private int y;
        private int width = 60;
        private int height = 20;
        private boolean isBroken = false;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, width, height);
            g.setColor(Color.WHITE);
            g.drawRect(x, y, width, height);
        }
    }

    private class Paddle {
        private int x;
        private int y;
        private int width = 100;
        private int height = 10;
        private int velocity = 15;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void moveLeft() {
            if (x - velocity >= 0) {
                x -= velocity;
            }
        }

        public void moveRight() {
            if (x + width + velocity <= WIDTH) {
                x += velocity;
            }
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, y, width, height);
            g.setColor(Color.WHITE);
            g.drawRect(x, y, width, height);
        }
    }

    private class Ball {
        private int x;
        private int y;
        private int width = 20;
        private int height = 20;
        private int velocityX = 2;
        private int velocityY = 2;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            } else if (axis == 'y') {
                velocityY = -velocityY;
            }
        }

        public boolean intersects(Brick brick) {
            return getBounds().intersects(brick.x, brick.y, brick.width, brick.height);
        }

        public boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.x, paddle.y, paddle.width, paddle.height);
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(x, y, width, height);
            g.setColor(Color.WHITE);
            g.drawOval(x, y, width, height);
        }
    }
}