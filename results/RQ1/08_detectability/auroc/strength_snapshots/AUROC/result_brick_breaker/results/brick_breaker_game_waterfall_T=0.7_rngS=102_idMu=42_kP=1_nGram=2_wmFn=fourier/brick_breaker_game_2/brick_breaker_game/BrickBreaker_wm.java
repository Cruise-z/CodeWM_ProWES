package com.example.games;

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
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = WIDTH / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;
    private static final int DELAY = 10;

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
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH, row * BRICK_HEIGHT));
            }
        }

        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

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
        if (lives == 0 || bricks.isEmpty()) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Verdana", Font.BOLD, 30));
            g.drawString("Game Over! Score: " + score, WIDTH / 2 - 150, HEIGHT / 2);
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
        g.setFont(new Font("Verdana", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 100, 20);
    }

    private void updateGame() {
        ball.move();

        if (ball.positionY >= HEIGHT) {
            lives--;
            restartGame();
        }

        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.positionY <= 0) {
            ball.bounce('y');
        }
        if (ball.positionX <= 0 || ball.positionX >= WIDTH) {
            ball.bounce('x');
        }

        if (ball.intersects(paddle)) {
            ball.bounce('y');
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounce('y');
                score += 10;
            }
        }
    }

    private void restartGame() {
        if (lives == 0 || bricks.isEmpty()) {
            timer.stop();
        } else {
            ball.positionX = WIDTH / 2;
            ball.positionY = HEIGHT / 2;
            ball.velocityX = 1;
            ball.velocityY = -1;
        }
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
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
        private int positionX;
        private int positionY;
        private boolean isBroken;

        public Brick(int x, int y) {
            positionX = x;
            positionY = y;
            isBroken = false;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean intersects(Ball ball) {
            return ball.positionX + ball.BALL_SIZE > positionX &&
                   ball.positionX < positionX + BRICK_WIDTH &&
                   ball.positionY + ball.BALL_SIZE > positionY &&
                   ball.positionY < positionY + BRICK_HEIGHT;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
            g.setColor(Color.WHITE);
            g.drawRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    private class Paddle {
        private int positionX;
        private int positionY;

        public Paddle(int x, int y) {
            positionX = x;
            positionY = y;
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

        public boolean intersects(Ball ball) {
            return ball.positionX + ball.BALL_SIZE > positionX &&
                   ball.positionX < positionX + PADDLE_WIDTH &&
                   ball.positionY + ball.BALL_SIZE > positionY &&
                   ball.positionY < positionY + PADDLE_HEIGHT;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
            g.setColor(Color.WHITE);
            g.drawRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    private class Ball {
        public int positionX;
        public int positionY;
        private int velocityX;
        private int velocityY;
        public static final int BALL_SIZE = 20;

        public Ball(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = 1;
            velocityY = -1;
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

        public boolean intersects(Brick brick) {
            return positionX + BALL_SIZE > brick.positionX &&
                   positionX < brick.positionX + BRICK_WIDTH &&
                   positionY + BALL_SIZE > brick.positionY &&
                   positionY < brick.positionY + BRICK_HEIGHT;
        }

        public boolean intersects(Paddle paddle) {
            return positionX + BALL_SIZE > paddle.positionX &&
                   positionX < paddle.positionX + PADDLE_WIDTH &&
                   positionY + BALL_SIZE > paddle.positionY &&
                   positionY < paddle.positionY + PADDLE_HEIGHT;
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, BALL_SIZE, BALL_SIZE);
            g.setColor(Color.WHITE);
            g.drawOval(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }
    }
}