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
    private static final int DELAY = 10;

    public BrickBreaker() {
        initializeGame();
    }

    private void initializeGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        createBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        int brickWidth = 75;
        int brickHeight = 20;
        int rows = 5;
        int cols = WIDTH / brickWidth;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                bricks.add(new Brick(col * brickWidth, row * brickHeight + 50));
            }
        }
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
        repaint();
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g2d.setColor(Color.RED);
                g2d.fillRect(brick.positionX, brick.positionY, 75, 20);
            }
        }

        // Draw paddle
        g2d.setColor(Color.BLUE);
        g2d.fillRect(paddle.positionX, paddle.positionY, 100, 10);

        // Draw ball
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(ball.positionX, ball.positionY, 20, 20);

        // Draw score and lives
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Verdana", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 20, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    public void checkCollisions() {
        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - 20) {
            ball.velocityX *= -1;
        }
        if (ball.positionY <= 0) {
            ball.velocityY *= -1;
        }
        if (ball.positionY >= HEIGHT - 20) {
            lives--;
            if (lives > 0) {
                resetBallAndPaddle();
            } else {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                restartGame();
            }
        }

        // Check collision with paddle
        if (ball.positionY >= HEIGHT - 30 && ball.positionY <= HEIGHT - 20 &&
            ball.positionX >= paddle.positionX && ball.positionX <= paddle.positionX + 100) {
            ball.bounce();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionY >= brick.positionY && ball.positionY <= brick.positionY + 20 &&
                ball.positionX >= brick.positionX && ball.positionX <= brick.positionX + 75) {
                brick.breakBrick();
                score += 10;
                ball.bounce();
            }
        }
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        createBricks();
        resetBallAndPaddle();
        timer.start();
    }

    private void resetBallAndPaddle() {
        ball.positionX = WIDTH / 2;
        ball.positionY = HEIGHT / 2;
        paddle.positionX = WIDTH / 2;
    }

    public void runTests() {
        // Placeholder for tests
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }
        if (key == KeyEvent.VK_RIGHT) {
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
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();
    }

    class Brick {
        int positionX;
        int positionY;
        boolean isBroken = false;

        Brick(int x, int y) {
            positionX = x;
            positionY = y;
        }

        void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        int positionX;
        int positionY = HEIGHT - 50;
        private static final int PADDLE_WIDTH = 100;
        private static final int STEP_SIZE = 15;

        Paddle(int x, int y) {
            positionX = x;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= STEP_SIZE;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += STEP_SIZE;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX = 2;
        int velocityY = 2;

        Ball(int x, int y) {
            positionX = x;
            positionY = y;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce() {
            velocityY *= -1;
        }
    }
}