package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements KeyListener, ActionListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_DIAMETER = 20;
    private static final int BALL_SPEED_X = 2;
    private static final int BALL_SPEED_Y = 3;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 50) / BRICK_COLUMNS;
    private static final int BRICK_HEIGHT = 20;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLUMNS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 25, i * BRICK_HEIGHT + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        paddle.draw(g);
        ball.draw(g);
        for (Brick brick : bricks) {
            brick.draw(g);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 50, 30);
        g.drawString("Lives: " + lives, WIDTH - 150, 30);

        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        } else if (bricks.isEmpty()) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        // Check collision with walls
        if (ball.getX() <= 0 || ball.getX() >= WIDTH - BALL_DIAMETER) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        if (ball.getY() >= HEIGHT - BALL_DIAMETER) {
            lives--;
            restartGame();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (ball.intersects(brick)) {
                ball.bounceY();
                brick.breakBrick();
                bricks.remove(brick);
                score += 10;
                break;
            }
        }
    }

    private void restartGame() {
        if (lives > 0) {
            ball = new Ball(WIDTH / 2, HEIGHT / 2);
            paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - 50);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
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
        // Not used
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

    private class Brick {
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        public void breakBrick() {
            isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
        }
    }

    private class Paddle {
        private int x;
        private int y;
        private int width;
        private int height;
        private int speed;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
            this.width = PADDLE_WIDTH;
            this.height = PADDLE_HEIGHT;
            this.speed = 10;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, y, width, height);
        }

        public void moveLeft() {
            if (x > 0) {
                x -= speed;
            }
        }

        public void moveRight() {
            if (x < WIDTH - PADDLE_WIDTH) {
                x += speed;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }

        public boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
        }
    }

    private class Ball {
        private int x;
        private int y;
        private int diameter;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
            this.diameter = BALL_DIAMETER;
            this.velocityX = BALL_SPEED_X;
            this.velocityY = BALL_SPEED_Y;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, diameter, diameter);
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounceX() {
            velocityX = -velocityX;
        }

        public void bounceY() {
            velocityY = -velocityY;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, diameter, diameter);
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }
    }
}