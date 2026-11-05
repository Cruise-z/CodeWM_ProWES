package com.example.games;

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
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks = new ArrayList<>();
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        createBricks();
    }

    private void createBricks() {
        bricks.clear();
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                bricks.add(new Brick(j * (BRICK_WIDTH + 5) + 30, i * (BRICK_HEIGHT + 5) + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g.setColor(Color.BLUE);
        g.fillRect(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g.setColor(Color.GREEN);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_SIZE, BALL_SIZE);

        // Draw score and lives
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    public void startGame() {
        // Initialize game components
        initializeGame();
        // Start the game loop
        timer.start();
    }

    public void updateGame() {
        // Update ball position
        ball.move();

        // Check for collisions
        checkCollisions();

        // Check for win/lose conditions
        if (bricks.stream().allMatch(Brick::isBroken)) {
            JOptionPane.showMessageDialog(this, "You Win!", "Congratulations", JOptionPane.INFORMATION_MESSAGE);
            restartGame();
        } else if (lives <= 0) {
            JOptionPane.showMessageDialog(this, "Game Over!", "Try Again", JOptionPane.ERROR_MESSAGE);
            restartGame();
        }
    }

    public void checkCollisions() {
        // Check collision with walls
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - BALL_SIZE) {
            ball.bounceHorizontal();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceVertical();
        }
        if (ball.getPositionY() >= HEIGHT - BALL_SIZE) {
            lives--;
            ball.resetPosition(WIDTH / 2, HEIGHT / 2);
        }

        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceVertical();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounceVertical();
                break;
            }
        }
    }

    public void restartGame() {
        initializeGame();
        score = 0;
        lives = 3;
    }

    public void runTests() {
        // Implement self-tests here
        System.out.println("Running tests...");
        // Example test: Check initial number of bricks
        assert bricks.size() == ROWS * COLS : "Initial number of bricks is incorrect";
        System.out.println("All tests passed.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                paddle.moveLeft();
                break;
            case KeyEvent.VK_RIGHT:
                paddle.moveRight();
                break;
            default:
                break;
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
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Run tests
        game.runTests();
    }

    class Brick {
        private int x;
        private int y;
        private boolean isBroken = false;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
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
        private int positionY = HEIGHT - 50;
        private static final int MOVE_DISTANCE = 20;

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

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= MOVE_DISTANCE;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += MOVE_DISTANCE;
            }
        }
    }

    class Ball {
        private int positionX;
        private int positionY;
        private int velocityX = 2;
        private int velocityY = 2;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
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

        public void resetPosition(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = 2;
            velocityY = 2;
        }

        public boolean intersects(Rectangle rect) {
            return rect.intersects(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }

        public boolean intersects(Brick brick) {
            return intersects(new Rectangle(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT));
        }
    }
}