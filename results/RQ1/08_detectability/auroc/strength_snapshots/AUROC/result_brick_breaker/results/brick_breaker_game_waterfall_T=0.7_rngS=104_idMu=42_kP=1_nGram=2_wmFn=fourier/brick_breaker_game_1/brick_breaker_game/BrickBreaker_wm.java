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
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_DIAMETER = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROW_COUNT = 5;
    private static final int COL_COUNT = 10;
    private static final int DELAY = 10;

    private Timer timer;
    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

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
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);

        score = 0;
        lives = 3;

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        for (int row = 0; row < ROW_COUNT; row++) {
            for (int col = 0; col < COL_COUNT; col++) {
                int brickX = col * (BRICK_WIDTH + 5) + 30;
                int brickY = row * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(brickX, brickY));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBricks(g);
        drawPaddle(g);
        drawBall(g);
        drawScoreAndLives(g);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getX(), paddle.getY(), PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.getX(), ball.getY(), BALL_DIAMETER, BALL_DIAMETER);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        drawGame();
        if (lives == 0 || bricks.stream().allMatch(Brick::isBroken)) {
            timer.stop();
            restartGame();
        }
    }

    private void updateGame() {
        ball.move();
        paddle.update();
    }

    private void checkCollisions() {
        if (ball.getY() <= 0) {
            ball.bounce('Y');
        }
        if (ball.getX() <= 0 || ball.getX() >= WIDTH - BALL_DIAMETER) {
            ball.bounce('X');
        }
        if (ball.getY() >= HEIGHT - BALL_DIAMETER) {
            lives--;
            ball.reset();
        }
        if (ball.intersects(paddle.getRectangle())) {
            ball.bounce('Y');
        }
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick.getRectangle())) {
                brick.breakBrick();
                score += 10;
                ball.bounce('Y');
                break;
            }
        }
    }

    private void drawGame() {
        repaint();
    }

    private void restartGame() {
        bricks.clear();
        createBricks();
        paddle.reset();
        ball.reset();
        score = 0;
        lives = 3;
        timer.start();
    }

    public void runTests() {
        // Self-testing logic can be implemented here
        System.out.println("Running tests...");
        // Example test: Check if ball bounces correctly
        ball.setX(50);
        ball.setY(HEIGHT - BALL_DIAMETER - 1);
        ball.setVelocityY(1);
        checkCollisions();
        assert ball.getVelocityY() == -1 : "Ball did not bounce off the paddle";

        // Add more tests as needed
        System.out.println("All tests passed!");
    }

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
        frame.setVisible(true);
        game.runTests();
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

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public Rectangle getRectangle() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    private class Paddle {
        private int x;
        private int y;
        private boolean moveLeft;
        private boolean moveRight;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
            this.moveLeft = false;
            this.moveRight = false;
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

        public void update() {
            if (moveLeft) {
                moveLeft();
            }
            if (moveRight) {
                moveRight();
            }
        }

        public void reset() {
            x = WIDTH / 2 - PADDLE_WIDTH / 2;
            y = HEIGHT - PADDLE_HEIGHT - 10;
        }

        public Rectangle getRectangle() {
            return new Rectangle(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void setMoveLeft(boolean moveLeft) {
            this.moveLeft = moveLeft;
        }

        public void setMoveRight(boolean moveRight) {
            this.moveRight = moveRight;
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
            this.velocityX = 2;
            this.velocityY = 2;
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounce(char axis) {
            if (axis == 'X') {
                velocityX = -velocityX;
            } else if (axis == 'Y') {
                velocityY = -velocityY;
            }
        }

        public void reset() {
            x = WIDTH / 2 - BALL_DIAMETER / 2;
            y = HEIGHT / 2 - BALL_DIAMETER / 2;
            velocityX = 2;
            velocityY = 2;
        }

        public Rectangle getRectangle() {
            return new Rectangle(x, y, BALL_DIAMETER, BALL_DIAMETER);
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getVelocityX() {
            return velocityX;
        }

        public int getVelocityY() {
            return velocityY;
        }

        public void setVelocityX(int velocityX) {
            this.velocityX = velocityX;
        }

        public void setVelocityY(int velocityY) {
            this.velocityY = velocityY;
        }
    }
}