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
    private static final int BALL_SPEED = 5;
    private static final int PADDLE_SPEED = 10;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 100) / BRICK_COLUMNS;
    private static final int BRICK_HEIGHT = 20;
    private static final int TIMER_DELAY = 10;

    private int score = 0;
    private int lives = 3;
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
        timer = new Timer(TIMER_DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        bricks = new ArrayList<>();
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLUMNS; j++) {
                bricks.add(new Brick(50 + j * BRICK_WIDTH, 50 + i * BRICK_HEIGHT));
            }
        }
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
    }

    public void startGame() {
        initializeGame();
        repaint();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLUE);
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g2d.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);

        g2d.setColor(Color.YELLOW);
        g2d.fillOval(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER);

        g2d.setColor(Color.WHITE);
        g2d.drawString("Score: " + score, 10, 20);
        g2d.drawString("Lives: " + lives, 10, 40);

        if (lives == 0) {
            g2d.drawString("Game Over! Press R to restart.", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        } else if (bricks.stream().noneMatch(brick -> !brick.isBroken)) {
            g2d.drawString("You Win! Press R to restart.", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    public void checkCollisions() {
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_DIAMETER) {
            ball.velocityX = -ball.velocityX;
        }
        if (ball.positionY <= 0) {
            ball.velocityY = -ball.velocityY;
        }
        if (ball.positionY >= HEIGHT - BALL_DIAMETER) {
            lives--;
            restartGame();
        }

        if (new Rectangle(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER).intersects(
                new Rectangle(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT))) {
            ball.bounce();
        }

        bricks.removeIf(brick -> {
            if (brick.isBroken) return false;
            if (new Rectangle(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER).intersects(
                    new Rectangle(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT))) {
                ball.bounce();
                brick.breakBrick();
                score += 10;
                return true;
            }
            return false;
        });
    }

    public void restartGame() {
        if (lives > 0) {
            ball = new Ball(WIDTH / 2, HEIGHT / 2);
            paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
            timer.restart();
        }
    }

    public void runTests() {
        // Placeholder for self-testing logic
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        } else if (e.getKeyCode() == KeyEvent.VK_R && (lives == 0 || bricks.stream().allMatch(brick -> brick.isBroken))) {
            startGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    class Brick {
        int positionX;
        int positionY;
        boolean isBroken;

        Brick(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.isBroken = false;
        }

        void breakBrick() {
            this.isBroken = true;
        }
    }

    class Paddle {
        int positionX;
        int positionY;

        Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= PADDLE_SPEED;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += PADDLE_SPEED;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = BALL_SPEED;
            this.velocityY = -BALL_SPEED;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce() {
            velocityY = -velocityY;
        }
    }
}