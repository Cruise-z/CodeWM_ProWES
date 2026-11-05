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
    private static final int BALL_SIZE = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 20) / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private boolean isGameOver;

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        isGameOver = false;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 40);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH + 10, row * BRICK_HEIGHT + 40));
            }
        }
    }

    public void startGame() {
        initializeGame();
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
        if (lives <= 0 || bricks.isEmpty()) {
            isGameOver = true;
            timer.stop();
        }
    }

    public void drawGame(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }

        paddle.draw(g);
        ball.draw(g);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);

        if (isGameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        }
    }

    public void checkCollisions() {
        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_SIZE) {
            ball.bounceHorizontal();
        }
        if (ball.positionY <= 0) {
            ball.bounceVertical();
        } else if (ball.positionY >= HEIGHT - BALL_SIZE) {
            lives--;
            ball.resetPosition();
        }

        // Check collision with paddle
        if (ball.positionY >= HEIGHT - BALL_SIZE - PADDLE_HEIGHT &&
            ball.positionX + BALL_SIZE > paddle.positionX &&
            ball.positionX < paddle.positionX + PADDLE_WIDTH) {
            ball.bounceVertical();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounceVertical();
                break;
            }
        }
    }

    public void restartGame() {
        initializeGame();
        timer.start();
    }

    public void runTests() {
        // Placeholder for tests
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
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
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
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    class Brick {
        int x;
        int y;
        boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public void breakBrick() {
            isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    class Paddle {
        int positionX;
        int velocity;

        public Paddle(int x, int y) {
            this.positionX = x;
            this.velocity = 20;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(positionX, HEIGHT - PADDLE_HEIGHT, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= velocity;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += velocity;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 2;
            this.velocityY = 2;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceHorizontal() {
            velocityX *= -1;
        }

        public void bounceVertical() {
            velocityY *= -1;
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = 2;
        }

        public boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }
    }
}