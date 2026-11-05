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
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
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
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }

        paddle.draw(g);
        ball.draw(g);

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 70, 20);

        if (lives == 0) {
            g.setFont(new Font("Verdana", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 150, HEIGHT / 2);
            timer.stop();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        ball.move();

        if (ball.positionY > HEIGHT) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
        }

        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.positionY <= 0 || ball.bounceTopBottom()) {
            ball.velocityY *= -1;
        }

        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_SIZE) {
            ball.velocityX *= -1;
        }

        if (ball.intersects(paddle)) {
            ball.bounceTopBottom();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && brick.intersects(ball)) {
                brick.breakBrick();
                ball.bounceTopBottom();
                score += 10;
            }
        }
    }

    private void restartGame() {
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }

        if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used in this game
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used in this game
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    class Brick {
        int positionX;
        int positionY;
        boolean isBroken;

        Brick(int x, int y) {
            positionX = x;
            positionY = y;
            isBroken = false;
        }

        void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
            g.setColor(Color.WHITE);
            g.drawRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
        }

        boolean intersects(Ball ball) {
            return ball.positionX + BALL_SIZE > positionX &&
                   ball.positionX < positionX + BRICK_WIDTH &&
                   ball.positionY + BALL_SIZE > positionY &&
                   ball.positionY < positionY + BRICK_HEIGHT;
        }

        void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        int positionX;
        int positionY;

        Paddle(int x, int y) {
            positionX = x;
            positionY = y;
        }

        void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
            g.setColor(Color.WHITE);
            g.drawRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 10;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = 2;
            velocityY = 2;
        }

        void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(positionX, positionY, BALL_SIZE, BALL_SIZE);
            g.setColor(Color.WHITE);
            g.drawOval(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        boolean bounceTopBottom() {
            return positionY <= 0 || positionY >= HEIGHT - BALL_SIZE;
        }

        boolean intersects(Paddle paddle) {
            return positionX + BALL_SIZE > paddle.positionX &&
                   positionX < paddle.positionX + PADDLE_WIDTH &&
                   positionY + BALL_SIZE > paddle.positionY &&
                   positionY < paddle.positionY + PADDLE_HEIGHT;
        }
    }
}