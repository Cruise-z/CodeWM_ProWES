package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener {

    private static final int WIDTH = 300;
    private static final int HEIGHT = 400;
    private static final int DELAY = 15;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setFocusable(true);
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));

        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle();
        ball = new Ball();

        initBricks();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initBricks() {
        int rows = 5;
        int cols = 6;
        int brickWidth = 40;
        int brickHeight = 15;
        int startX = (WIDTH - (cols * brickWidth)) / 2;
        int startY = 30;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int x = startX + j * brickWidth;
                int y = startY + i * brickHeight;
                bricks.add(new Brick(x, y, brickWidth, brickHeight));
            }
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (lives > 0) {
            drawBricks(g);
            drawPaddle(g);
            drawBall(g);
            showStatus(g);
        } else {
            gameOver(g);
        }
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getX(), getHeight() - 30, paddle.getWidth(), paddle.getHeight());
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.getX(), ball.getY(), ball.getDiameter(), ball.getDiameter());
    }

    private void showStatus(Graphics g) {
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 60, 20);
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 20));
        g.drawString("Game Over", WIDTH / 2 - 50, HEIGHT / 2);
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.getY() >= getHeight() - 30) {
            lives--;
            if (lives == 0) {
                timer.stop();
            } else {
                restartGame();
            }
        }

        if (ball.getY() <= 0) {
            ball.bounceY();
        }

        if (ball.getX() <= 0 || ball.getX() >= getWidth() - ball.getDiameter()) {
            ball.bounceX();
        }

        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (brick.isBroken()) {
                continue;
            }
            if (ball.intersects(brick)) {
                score += 5;
                brick.breakBrick();
                ball.bounceY();
            }
        }
    }

    private void restartGame() {
        ball.resetPosition();
        paddle.resetPosition();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            paddle.keyPressed(e);
        }

        @Override
        public void keyReleased(KeyEvent e) {
            paddle.keyReleased(e);
        }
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
        private static final int WIDTH = 60;
        private static final int HEIGHT = 10;
        private int x;
        private int dx;

        public Paddle() {
            resetPosition();
        }

        public int getX() {
            return x;
        }

        public int getWidth() {
            return WIDTH;
        }

        public int getHeight() {
            return HEIGHT;
        }

        public void move() {
            x += dx;
            if (x <= 0) {
                x = 0;
            }
            if (x >= WIDTH - WIDTH) {
                x = WIDTH - WIDTH;
            }
        }

        public void moveLeft() {
            dx = -2;
        }

        public void moveRight() {
            dx = 2;
        }

        public void stop() {
            dx = 0;
        }

        public void resetPosition() {
            x = (WIDTH - WIDTH) / 2;
            dx = 0;
        }

        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();
            if (key == KeyEvent.VK_LEFT) {
                moveLeft();
            }
            if (key == KeyEvent.VK_RIGHT) {
                moveRight();
            }
        }

        public void keyReleased(KeyEvent e) {
            int key = e.getKeyCode();
            if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT) {
                stop();
            }
        }
    }

    private class Ball {
        private static final int DIAMETER = 20;
        private int x;
        private int y;
        private int dx;
        private int dy;

        public Ball() {
            resetPosition();
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getDiameter() {
            return DIAMETER;
        }

        public void move() {
            x += dx;
            y += dy;
        }

        public void bounceX() {
            dx = -dx;
        }

        public void bounceY() {
            dy = -dy;
        }

        public boolean intersects(Brick brick) {
            Rectangle rect1 = new Rectangle(x, y, DIAMETER, DIAMETER);
            Rectangle rect2 = new Rectangle(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            return rect1.intersects(rect2);
        }

        public boolean intersects(Paddle paddle) {
            Rectangle rect1 = new Rectangle(x, y, DIAMETER, DIAMETER);
            Rectangle rect2 = new Rectangle(paddle.getX(), getHeight() - 30, paddle.getWidth(), paddle.getHeight());
            return rect1.intersects(rect2);
        }

        public void resetPosition() {
            x = WIDTH / 2 - DIAMETER / 2;
            y = HEIGHT / 2 - DIAMETER / 2;
            dx = 2;
            dy = -2;
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}