package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int DELAY = 16; // Approximately 60 FPS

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
                bricks.add(new Brick(i * 75 + 20, j * 20 + 50));
            }
        }

        paddle = new Paddle(WIDTH / 2 - 50, HEIGHT - 30);
        ball = new Ball(WIDTH / 2, HEIGHT / 2 - 15);

        score = 0;
        lives = 3;

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }
        paddle.draw(g);
        ball.draw(g);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 20);
        g.drawString("Lives: " + lives, WIDTH - 100, 20);

        if (lives == 0) {
            g.drawString("Game Over", WIDTH / 2 - 50, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();

        if (ball.positionY >= HEIGHT) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
        }
    }

    private void checkCollisions() {
        if (ball.positionY <= 0 || ball.positionY >= HEIGHT - ball.velocityY) {
            ball.bounce('y');
        }
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - ball.velocityX) {
            ball.bounce('x');
        }

        if (ball.intersects(paddle)) {
            ball.bounce('y');
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && brick.intersects(ball)) {
                brick.breakBrick();
                ball.bounce('y');
                score += 10;
            }
        }
    }

    private void restartGame() {
        ball.positionX = WIDTH / 2;
        ball.positionY = HEIGHT / 2 - 15;
        paddle.positionX = WIDTH / 2 - 50;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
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
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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

        public boolean intersects(Ball ball) {
            return ball.positionX >= x && ball.positionX <= x + 70 &&
                   ball.positionY >= y && ball.positionY <= y + 20;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, 70, 20);
            g.setColor(Color.WHITE);
            g.drawRect(x, y, 70, 20);
        }
    }

    private class Paddle {
        private int positionX;
        private int width = 100;
        private int height = 10;

        public Paddle(int x, int y) {
            this.positionX = x;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 20;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - width) {
                positionX += 20;
            }
        }

        public boolean intersects(Ball ball) {
            return ball.positionX >= positionX && ball.positionX <= positionX + width &&
                   ball.positionY >= HEIGHT - height - ball.velocityY && ball.positionY <= HEIGHT;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, HEIGHT - height, width, height);
            g.setColor(Color.WHITE);
            g.drawRect(positionX, HEIGHT - height, width, height);
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX = 2;
        private int velocityY = -2;
        private int diameter = 20;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            } else if (axis == 'y') {
                velocityY = -velocityY;
            }
        }

        public boolean intersects(Paddle paddle) {
            return positionX >= paddle.positionX && positionX <= paddle.positionX + paddle.width &&
                   positionY >= HEIGHT - paddle.height - diameter && positionY <= HEIGHT;
        }

        public boolean intersects(Brick brick) {
            return positionX >= brick.x && positionX <= brick.x + 70 &&
                   positionY >= brick.y && positionY <= brick.y + 20;
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, diameter, diameter);
            g.setColor(Color.WHITE);
            g.drawOval(positionX, positionY, diameter, diameter);
        }
    }
}