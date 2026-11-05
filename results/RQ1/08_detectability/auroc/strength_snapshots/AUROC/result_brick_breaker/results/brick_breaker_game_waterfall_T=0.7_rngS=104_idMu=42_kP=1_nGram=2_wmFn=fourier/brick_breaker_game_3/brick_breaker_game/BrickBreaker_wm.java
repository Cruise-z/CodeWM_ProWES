package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks = new ArrayList<>();
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROW_COUNT = 5;
    private static final int COLUMN_COUNT = 10;
    private static final int DELAY = 10;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        addKeyListener(this);
        setFocusable(true);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);

        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int i = 0; i < ROW_COUNT; i++) {
            for (int j = 0; j < COLUMN_COUNT; j++) {
                bricks.add(new Brick(j * (BRICK_WIDTH + 5), i * (BRICK_HEIGHT + 5)));
            }
        }

        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void startGame() {
        // Reset game state and start the timer
        initGame();
    }

    public void updateGame() {
        // Update game objects
        ball.move();

        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            }
        }
    }

    public void drawGame() {
        // Draw game objects
        Graphics g = this.getGraphics();
        if (g != null) {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, WIDTH, HEIGHT);

            g.setColor(Color.BLUE);
            g.fillRect(paddle.positionX, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);

            g.setColor(Color.GREEN);
            g.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

            g.setColor(Color.RED);
            for (Brick brick : bricks) {
                if (!brick.isBroken) {
                    g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
                }
            }

            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, 10, 20);
            g.drawString("Lives: " + lives, WIDTH - 60, 20);

            g.dispose();
        }
    }

    public void checkCollisions() {
        // Check for collisions between ball and paddle, walls, and bricks
        if (ball.positionY + ball.velocityY < 0 || ball.positionY + ball.velocityY + BALL_SIZE > HEIGHT) {
            ball.bounce('y');
        }
        if (ball.positionX + ball.velocityX < 0 || ball.positionX + ball.velocityX + BALL_SIZE > WIDTH) {
            ball.bounce('x');
        }
        if (ball.intersects(paddle)) {
            ball.bounce('y');
        }
        for (Brick brick : bricks) {
            if (!brick.isBroken && brick.intersects(ball)) {
                brick.breakBrick();
                ball.bounce('y');
                score += 10;
            }
        }
    }

    public void restartGame() {
        // Reset game to initial state
        score = 0;
        lives = 3;
        bricks.clear();
        initGame();
    }

    public void runTests() {
        // Self-tests for the game components
        System.out.println("Running tests...");

        // Test Paddle movement
        paddle.moveLeft();
        assert paddle.positionX == (WIDTH - PADDLE_WIDTH) / 2 - 10 : "Paddle moveLeft test failed";
        paddle.moveRight();
        assert paddle.positionX == (WIDTH - PADDLE_WIDTH) / 2 : "Paddle moveRight test failed";

        // Test Ball movement and bounce
        ball.velocityX = 2;
        ball.velocityY = 2;
        ball.move();
        assert ball.positionX == WIDTH / 2 + 2 : "Ball move X test failed";
        assert ball.positionY == HEIGHT / 2 + 2 : "Ball move Y test failed";
        ball.bounce('x');
        assert ball.velocityX == -2 : "Ball bounce X test failed";
        ball.bounce('y');
        assert ball.velocityY == -2 : "Ball bounce Y test failed";

        // Test Brick break
        Brick testBrick = new Brick(100, 100);
        assert !testBrick.isBroken : "Brick initial state test failed";
        testBrick.breakBrick();
        assert testBrick.isBroken : "Brick break test failed";

        System.out.println("All tests passed!");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Game loop
        updateGame();
        checkCollisions();
        drawGame();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        // Handle paddle movement based on arrow keys
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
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
            this.isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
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
        private int velocityX = 10;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        public void moveLeft() {
            positionX = Math.max(positionX - velocityX, 0);
        }

        public void moveRight() {
            positionX = Math.min(positionX + velocityX, WIDTH - PADDLE_WIDTH);
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX = 2;
        private int velocityY = 2;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            } else if (axis == 'y') {
                velocityY = -velocityY;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }

        public boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.getBounds());
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }

        public void resetPosition(int x, int y) {
            positionX = x;
            positionY = y;
        }
    }
}