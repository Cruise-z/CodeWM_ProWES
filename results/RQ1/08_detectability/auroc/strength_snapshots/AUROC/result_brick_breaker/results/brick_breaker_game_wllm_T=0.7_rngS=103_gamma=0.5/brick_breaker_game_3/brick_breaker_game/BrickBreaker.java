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
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 40);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        // Initialize bricks
        int brickWidth = 75;
        int brickHeight = 20;
        int rows = 5;
        int cols = WIDTH / brickWidth;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x = col * brickWidth;
                int y = row * brickHeight + 50;
                bricks.add(new Brick(x, y, brickWidth, brickHeight));
            }
        }
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        ball.move();

        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives == 0) {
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
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 20, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 120, 30);

        paddle.draw(g2d);
        ball.draw(g2d);

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                brick.draw(g2d);
            }
        }

        if (lives == 0) {
            g2d.setColor(Color.RED);
            g2d.setFont(new Font("Arial", Font.BOLD, 48));
            g2d.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        }
    }

    public void checkCollisions() {
        if (ball.intersects(paddle)) {
            ball.bounce(paddle);
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounce(brick);
                score += 10;
            }
        }
    }

    public void restartGame() {
        initializeGame();
        lives = 3;
        score = 0;
    }

    public void runTests() {
        // Placeholder for running tests
        System.out.println("Running tests...");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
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

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.BLUE);
            g2d.fillRect(x, y, width, height);
        }

        public boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
        }
    }

    class Paddle {
        private int positionX;
        private int positionY;
        private int width;
        private int height;
        private int speed;

        public Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.width = 100;
            this.height = 10;
            this.speed = 10;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= speed;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - width) {
                positionX += speed;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, width, height);
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.GREEN);
            g2d.fillRect(positionX, positionY, width, height);
        }
    }

    class Ball {
        private int positionX;
        private int positionY;
        private int diameter;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.diameter = 20;
            this.velocityX = 2;
            this.velocityY = 2;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;

            if (positionX <= 0 || positionX >= WIDTH - diameter) {
                velocityX = -velocityX;
            }
            if (positionY <= 0) {
                velocityY = -velocityY;
            }
        }

        public void bounce(Paddle paddle) {
            if (getBounds().intersects(paddle.getBounds())) {
                velocityY = -velocityY;
            }
        }

        public void bounce(Brick brick) {
            if (getBounds().intersects(brick.getBounds())) {
                velocityY = -velocityY;
            }
        }

        public void resetPosition(int x, int y) {
            positionX = x;
            positionY = y;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, diameter, diameter);
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.RED);
            g2d.fillOval(positionX, positionY, diameter, diameter);
        }
    }
}