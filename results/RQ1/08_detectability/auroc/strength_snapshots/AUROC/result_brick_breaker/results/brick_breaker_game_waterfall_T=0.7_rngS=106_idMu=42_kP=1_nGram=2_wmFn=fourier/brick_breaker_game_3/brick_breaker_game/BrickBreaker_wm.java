package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int DELAY = 16; // Approximately 60 FPS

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
        paddle = new Paddle();
        ball = new Ball();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        final int brickWidth = 60;
        final int brickHeight = 20;
        final int columns = 11;
        final int rows = 5;
        final int padding = 5;
        final int startX = (WIDTH - (brickWidth * columns + padding * (columns - 1))) / 2;
        final int startY = 50;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                int x = startX + col * (brickWidth + padding);
                int y = startY + row * (brickHeight + padding);
                bricks.add(new Brick(x, y, brickWidth, brickHeight));
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        drawGame();
    }

    private void updateGame() {
        paddle.update();
        ball.move();
    }

    private void checkCollisions() {
        // Check ball collision with walls
        if (ball.getPositionX() - Ball.RADIUS <= 0 || ball.getPositionX() + Ball.RADIUS >= getWidth()) {
            ball.bounceHorizontal();
        }
        if (ball.getPositionY() - Ball.RADIUS <= 0) {
            ball.bounceVertical();
        }
        if (ball.getPositionY() + Ball.RADIUS >= getHeight()) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.reset();
            }
        }

        // Check ball collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceVertical();
        }

        // Check ball collision with bricks
        bricks.removeIf(brick -> {
            if (ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounceVertical();
                score += 10;
                return true;
            }
            return false;
        });

        // Check if all bricks are broken
        if (bricks.isEmpty()) {
            restartGame();
        }
    }

    private void drawGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        drawBricks(g2d);
        drawPaddle(g2d);
        drawBall(g2d);
        drawScoreAndLives(g2d);
    }

    private void drawBricks(Graphics2D g2d) {
        for (Brick brick : bricks) {
            g2d.setColor(Color.BLUE);
            g2d.fill(brick.getShape());
        }
    }

    private void drawPaddle(Graphics2D g2d) {
        g2d.setColor(Color.GREEN);
        g2d.fill(paddle.getShape());
    }

    private void drawBall(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.fill(ball.getShape());
    }

    private void drawScoreAndLives(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 10, 20);
        g2d.drawString("Lives: " + lives, WIDTH - 100, 20);
    }

    private void restartGame() {
        bricks.clear();
        createBricks();
        paddle.reset();
        ball.reset();
        score = 0;
        lives = 3;
    }

    public void runTests() {
        // Self-tests can be added here if necessary
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.setMoveLeft(true);
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.setMoveRight(true);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.setMoveLeft(false);
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.setMoveRight(false);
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

        public Rectangle getShape() {
            return new Rectangle(x, y, width, height);
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    private class Paddle {
        private int positionX;
        private int width;
        private int height;
        private int velocity;
        private boolean moveLeft;
        private boolean moveRight;

        public Paddle() {
            positionX = WIDTH / 2 - 50;
            width = 100;
            height = 10;
            velocity = 10;
            moveLeft = false;
            moveRight = false;
        }

        public Rectangle getShape() {
            return new Rectangle(positionX, HEIGHT - height - 10, width, height);
        }

        public void update() {
            if (moveLeft && positionX > 0) {
                positionX -= velocity;
            }
            if (moveRight && positionX < WIDTH - width) {
                positionX += velocity;
            }
        }

        public void reset() {
            positionX = WIDTH / 2 - 50;
        }

        public void setMoveLeft(boolean moveLeft) {
            this.moveLeft = moveLeft;
        }

        public void setMoveRight(boolean moveRight) {
            this.moveRight = moveRight;
        }
    }

    private class Ball {
        public static final int RADIUS = 10;
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball() {
            reset();
        }

        public Ellipse2D getShape() {
            return new Ellipse2D.Double(positionX - RADIUS, positionY - RADIUS, 2 * RADIUS, 2 * RADIUS);
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public boolean intersects(Rectangle rect) {
            return getShape().intersects(rect);
        }

        public boolean intersects(Brick brick) {
            return intersects(brick.getShape());
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceHorizontal() {
            velocityX = -velocityX;
        }

        public void bounceVertical() {
            velocityY = -velocityY;
        }

        public void reset() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = -2;
        }
    }
}