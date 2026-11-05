package com.example;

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

        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH, row * BRICK_HEIGHT));
            }
        }
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 30);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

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
            g.setFont(new Font("Verdana", Font.BOLD, 30));
            g.drawString("Game Over", WIDTH / 2 - 80, HEIGHT / 2);
            return;
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Verdana", Font.BOLD, 30));
            g.drawString("You Win!", WIDTH / 2 - 60, HEIGHT / 2);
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
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);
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
        if (ball.positionY + ball.velocityY <= 0) {
            ball.bounce('y');
        }
        if (ball.positionX + ball.velocityX <= 0 || ball.positionX + ball.velocityX >= WIDTH - BALL_SIZE) {
            ball.bounce('x');
        }
        if (ball.positionY + ball.velocityY >= HEIGHT - BALL_SIZE) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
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
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 30);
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
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
        int x, y;
        boolean isBroken;

        Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            g.setColor(Color.WHITE);
            g.drawRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        void breakBrick() {
            isBroken = true;
        }

        Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    private class Paddle {
        int positionX;
        int velocityX;
        private static final int VELOCITY = 10;

        Paddle(int positionX, int positionY) {
            this.positionX = positionX;
            this.velocityX = 0;
        }

        void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(positionX, HEIGHT - PADDLE_HEIGHT, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        void moveLeft() {
            velocityX = -VELOCITY;
        }

        void moveRight() {
            velocityX = VELOCITY;
        }

        void update() {
            positionX += velocityX;
            if (positionX < 0) {
                positionX = 0;
            } else if (positionX > WIDTH - PADDLE_WIDTH) {
                positionX = WIDTH - PADDLE_WIDTH;
            }
            velocityX = 0;
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, HEIGHT - PADDLE_HEIGHT, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    private class Ball {
        int positionX, positionY;
        int velocityX, velocityY;
        private static final int VELOCITY = 3;

        Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = VELOCITY;
            this.velocityY = -VELOCITY;
        }

        void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            } else if (axis == 'y') {
                velocityY = -velocityY;
            }
        }

        boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.getBounds());
        }

        boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }
    }
}