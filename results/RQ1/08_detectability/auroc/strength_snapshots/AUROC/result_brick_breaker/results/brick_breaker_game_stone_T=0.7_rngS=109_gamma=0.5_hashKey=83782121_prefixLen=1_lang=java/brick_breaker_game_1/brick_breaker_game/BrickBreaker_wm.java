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
        initializeGame();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                int x = col * (BRICK_WIDTH + 5) + 30;
                int y = row * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(x, y));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        g.setColor(Color.BLUE);
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);

        g.setColor(Color.YELLOW);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_DIAMETER, BALL_DIAMETER);

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 80, 20);

        if (lives == 0) {
            g.setFont(new Font("Verdana", Font.BOLD, 40));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        } else if (bricks.isEmpty()) {
            g.setFont(new Font("Verdana", Font.BOLD, 40));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        // Ball collision with walls
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - BALL_DIAMETER) {
            ball.reverseHorizontalDirection();
        }
        if (ball.getPositionY() <= 0) {
            ball.reverseVerticalDirection();
        }
        if (ball.getPositionY() >= HEIGHT - BALL_DIAMETER) {
            lives--;
            restartGame();
        }

        // Ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.reverseVerticalDirection();
        }

        // Ball collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                bricks.remove(brick);
                score += 10;
                ball.reverseVerticalDirection();
                break;
            }
        }
    }

    private void restartGame() {
        ball.setPosition(WIDTH / 2, HEIGHT / 2);
        paddle.setPosition(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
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
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }
        if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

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
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        private int positionX;
        private int positionY;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void setPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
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
    }

    class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = 2;
            this.velocityY = 2;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void setPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void reverseHorizontalDirection() {
            velocityX = -velocityX;
        }

        public void reverseVerticalDirection() {
            velocityY = -velocityY;
        }

        public boolean intersects(Brick brick) {
            Rectangle ballRect = new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
            Rectangle brickRect = new Rectangle(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            return ballRect.intersects(brickRect);
        }

        public boolean intersects(Paddle paddle) {
            Rectangle ballRect = new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
            Rectangle paddleRect = new Rectangle(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);
            return ballRect.intersects(paddleRect);
        }
    }
}