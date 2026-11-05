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
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;
    private static final int DELAY = 10;

    private Timer timer;
    private boolean play = false;
    private int score = 0;
    private int lives = 3;
    private Paddle paddle;
    private Ball ball;
    private ArrayList<Brick> bricks;

    public BrickBreaker() {
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(DELAY, this);
        initializeGame();
    }

    private void initializeGame() {
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);
        bricks = new ArrayList<>();
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 30, i * BRICK_HEIGHT + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("serif", Font.BOLD, 40));
            g.drawString("Game Over, Scores: " + score, 190, 300);

            g.setFont(new Font("serif", Font.BOLD, 20));
            g.drawString("Press Enter to Restart", 230, 350);
        }
    }

    private void drawGame(Graphics g) {
        if (play) {
            // Draw bricks
            for (Brick brick : bricks) {
                if (!brick.isBroken()) {
                    brick.draw(g);
                }
            }

            // Draw paddle
            paddle.draw(g);

            // Draw ball
            ball.draw(g);

            // Draw scores
            g.setColor(Color.BLACK);
            g.setFont(new Font("serif", Font.BOLD, 25));
            g.drawString("" + score, 590, 30);

            // Draw lives
            g.setColor(Color.BLACK);
            g.setFont(new Font("serif", Font.BOLD, 25));
            g.drawString("Lives: " + lives, 5, 30);
        }
    }

    private void updateGame() {
        if (play) {
            ball.move();
            checkCollisions();
            repaint();
        }
    }

    private void checkCollisions() {
        // Check collision with bottom wall
        if (ball.positionY >= HEIGHT - BALL_DIAMETER) {
            lives--;
            if (lives <= 0) {
                play = false;
            } else {
                ball.resetPosition();
                paddle.resetPosition();
            }
        }

        // Check collision with top wall
        if (ball.positionY <= 0) {
            ball.reverseVerticalDirection();
        }

        // Check collision with left and right walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_DIAMETER) {
            ball.reverseHorizontalDirection();
        }

        // Check collision with paddle
        if (new Rectangle(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER)
                .intersects(new Rectangle(paddle.positionX, HEIGHT - PADDLE_HEIGHT, PADDLE_WIDTH, PADDLE_HEIGHT))) {
            ball.reverseVerticalDirection();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                if (new Rectangle(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER)
                        .intersects(brick.getBounds())) {
                    ball.reverseVerticalDirection();
                    brick.breakBrick();
                    score += 5;
                }
            }
        }
    }

    private void restartGame() {
        initializeGame();
        play = true;
        score = 0;
        lives = 3;
        repaint();
    }

    public void runTests() {
        // Placeholder for running tests
        System.out.println("Running tests...");
        // Add test cases here
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            if (paddle.positionX >= WIDTH - PADDLE_WIDTH) {
                paddle.positionX = WIDTH - PADDLE_WIDTH;
            } else {
                moveRight();
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            if (paddle.positionX < 0) {
                paddle.positionX = 0;
            } else {
                moveLeft();
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!play) {
                play = true;
                ball.resetPosition();
                paddle.resetPosition();
                timer.start();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    public void moveLeft() {
        paddle.moveLeft();
    }

    public void moveRight() {
        paddle.moveRight();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        BrickBreaker game = new BrickBreaker();

        frame.setBounds(10, 10, WIDTH, HEIGHT);
        frame.setTitle("Brick Breaker");
        frame.setResizable(false);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(game);
        game.timer.start();
    }

    private class Brick {
        private int positionX;
        private int positionY;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.isBroken = false;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
            g.setColor(Color.GRAY);
            g.setStroke(new BasicStroke(3));
            ((Graphics2D) g).drawRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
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

        public Paddle(int x, int y) {
            this.positionX = x;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, HEIGHT - PADDLE_HEIGHT, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void moveLeft() {
            positionX -= 20;
        }

        public void moveRight() {
            positionX += 20;
        }

        public void resetPosition() {
            positionX = WIDTH / 2 - PADDLE_WIDTH / 2;
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX = -2;
        private int velocityY = -4;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void reverseHorizontalDirection() {
            velocityX *= -1;
        }

        public void reverseVerticalDirection() {
            velocityY *= -1;
        }

        public void resetPosition() {
            positionX = WIDTH / 2 - BALL_DIAMETER / 2;
            positionY = HEIGHT / 2 - BALL_DIAMETER / 2;
        }
    }
}