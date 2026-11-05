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
    private static final int BALL_DIAMETER = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;
    private static final int DELAY = 10;

    private Timer timer;
    private boolean play = false;
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public BrickBreaker() {
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(DELAY, this);
        initializeGame();
    }

    private void initializeGame() {
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);

        int brickXOffset = (WIDTH - (COLS * BRICK_WIDTH)) / 2;
        int brickYOffset = 50;
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                bricks.add(new Brick(brickXOffset + col * BRICK_WIDTH, brickYOffset + row * BRICK_HEIGHT));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        g.setColor(Color.BLUE);
        paddle.draw(g);

        g.setColor(Color.RED);
        ball.draw(g);

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                brick.draw(g);
            }
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("serif", Font.BOLD, 25));
        g.drawString("Score: " + score, 50, 30);
        g.drawString("Lives: " + lives, 700, 30);

        if (!play) {
            if (lives == 0) {
                g.setColor(Color.RED);
                g.setFont(new Font("serif", Font.BOLD, 40));
                g.drawString("Game Over, Score: " + score, 190, 300);

                g.setFont(new Font("serif", Font.BOLD, 20));
                g.drawString("Press Enter to Restart", 230, 350);
            } else {
                g.setColor(Color.GREEN);
                g.setFont(new Font("serif", Font.BOLD, 40));
                g.drawString("Paused", 310, 300);

                g.setFont(new Font("serif", Font.BOLD, 20));
                g.drawString("Press Enter to Resume", 230, 350);
            }
        }

        g.dispose();
    }

    private void updateGame() {
        if (play) {
            ball.move();
            checkCollisions();
        }
    }

    private void checkCollisions() {
        // Check collision with walls
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - BALL_DIAMETER) {
            ball.bounceX();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceY();
        }
        if (ball.getPositionY() >= HEIGHT - BALL_DIAMETER) {
            lives--;
            if (lives > 0) {
                play = false;
                ball.resetPosition();
                paddle.resetPosition();
            } else {
                restartGame();
            }
        }

        // Check collision with paddle
        if (new Rectangle(ball.getPositionX(), ball.getPositionY(), BALL_DIAMETER, BALL_DIAMETER)
                .intersects(new Rectangle(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT))) {
            ball.bounceY();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken() && new Rectangle(ball.getPositionX(), ball.getPositionY(), BALL_DIAMETER, BALL_DIAMETER)
                    .intersects(new Rectangle(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT))) {
                brick.breakBrick();
                ball.bounceY();
                score += 5;
            }
        }
    }

    private void restartGame() {
        score = 0;
        lives = 3;
        bricks.clear();
        initializeGame();
        repaint();
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
        // Add test cases here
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
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            if (play) {
                paddle.moveRight();
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            if (play) {
                paddle.moveLeft();
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!play) {
                play = true;
                ball.setVelocityX(-1);
                ball.setVelocityY(-2);
                timer.start();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    public void startGame() {
        JFrame frame = new JFrame();
        frame.setBounds(10, 10, WIDTH, HEIGHT);
        frame.setTitle("Brick Breaker");
        frame.setResizable(false);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
    }

    public static void main(String[] args) {
        new BrickBreaker().startGame();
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
            g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    private class Paddle {
        private int positionX;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        public void draw(Graphics g) {
            g.fillRect(positionX, HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 20;
            }
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 20;
            }
        }

        public int getPositionX() {
            return positionX;
        }

        public void resetPosition() {
            positionX = WIDTH / 2 - PADDLE_WIDTH / 2;
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = -1;
            this.velocityY = -2;
        }

        public void draw(Graphics g) {
            g.fillOval(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceX() {
            velocityX = -velocityX;
        }

        public void bounceY() {
            velocityY = -velocityY;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void resetPosition() {
            positionX = WIDTH / 2 - BALL_DIAMETER / 2;
            positionY = HEIGHT / 2 - BALL_DIAMETER / 2;
        }

        public void setVelocityX(int velocityX) {
            this.velocityX = velocityX;
        }

        public void setVelocityY(int velocityY) {
            this.velocityY = velocityY;
        }
    }
}