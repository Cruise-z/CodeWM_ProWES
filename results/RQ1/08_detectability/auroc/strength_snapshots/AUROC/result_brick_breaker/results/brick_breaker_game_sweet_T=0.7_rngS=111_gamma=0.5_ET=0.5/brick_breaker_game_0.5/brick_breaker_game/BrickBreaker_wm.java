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
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 20) / BRICK_COLUMNS;
    private static final int BRICK_HEIGHT = 20;
    private static final int DELAY = 10;

    private Timer timer;
    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker gamePanel = new BrickBreaker();
        frame.add(gamePanel);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        gamePanel.startGame();
    }

    public BrickBreaker() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        initGame();
    }

    private void initGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 20);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH + 10, row * BRICK_HEIGHT + 50));
            }
        }

        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void startGame() {
        initGame();
        repaint();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
        if (lives == 0) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
            restartGame();
        } else if (bricks.isEmpty()) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "Congratulations! You Won! Your Score: " + score, "Victory", JOptionPane.YES_NO_OPTION);
            restartGame();
        }
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g2d.setColor(Color.RED);
                g2d.fillRect(brick.x, brick.y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.positionX, HEIGHT - PADDLE_HEIGHT - 20, PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

        // Draw score and lives
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 20, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 100, 30);

        Toolkit.getDefaultToolkit().sync();
    }

    public void checkCollisions() {
        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_SIZE) {
            ball.velocityX = -ball.velocityX;
        }
        if (ball.positionY <= 0) {
            ball.velocityY = -ball.velocityY;
        }
        if (ball.positionY >= HEIGHT - BALL_SIZE) {
            lives--;
            ball.resetPosition();
        }

        // Check collision with paddle
        if (ball.positionY + BALL_SIZE >= HEIGHT - PADDLE_HEIGHT - 20 &&
            ball.positionX + BALL_SIZE >= paddle.positionX &&
            ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.velocityY = -ball.velocityY;
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionX + BALL_SIZE > brick.x &&
                ball.positionX < brick.x + BRICK_WIDTH &&
                ball.positionY + BALL_SIZE > brick.y &&
                ball.positionY < brick.y + BRICK_HEIGHT) {
                brick.breakBrick();
                ball.bounce();
                score += 10;
            }
        }

        // Remove broken bricks
        bricks.removeIf(brick -> brick.isBroken);
    }

    public void restartGame() {
        initGame();
        repaint();
    }

    public void runTests() {
        // Placeholder for self-testing logic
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

    class Brick {
        int x;
        int y;
        boolean isBroken;

        Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        int positionX;

        Paddle(int positionX) {
            this.positionX = positionX;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 10;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = 2;
            this.velocityY = -2;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce() {
            velocityY = -velocityY;
        }

        void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = -2;
        }
    }
}