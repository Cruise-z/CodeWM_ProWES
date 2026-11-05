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
        bricks = createBricks();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
    }

    private ArrayList<Brick> createBricks() {
        ArrayList<Brick> bricks = new ArrayList<>();
        int rows = 5;
        int cols = 10;
        int brickWidth = 75;
        int brickHeight = 20;
        int padding = 5;
        int offsetX = (WIDTH - (cols * (brickWidth + padding))) / 2;
        int offsetY = 50;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x = offsetX + col * (brickWidth + padding);
                int y = offsetY + row * (brickHeight + padding);
                bricks.add(new Brick(x, y, brickWidth, brickHeight));
            }
        }
        return bricks;
    }

    public void startGame() {
        // Initialize game state
        initializeGame();
        timer.start();
    }

    public void updateGame() {
        ball.move();

        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives <= 0) {
                restartGame();
            } else {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            }
        }

        checkCollisions();
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.WHITE);
        g2d.drawString("Score: " + score, 10, 20);
        g2d.drawString("Lives: " + lives, WIDTH - 100, 20);

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                brick.draw(g2d);
            }
        }

        paddle.draw(g2d);
        ball.draw(g2d);
    }

    public void checkCollisions() {
        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounceY();
            }
        }
    }

    public void restartGame() {
        initializeGame();
        timer.stop();
    }

    public void runTests() {
        // Implement test cases here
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

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public boolean intersects(Ball ball) {
            return new Rectangle(x, y, width, height).intersects(ball.getBounds());
        }

        public void draw(Graphics2D g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, width, height);
        }
    }

    class Paddle {
        private int x;
        private int y;
        private int width;
        private int height;
        private int speed;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
            this.width = 100;
            this.height = 10;
            this.speed = 10;
        }

        public void moveLeft() {
            if (x - speed > 0) {
                x -= speed;
            }
        }

        public void moveRight() {
            if (x + width + speed < WIDTH) {
                x += speed;
            }
        }

        public void draw(Graphics2D g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, y, width, height);
        }
    }

    class Ball {
        private int x;
        private int y;
        private int radius;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
            this.radius = 10;
            this.velocityX = 2;
            this.velocityY = -2;
        }

        public void move() {
            x += velocityX;
            y += velocityY;

            if (x - radius < 0 || x + radius > WIDTH) {
                velocityX = -velocityX;
            }

            if (y - radius < 0) {
                velocityY = -velocityY;
            }
        }

        public void bounceY() {
            velocityY = -velocityY;
        }

        public void resetPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public Rectangle getBounds() {
            return new Rectangle(x - radius, y - radius, 2 * radius, 2 * radius);
        }

        public void draw(Graphics2D g) {
            g.setColor(Color.RED);
            g.fillOval(x - radius, y - radius, 2 * radius, 2 * radius);
        }
    }
}