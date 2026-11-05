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
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public BrickBreaker() {
        initBricks();
        paddle = new Paddle(WIDTH / 2 - Paddle.WIDTH / 2, HEIGHT - Paddle.HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initBricks() {
        bricks = new ArrayList<>();
        int rows = 5;
        int cols = 6;
        int brickWidth = (WIDTH - 10) / cols;
        int brickHeight = 15;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                bricks.add(new Brick(10 + j * brickWidth, 30 + i * brickHeight, brickWidth, brickHeight));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (lives == 0 || bricks.isEmpty()) {
            if (bricks.isEmpty()) {
                g.setColor(Color.GREEN);
                g.drawString("You Win!", WIDTH / 2 - 30, HEIGHT / 2);
            } else {
                g.setColor(Color.RED);
                g.drawString("Game Over", WIDTH / 2 - 40, HEIGHT / 2);
            }
            timer.stop();
        } else {
            drawBricks(g);
            drawPaddle(g);
            drawBall(g);
            drawScoreAndLives(g);
        }
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(brick.x, brick.y, brick.width, brick.height);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, HEIGHT - Paddle.HEIGHT - 10, Paddle.WIDTH, Paddle.HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.positionX, ball.positionY, Ball.DIAMETER, Ball.DIAMETER);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 70, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        paddle.update();
        ball.move();
    }

    private void checkCollisions() {
        if (ball.positionY + Ball.DIAMETER >= HEIGHT) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
        }

        if (ball.positionY <= 0) {
            ball.bounceY();
        }

        if (ball.positionX <= 0 || ball.positionX + Ball.DIAMETER >= WIDTH) {
            ball.bounceX();
        }

        if (paddle.intersects(ball)) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && brick.intersects(ball)) {
                brick.breakBrick();
                ball.bounceY();
                score += 10;
            }
        }

        bricks.removeIf(Brick::isBroken);
    }

    private void restartGame() {
        paddle.reset(WIDTH / 2 - Paddle.WIDTH / 2, HEIGHT - Paddle.HEIGHT - 10);
        ball.reset(WIDTH / 2, HEIGHT / 2);
    }

    public void startGame() {
        // Initialize game components here if needed
    }

    public void runTests() {
        // Implement test cases here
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
        int x;
        int y;
        int width;
        int height;
        boolean isBroken;

        Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }

        Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }

        boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
        }
    }

    class Paddle {
        static final int WIDTH = 60;
        static final int HEIGHT = 10;
        int positionX;
        int dx;

        Paddle(int x, int y) {
            this.positionX = x;
            dx = 0;
        }

        void move() {
            positionX += dx;
            if (positionX <= 0) {
                positionX = 0;
            } else if (positionX >= WIDTH - WIDTH) {
                positionX = WIDTH - WIDTH;
            }
        }

        void moveLeft() {
            dx = -2;
        }

        void moveRight() {
            dx = 2;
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

        Rectangle getBounds() {
            return new Rectangle(positionX, HEIGHT - HEIGHT - 10, WIDTH, HEIGHT);
        }

        void update() {
            move();
        }

        void reset(int x, int y) {
            positionX = x;
            dx = 0;
        }
    }

    class Ball {
        static final int DIAMETER = 16;
        int positionX;
        int positionY;
        int velocityX = 1;
        int velocityY = -1;

        Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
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

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, DIAMETER, DIAMETER);
        }

        void reset(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = 1;
            velocityY = -1;
        }
    }
}