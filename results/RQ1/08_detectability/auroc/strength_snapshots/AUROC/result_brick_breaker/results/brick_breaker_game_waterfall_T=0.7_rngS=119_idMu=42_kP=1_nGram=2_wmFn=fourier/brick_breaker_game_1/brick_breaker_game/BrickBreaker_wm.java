package com.example.games;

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
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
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
        createBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_SIZE / 2, HEIGHT / 2 - BALL_SIZE / 2);
        score = 0;
        lives = 3;

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                int brickX = col * (BRICK_WIDTH + 5) + 30;
                int brickY = row * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(brickX, brickY));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 20, 25);
        g2d.drawString("Lives: " + lives, WIDTH - 100, 25);

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                brick.draw(g2d);
            }
        }

        paddle.draw(g2d);
        ball.draw(g2d);

        if (lives == 0 || bricks.stream().noneMatch(brick -> !brick.isBroken())) {
            gameWonOrLost(g2d);
        }
    }

    private void gameWonOrLost(Graphics2D g2d) {
        timer.stop();
        String msg = lives == 0 ? "Game Over" : "You Win!";
        g2d.setColor(Color.RED);
        g2d.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics fm = getFontMetrics(g2d.getFont());
        g2d.drawString(msg, (WIDTH - fm.stringWidth(msg)) / 2, HEIGHT / 2);
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.getPositionY() + BALL_SIZE >= HEIGHT) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
        }

        if (ball.getPositionY() <= 0) {
            ball.bounce('y');
        }

        if (ball.getPositionX() <= 0 || ball.getPositionX() + BALL_SIZE >= WIDTH) {
            ball.bounce('x');
        }

        if (ball.intersects(paddle)) {
            ball.bounce('y');
        }

        for (Brick brick : bricks) {
            if (brick.intersects(ball) && !brick.isBroken()) {
                brick.breakBrick();
                ball.bounce('y');
                score += 10;
            }
        }
    }

    private void restartGame() {
        paddle.setPositionX(WIDTH / 2 - PADDLE_WIDTH / 2);
        ball.setPosition(WIDTH / 2 - BALL_SIZE / 2, HEIGHT / 2 - BALL_SIZE / 2);
        ball.setVelocity(-1, -1);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (lives > 0 && bricks.stream().anyMatch(brick -> !brick.isBroken())) {
            updateGame();
            repaint();
        }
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
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.GREEN);
            g2d.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public boolean intersects(Ball ball) {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT).intersects(
                    new Rectangle(ball.getPositionX(), ball.getPositionY(), BALL_SIZE, BALL_SIZE)
            );
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }
    }

    private class Paddle {
        private int x;
        private int y;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.BLUE);
            g2d.fillRect(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void moveLeft() {
            if (x > 0) {
                x -= 10;
            }
        }

        public void moveRight() {
            if (x < WIDTH - PADDLE_WIDTH) {
                x += 10;
            }
        }

        public void setPositionX(int x) {
            this.x = x;
        }
    }

    private class Ball {
        private int x;
        private int y;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocityX = -1;
            this.velocityY = -1;
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.YELLOW);
            g2d.fillOval(x, y, BALL_SIZE, BALL_SIZE);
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

        public boolean intersects(Paddle paddle) {
            return new Rectangle(x, y, BALL_SIZE, BALL_SIZE).intersects(
                    new Rectangle(paddle.x, paddle.y, PADDLE_WIDTH, PADDLE_HEIGHT)
            );
        }

        public int getPositionX() {
            return x;
        }

        public int getPositionY() {
            return y;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void setVelocity(int velocityX, int velocityY) {
            this.velocityX = velocityX;
            this.velocityY = velocityY;
        }
    }
}