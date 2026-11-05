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
        int rows = 5;
        int cols = 10;
        int brickWidth = WIDTH / cols;
        int brickHeight = 20;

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
        drawScore(g);
        drawLives(g);
        drawPaddle(g);
        drawBall(g);
        drawBricks(g);

        if (lives == 0) {
            gameOver(g);
        } else if (bricks.isEmpty()) {
            winGame(g);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Serif", Font.BOLD, 24));
        g.drawString("Score: " + score, 20, 30);
    }

    private void drawLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Serif", Font.BOLD, 24));
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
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
                g.fillRect(brick.positionX, brick.positionY, 75, 20);
            }
        }
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Serif", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    private void winGame(Graphics g) {
        g.setColor(Color.GREEN);
        g.setFont(new Font("Serif", Font.BOLD, 48));
        g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - 20) {
            ball.velocityX = -ball.velocityX;
        }
        if (ball.positionY <= 0) {
            ball.velocityY = -ball.velocityY;
        }
        if (ball.positionY >= HEIGHT - 20) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
        }

        if (ball.positionY >= paddle.positionY - 20 &&
            ball.positionY <= paddle.positionY &&
            ball.positionX >= paddle.positionX &&
            ball.positionX <= paddle.positionX + 100) {
            ball.bounce();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionX + 20 >= brick.positionX &&
                ball.positionX <= brick.positionX + 75 &&
                ball.positionY + 20 >= brick.positionY &&
                ball.positionY <= brick.positionY + 20) {
                brick.breakBrick();
                ball.bounce();
                score += 10;
            }
        }
    }

    private void restartGame() {
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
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
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
        int speed = 20;

        Paddle(int x, int y) {
            this.positionX = x;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= speed;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - 100) {
                positionX += speed;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX = 2;
        int velocityY = 2;

        Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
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