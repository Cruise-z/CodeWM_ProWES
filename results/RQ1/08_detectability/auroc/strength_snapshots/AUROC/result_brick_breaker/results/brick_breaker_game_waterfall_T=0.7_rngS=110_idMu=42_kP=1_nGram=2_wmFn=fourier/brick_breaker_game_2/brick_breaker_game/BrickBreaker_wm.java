package com.example.games;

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
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle(WIDTH / 2 - 50, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2 - 15);

        createBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 5; j++) {
                bricks.add(new Brick(i * 75 + 15, j * 20 + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g2d.setColor(Color.BLUE);
                g2d.fill(brick.brickRect);
            }
        }

        g2d.setColor(Color.GREEN);
        g2d.fill(paddle.paddleRect);

        g2d.setColor(Color.YELLOW);
        g2d.fill(ball.ballRect);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 20, 20);
        g2d.drawString("Lives: " + lives, WIDTH - 100, 20);

        if (lives == 0) {
            g2d.setFont(new Font("Arial", Font.BOLD, 40));
            g2d.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.ballRect.intersects(paddle.paddleRect)) {
            ball.bounce('y');
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.ballRect.intersects(brick.brickRect)) {
                brick.breakBrick();
                ball.bounce('y');
                score += 10;
            }
        }

        if (ball.positionY >= HEIGHT) {
            lives--;
            if (lives > 0) {
                restartGame();
            } else {
                timer.stop();
            }
        }

        if (ball.positionX <= 0 || ball.positionX >= WIDTH) {
            ball.bounce('x');
        }
        if (ball.positionY <= 0) {
            ball.bounce('y');
        }
    }

    private void restartGame() {
        paddle = new Paddle(WIDTH / 2 - 50, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2 - 15);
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
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
        Rectangle brickRect;
        boolean isBroken;

        public Brick(int x, int y) {
            brickRect = new Rectangle(x, y, 70, 15);
            isBroken = false;
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    private class Paddle {
        Rectangle paddleRect;

        public Paddle(int x, int y) {
            paddleRect = new Rectangle(x, y, 100, 10);
        }

        public void moveLeft() {
            if (paddleRect.x > 0) {
                paddleRect.x -= 20;
            }
        }

        public void moveRight() {
            if (paddleRect.x < WIDTH - paddleRect.width) {
                paddleRect.x += 20;
            }
        }
    }

    private class Ball {
        Rectangle ballRect;
        int velocityX = 2;
        int velocityY = 2;

        public Ball(int x, int y) {
            ballRect = new Rectangle(x, y, 15, 15);
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            }
            if (axis == 'y') {
                velocityY = -velocityY;
            }
        }
    }
}