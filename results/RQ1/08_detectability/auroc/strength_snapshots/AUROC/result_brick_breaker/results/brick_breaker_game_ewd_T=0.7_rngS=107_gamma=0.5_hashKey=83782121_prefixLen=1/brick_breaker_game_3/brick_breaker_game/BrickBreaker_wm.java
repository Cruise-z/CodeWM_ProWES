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
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_DIAMETER = 20;
    private static final int BALL_SPEED = 5;
    private static final int PADDLE_SPEED = 10;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 100) / BRICK_COLUMNS;
    private static final int BRICK_HEIGHT = 20;

    private Timer timer;
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public BrickBreaker() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        initializeBricks();
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, BALL_SPEED, -BALL_SPEED);

        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeBricks() {
        bricks.clear();
        for (int i = 0; i < BRICK_COLUMNS; i++) {
            for (int j = 0; j < BRICK_ROWS; j++) {
                bricks.add(new Brick(i * BRICK_WIDTH + 50, j * BRICK_HEIGHT + 50));
            }
        }
    }

    public void startGame() {
        initializeBricks();
        paddle.resetPosition();
        ball.resetPosition();
        lives = 3;
        score = 0;
        repaint();
    }

    public void updateGame() {
        ball.move();
        if (ball.getY() + BALL_DIAMETER >= HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                startGame();
            } else {
                ball.resetPosition();
            }
        }
    }

    public void drawGame(Graphics g) {
        g.setColor(Color.GRAY);
        paddle.draw(g);
        g.setColor(Color.YELLOW);
        ball.draw(g);
        g.setColor(Color.BLUE);
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                brick.draw(g);
            }
        }
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 50, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);
    }

    public void checkCollisions() {
        if (ball.getX() <= 0 || ball.getX() + BALL_DIAMETER >= WIDTH) {
            ball.reverseX();
        }
        if (ball.getY() <= 0) {
            ball.reverseY();
        }

        if (ball.intersects(paddle)) {
            ball.reverseY();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                ball.reverseY();
                score += 10;
            }
        }
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Placeholder for tests
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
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
        private final int x;
        private final int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void draw(Graphics g) {
            g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    private class Paddle {
        private int positionX;

        public Paddle(int x, int y) {
            this.positionX = x;
        }

        public void draw(Graphics g) {
            g.fillRect(positionX, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= PADDLE_SPEED;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += PADDLE_SPEED;
            }
        }

        public void resetPosition() {
            positionX = (WIDTH - PADDLE_WIDTH) / 2;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y, int vx, int vy) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = vx;
            this.velocityY = vy;
        }

        public void draw(Graphics g) {
            g.fillOval(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce() {
            velocityX *= -1;
            velocityY *= -1;
        }

        public void reverseX() {
            velocityX *= -1;
        }

        public void reverseY() {
            velocityY *= -1;
        }

        public int getX() {
            return positionX;
        }

        public int getY() {
            return positionY;
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
        }

        public boolean intersects(Rectangle rect) {
            return rect.intersects(new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER));
        }
    }
}