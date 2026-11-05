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

    private Timer timer;
    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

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
        int startX = (WIDTH - cols * brickWidth) / 2;
        int startY = 30;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                bricks.add(new Brick(startX + j * brickWidth, startY + i * brickHeight));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (lives == 0) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Verdana", Font.BOLD, 20));
            g.drawString("Game Over", WIDTH / 2 - 50, HEIGHT / 2);
            return;
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Verdana", Font.BOLD, 20));
            g.drawString("You Win!", WIDTH / 2 - 50, HEIGHT / 2);
            return;
        }

        g.setColor(Color.BLUE);
        g.fillRect(paddle.positionX, HEIGHT - 30, Paddle.WIDTH, Paddle.HEIGHT);

        g.setColor(Color.GREEN);
        g.fillOval(ball.positionX, ball.positionY, Ball.SIZE, Ball.SIZE);

        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.RED);
                g.fillRect(brick.x, brick.y, Brick.WIDTH, Brick.HEIGHT);
            }
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 60, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
        paddle.updatePosition();
    }

    private void checkCollisions() {
        if (ball.positionY + Ball.SIZE >= HEIGHT) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
        }

        if (ball.positionY <= 0) {
            ball.bounceY();
        }

        if (ball.positionX <= 0 || ball.positionX + Ball.SIZE >= WIDTH) {
            ball.bounceX();
        }

        if (ball.positionY + Ball.SIZE >= paddle.positionY &&
            ball.positionX + Ball.SIZE >= paddle.positionX &&
            ball.positionX <= paddle.positionX + Paddle.WIDTH) {
            ball.bounceY();
        }

        bricks.removeIf(brick -> {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounceY();
                score += 10;
                return true;
            }
            return false;
        });
    }

    private void restartGame() {
        ball = new Ball();
        paddle = new Paddle();
    }

    public void startGame() {
        // Game starts automatically when the panel is initialized
    }

    public void runTests() {
        // Placeholder for running tests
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

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyReleased(KeyEvent e) {
            paddle.keyReleased(e);
        }

        @Override
        public void keyPressed(KeyEvent e) {
            paddle.keyPressed(e);
        }
    }

    class Brick {
        static final int WIDTH = 40;
        static final int HEIGHT = 15;
        int x;
        int y;
        boolean isBroken;

        Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }

        boolean intersects(Brick other) {
            return false; // Placeholder for intersection logic
        }

        boolean intersects(Ball ball) {
            return ball.positionX + Ball.SIZE > x &&
                   ball.positionX < x + WIDTH &&
                   ball.positionY + Ball.SIZE > y &&
                   ball.positionY < y + HEIGHT;
        }
    }

    class Paddle {
        static final int WIDTH = 60;
        static final int HEIGHT = 10;
        int positionX;
        int dx;

        Paddle() {
            positionX = (WIDTH - WIDTH) / 2;
            dx = 0;
        }

        void moveLeft() {
            dx = -2;
        }

        void moveRight() {
            dx = 2;
        }

        void updatePosition() {
            positionX += dx;
            if (positionX <= 0) {
                positionX = 0;
            } else if (positionX >= WIDTH - WIDTH) {
                positionX = WIDTH - WIDTH;
            }
        }

        void keyReleased(KeyEvent e) {
            dx = 0;
        }

        void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if (key == KeyEvent.VK_LEFT) {
                moveLeft();
            }

            if (key == KeyEvent.VK_RIGHT) {
                moveRight();
            }
        }
    }

    class Ball {
        static final int SIZE = 10;
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 1;
            velocityY = -1;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounceX() {
            velocityX = -velocityX;
        }

        void bounceY() {
            velocityY = -velocityY;
        }
    }
}