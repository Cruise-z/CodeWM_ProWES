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

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROW_COUNT = 5;
    private static final int COL_COUNT = 10;
    private static final int DELAY = 10;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        createBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        for (int i = 0; i < ROW_COUNT; i++) {
            for (int j = 0; j < COL_COUNT; j++) {
                int x = j * (BRICK_WIDTH + 5) + 30;
                int y = i * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT));
            }
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (lives == 0) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Game Over! Score: " + score, WIDTH / 2 - 150, HEIGHT / 2);
            return;
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("You Win! Score: " + score, WIDTH / 2 - 150, HEIGHT / 2);
            return;
        }

        paddle.draw(g);
        ball.draw(g);

        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);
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
        if (ball.positionY <= 0 || ball.positionY >= HEIGHT - BALL_SIZE) {
            ball.bounce('y');
        }
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_SIZE) {
            ball.bounce('x');
        }

        if (paddle.intersects(ball)) {
            ball.bounce('y');
        }

        for (Brick brick : bricks) {
            if (brick.intersects(ball)) {
                brick.isBroken = true;
                ball.bounce('y');
                score += 10;
            }
        }
    }

    private void restartGame() {
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
    }

    public void runTests() {
        // Self-tests can be added here if necessary
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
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

    private class Brick {
        int x, y, width, height;
        boolean isBroken;

        public Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, width, height);
            g.setColor(Color.WHITE);
            g.drawRect(x, y, width, height);
        }

        public boolean intersects(Ball ball) {
            return !isBroken && getBounds().intersects(ball.getBounds());
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }
    }

    private class Paddle {
        int positionX, positionY;
        private static final int SPEED = 15;

        public Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
            g.setColor(Color.WHITE);
            g.drawRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void moveLeft() {
            positionX = Math.max(positionX - SPEED, 0);
        }

        public void moveRight() {
            positionX = Math.min(positionX + SPEED, WIDTH - PADDLE_WIDTH);
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    private class Ball {
        int positionX, positionY;
        int velocityX, velocityY;
        private static final int SPEED = 2;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = SPEED;
            this.velocityY = -SPEED;
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, BALL_SIZE, BALL_SIZE);
            g.setColor(Color.WHITE);
            g.drawOval(positionX, positionY, BALL_SIZE, BALL_SIZE);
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

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }
    }
}