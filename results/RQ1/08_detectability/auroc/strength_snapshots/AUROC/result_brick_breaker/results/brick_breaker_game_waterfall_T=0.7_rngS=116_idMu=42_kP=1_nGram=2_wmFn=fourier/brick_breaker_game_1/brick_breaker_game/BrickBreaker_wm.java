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
        initialize();
    }

    private void initialize() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle(WIDTH / 2 - 50, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2 - 10);
        createBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        int rows = 5;
        int cols = 10;
        int brickWidth = WIDTH / cols;
        int brickHeight = 20;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                bricks.add(new Brick(j * brickWidth, i * brickHeight + 50, brickWidth, brickHeight));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        drawPaddle(g);
        drawBall(g);
        drawBricks(g);
        drawScoreAndLives(g);
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, HEIGHT - 50, 100, 10);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.positionX, ball.positionY, 20, 20);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.RED);
                g.fillRect(brick.x, brick.y, brick.width, brick.height);
            }
        }
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
        if (ball.positionY >= HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                resetBall();
            }
        }
    }

    private void resetBall() {
        ball.positionX = WIDTH / 2;
        ball.positionY = HEIGHT / 2 - 10;
        ball.velocityX = 2;
        ball.velocityY = -2;
    }

    private void checkCollisions() {
        checkPaddleCollision();
        checkBrickCollision();
    }

    private void checkPaddleCollision() {
        if (ball.positionY + 20 >= HEIGHT - 50 && ball.positionY + 20 <= HEIGHT - 40 &&
                ball.positionX + 10 >= paddle.positionX && ball.positionX + 10 <= paddle.positionX + 100) {
            ball.bounce('y');
        }
    }

    private void checkBrickCollision() {
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionX + 10 >= brick.x && ball.positionX + 10 <= brick.x + brick.width &&
                    ball.positionY + 20 >= brick.y && ball.positionY + 20 <= brick.y + brick.height) {
                brick.breakBrick();
                ball.bounce('y');
                score += 10;
                if (bricks.stream().noneMatch(b -> !b.isBroken)) {
                    createBricks();
                }
            }
        }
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

    private void restartGame() {
        score = 0;
        lives = 3;
        createBricks();
        resetBall();
    }

    public void startGame() {
        JFrame frame = new JFrame("Brick Breaker Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BrickBreaker game = new BrickBreaker();
            game.startGame();
        });
    }

    private class Brick {
        int x;
        int y;
        int width;
        int height;
        boolean isBroken;

        public Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        public void breakBrick() {
            this.isBroken = true;
        }
    }

    private class Paddle {
        int positionX;
        private static final int SPEED = 10;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= SPEED;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - 100) {
                positionX += SPEED;
            }
        }
    }

    private class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = 2;
            this.velocityY = -2;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;

            if (positionX <= 0 || positionX >= WIDTH - 20) {
                velocityX = -velocityX;
            }
            if (positionY <= 0) {
                velocityY = -velocityY;
            }
        }

        public void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            } else if (axis == 'y') {
                velocityY = -velocityY;
            }
        }
    }
}