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
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker gamePanel = new BrickBreaker();
        frame.add(gamePanel);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public BrickBreaker() {
        initBricks();
        initPaddle();
        initBall();
        addKeyListener(this);
        setFocusable(true);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initBricks() {
        bricks = new ArrayList<>();
        int brickWidth = 50;
        int brickHeight = 20;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 5; j++) {
                bricks.add(new Brick(i * brickWidth + 150, j * brickHeight + 50));
            }
        }
    }

    private void initPaddle() {
        paddle = new Paddle(350, 550);
    }

    private void initBall() {
        ball = new Ball(400, 300);
    }

    public void startGame() {
        // Reset game state
        score = 0;
        lives = 3;
        initBricks();
        initPaddle();
        initBall();
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void drawGame() {
        repaint();
    }

    public void checkCollisions() {
        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounce();
            }
        }

        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX >= getWidth() - ball.diameter) {
            ball.velocityX = -ball.velocityX;
        }
        if (ball.positionY <= 0) {
            ball.velocityY = -ball.velocityY;
        }
        if (ball.positionY >= getHeight() - ball.diameter) {
            lives--;
            if (lives == 0) {
                timer.stop();
                restartGame();
            } else {
                initBall();
            }
        }

        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounce();
        }
    }

    public void restartGame() {
        if (JOptionPane.showConfirmDialog(this, "Game Over! Restart?", "Restart",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            startGame();
        } else {
            System.exit(0);
        }
    }

    public void runTests() {
        // Self-test logic can be added here
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBricks(g);
        drawPaddle(g);
        drawBall(g);
        drawScoreAndLives(g);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(brick.positionX, brick.positionY, brick.width, brick.height);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, paddle.positionY, paddle.width, paddle.height);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(ball.positionX, ball.positionY, ball.diameter, ball.diameter);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 20);
        g.drawString("Lives: " + lives, 600, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        drawGame();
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
        // Not used in this game
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used in this game
    }

    class Brick {
        private int positionX;
        private int positionY;
        private int width = 50;
        private int height = 20;
        private boolean isBroken;

        public Brick(int x, int y) {
            positionX = x;
            positionY = y;
            isBroken = false;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, width, height);
        }

        public boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        private int positionX;
        private int positionY;
        private int width = 100;
        private int height = 10;

        public Paddle(int x, int y) {
            positionX = x;
            positionY = y;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, width, height);
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        public void moveRight() {
            if (positionX < getWidth() - width) {
                positionX += 10;
            }
        }
    }

    class Ball {
        private int positionX;
        private int positionY;
        private int velocityX = 2;
        private int velocityY = 2;
        private int diameter = 20;

        public Ball(int x, int y) {
            positionX = x;
            positionY = y;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, diameter, diameter);
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce() {
            velocityX = -velocityX;
            velocityY = -velocityY;
        }
    }
}