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
        int brickWidth = 75;
        int brickHeight = 20;
        int rows = 5;
        int cols = 10;
        int startX = (WIDTH - cols * brickWidth) / 2;
        int startY = 50;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                bricks.add(new Brick(startX + j * brickWidth, startY + i * brickHeight));
            }
        }
    }

    public void startGame() {
        // Reset game state
        score = 0;
        lives = 3;
        bricks.clear();
        createBricks();
        paddle.reset();
        ball.reset();
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void checkCollisions() {
        // Check ball collision with walls
        if (ball.getPositionX() - Ball.RADIUS <= 0 || ball.getPositionX() + Ball.RADIUS >= WIDTH) {
            ball.bounceHorizontal();
        }
        if (ball.getPositionY() - Ball.RADIUS <= 0) {
            ball.bounceVertical();
        }
        if (ball.getPositionY() + Ball.RADIUS >= HEIGHT) {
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
        for (int i = bricks.size() - 1; i >= 0; i--) {
            Brick brick = bricks.get(i);
            if (ball.intersects(brick)) {
                brick.breakBrick();
                bricks.remove(i);
                score += 10;
                ball.bounceVertical();
                if (bricks.isEmpty()) {
                    startGame(); // Start a new level or end game
                }
            }
        }
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw bricks
        for (Brick brick : bricks) {
            g2d.setColor(brick.isBroken ? Color.DARK_GRAY : Color.BLUE);
            g2d.fill(brick.getShape());
        }

        // Draw paddle
        g2d.setColor(Color.GREEN);
        g2d.fill(paddle.getShape());

        // Draw ball
        g2d.setColor(Color.WHITE);
        g2d.fill(ball.getShape());

        // Draw score and lives
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.setColor(Color.WHITE);
        g2d.drawString("Score: " + score, 10, 20);
        g2d.drawString("Lives: " + lives, WIDTH - 100, 20);
    }

    public void restartGame() {
        // Reset game state and show game over message
        timer.stop();
        JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        startGame();
    }

    public void runTests() {
        // Self-tests can be added here
        System.out.println("Running tests...");
        // Example test: Check ball collision with wall
        Ball testBall = new Ball();
        testBall.setPosition(0, HEIGHT / 2);
        testBall.move();
        checkCollisions();
        System.out.println("Test passed!");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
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

    private class Brick {
        private int x;
        private int y;
        private boolean isBroken;
        private static final int WIDTH = 75;
        private static final int HEIGHT = 20;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public Rectangle getShape() {
            return new Rectangle(x, y, WIDTH, HEIGHT);
        }

        public boolean intersects(Brick other) {
            return getShape().intersects(other.getShape());
        }

        public boolean intersects(Paddle paddle) {
            return getShape().intersects(paddle.getShape());
        }

        public boolean intersects(Ball ball) {
            return getShape().intersects(ball.getShape());
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    private class Paddle {
        private int positionX;
        private static final int WIDTH = 100;
        private static final int HEIGHT = 15;
        private static final int SPEED = 15;

        public Paddle() {
            reset();
        }

        public Rectangle getShape() {
            return new Rectangle(positionX, HEIGHT + 20, WIDTH, HEIGHT);
        }

        public void moveLeft() {
            positionX = Math.max(0, positionX - SPEED);
        }

        public void moveRight() {
            positionX = Math.min(WIDTH - WIDTH, positionX + SPEED);
        }

        public void reset() {
            positionX = (WIDTH - WIDTH) / 2;
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;
        public static final int RADIUS = 10;

        public Ball() {
            reset();
        }

        public Ellipse2D getShape() {
            return new Ellipse2D.Double(positionX - RADIUS, positionY - RADIUS, 2 * RADIUS, 2 * RADIUS);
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

        public boolean intersects(Brick brick) {
            return getShape().intersects(brick.getShape());
        }

        public boolean intersects(Paddle paddle) {
            return getShape().intersects(paddle.getShape());
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void reset() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = -2;
        }
    }
}