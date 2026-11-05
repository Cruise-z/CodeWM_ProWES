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
    private static final int TIMER_DELAY = 10;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_DIAMETER = 20;
    private static final int BALL_SPEED = 5;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 50) / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;

    private Timer timer;
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker gamePanel = new BrickBreaker();
        frame.add(gamePanel);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);

        gamePanel.startGame();
    }

    public BrickBreaker() {
        setFocusable(true);
        addKeyListener(this);
        setBackground(Color.BLACK);
        initializeBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);
        timer = new Timer(TIMER_DELAY, this);
    }

    private void initializeBricks() {
        bricks = new ArrayList<>();
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 25, i * BRICK_HEIGHT + 50));
            }
        }
    }

    public void startGame() {
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        paddle.update();
        ball.move();
    }

    private void checkCollisions() {
        if (ball.positionY <= 0) {
            ball.velocityY = -ball.velocityY;
        }
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_DIAMETER) {
            ball.velocityX = -ball.velocityX;
        }
        if (ball.positionY >= HEIGHT - BALL_DIAMETER) {
            lives--;
            if (lives == 0) {
                timer.stop();
                restartGame();
            } else {
                resetBall();
            }
        }

        if (ball.intersects(paddle)) {
            ball.bounce();
        }

        bricks.removeIf(brick -> brick.isBroken && brick.intersects(ball));
        if (bricks.isEmpty()) {
            timer.stop();
            restartGame();
        }
    }

    private void resetBall() {
        ball.positionX = WIDTH / 2 - BALL_DIAMETER / 2;
        ball.positionY = HEIGHT / 2 - BALL_DIAMETER / 2;
        ball.velocityX = BALL_SPEED;
        ball.velocityY = -BALL_SPEED;
    }

    private void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Verdana", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 10, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 120, 30);

        g2d.setColor(Color.BLUE);
        bricks.forEach(brick -> g2d.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT));

        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);

        g2d.setColor(Color.YELLOW);
        g2d.fillOval(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER);

        if (lives == 0 || bricks.isEmpty()) {
            g2d.setColor(Color.RED);
            g2d.setFont(new Font("Verdana", Font.BOLD, 48));
            g2d.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        initializeBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);
        timer.restart();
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

    class Brick {
        int positionX;
        int positionY;
        boolean isBroken;

        Brick(int x, int y) {
            positionX = x;
            positionY = y;
            isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
            score += 10;
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
        }

        boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
        }
    }

    class Paddle {
        int positionX;
        int positionY;
        int velocityX;

        Paddle(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = 10;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= velocityX;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += velocityX;
            }
        }

        void update() {
            // Additional logic can be added here if needed
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = BALL_SPEED;
            velocityY = -BALL_SPEED;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce() {
            velocityY = -velocityY;
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }

        boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }
    }
}