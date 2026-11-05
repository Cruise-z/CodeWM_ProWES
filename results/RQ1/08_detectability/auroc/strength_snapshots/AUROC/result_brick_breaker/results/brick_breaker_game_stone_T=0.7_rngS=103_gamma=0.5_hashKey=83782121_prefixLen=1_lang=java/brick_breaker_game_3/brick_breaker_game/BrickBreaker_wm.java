package com.example;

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
    private static final int DELAY = 10;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        // Initialize bricks
        int brickWidth = 75;
        int brickHeight = 20;
        int rows = 5;
        int cols = WIDTH / brickWidth;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                bricks.add(new Brick(j * brickWidth, i * brickHeight));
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
            if (!brick.isBroken) {
                g.setColor(Color.RED);
                g.fillRect(brick.x, brick.y, 75, 20);
            }
        }

        // Draw paddle
        g.setColor(Color.BLUE);
        g.fillRect(paddle.positionX, HEIGHT - 50, 100, 10);

        // Draw ball
        g.setColor(Color.GREEN);
        g.fillOval(ball.positionX, ball.positionY, 15, 15);

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Score: " + score, 10, 20);

        // Draw lives
        g.drawString("Lives: " + lives, WIDTH - 100, 20);

        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Game Over", WIDTH / 2 - 75, HEIGHT / 2);
            timer.stop();
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("You Win!", WIDTH / 2 - 50, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - 15) {
            ball.velocityX = -ball.velocityX;
        }
        if (ball.positionY <= 0) {
            ball.velocityY = -ball.velocityY;
        }
        if (ball.positionY >= HEIGHT - 15) {
            lives--;
            if (lives > 0) {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            } else {
                restartGame();
            }
        }

        // Check collision with paddle
        if (ball.positionY + 15 >= HEIGHT - 50 && ball.positionY + 15 <= HEIGHT - 40 &&
                ball.positionX + 7.5 >= paddle.positionX && ball.positionX + 7.5 <= paddle.positionX + 100) {
            ball.bounce();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken &&
                    ball.positionX + 7.5 >= brick.x && ball.positionX + 7.5 <= brick.x + 75 &&
                    ball.positionY + 15 >= brick.y && ball.positionY + 15 <= brick.y + 20) {
                brick.breakBrick();
                ball.bounce();
                score += 10;
            }
        }
    }

    private void restartGame() {
        initializeGame();
        repaint();
    }

    private void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
        // Add test cases here
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.add(game);
        frame.setVisible(true);

        game.runTests();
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
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    private class Brick {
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

    private class Paddle {
        int positionX;
        private static final int WIDTH = 100;
        private static final int MOVE_INCREMENT = 15;

        Paddle(int x, int y) {
            this.positionX = x;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= MOVE_INCREMENT;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - WIDTH) {
                positionX += MOVE_INCREMENT;
            }
        }
    }

    private class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;
        private static final int MOVE_INCREMENT = 5;

        Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = MOVE_INCREMENT;
            this.velocityY = -MOVE_INCREMENT;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce() {
            velocityY = -velocityY;
        }

        void resetPosition(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = MOVE_INCREMENT;
            velocityY = -MOVE_INCREMENT;
        }
    }
}