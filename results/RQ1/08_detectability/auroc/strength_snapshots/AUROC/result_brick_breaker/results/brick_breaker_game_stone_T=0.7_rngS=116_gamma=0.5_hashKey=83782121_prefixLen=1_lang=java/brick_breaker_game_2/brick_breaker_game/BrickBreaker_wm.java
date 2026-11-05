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
    private final ArrayList<Brick> bricks = new ArrayList<>();
    private final Paddle paddle;
    private final Ball ball;
    private final Timer timer;
    private final int width = 800;
    private final int height = 600;
    private boolean inGame = true;

    public BrickBreaker() {
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle();
        ball = new Ball();
        initializeBricks();

        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeBricks() {
        int brickWidth = 75;
        int brickHeight = 20;
        int rows = 5;
        int columns = 10;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                bricks.add(new Brick(j * brickWidth + 50, i * brickHeight + 50, brickWidth, brickHeight));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (inGame) {
            drawPaddle(g);
            drawBall(g);
            drawBricks(g);
            drawScoreAndLives(g);
        } else {
            gameOver(g);
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), getHeight() - 30, paddle.getWidth(), paddle.getHeight());
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), ball.getDiameter(), ball.getDiameter());
    }

    private void drawBricks(Graphics g) {
        g.setColor(Color.RED);
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            }
        }
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, 10, 40);
    }

    private void gameOver(Graphics g) {
        String message = "Game Over! Score: " + score;
        Font font = new Font("Verdana", Font.BOLD, 30);
        FontMetrics metrics = getFontMetrics(font);

        g.setColor(Color.WHITE);
        g.setFont(font);
        g.drawString(message, (getWidth() - metrics.stringWidth(message)) / 2, getHeight() / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            updateGame();
            checkCollisions();
            repaint();
        }
    }

    private void updateGame() {
        paddle.update();
        ball.move();
    }

    private void checkCollisions() {
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= width - ball.getDiameter()) {
            ball.reverseX();
        }
        if (ball.getPositionY() <= 0) {
            ball.reverseY();
        }
        if (ball.getPositionY() >= height - ball.getDiameter()) {
            lives--;
            if (lives == 0) {
                inGame = false;
            } else {
                ball.resetPosition();
            }
        }

        Rectangle ballRect = new Rectangle(ball.getPositionX(), ball.getPositionY(), ball.getDiameter(), ball.getDiameter());
        Rectangle paddleRect = new Rectangle(paddle.getPositionX(), getHeight() - 30, paddle.getWidth(), paddle.getHeight());

        if (ballRect.intersects(paddleRect)) {
            ball.reverseY();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                Rectangle brickRect = new Rectangle(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
                if (ballRect.intersects(brickRect)) {
                    brick.breakBrick();
                    ball.reverseY();
                    score += 10;
                }
            }
        }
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
        private final int x;
        private final int y;
        private final int width;
        private final int height;
        private boolean isBroken = false;

        public Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }
    }

    private class Paddle {
        private int positionX = width / 2 - 50;
        private final int width = 100;
        private final int height = 10;
        private final int speed = 10;

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= speed;
            }
        }

        public void moveRight() {
            if (positionX < width - width) {
                positionX += speed;
            }
        }

        public int getPositionX() {
            return positionX;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }

        public void update() {
            // Additional logic can be added here if needed
        }
    }

    private class Ball {
        private int positionX = width / 2 - 10;
        private int positionY = height / 2 - 10;
        private int velocityX = 2;
        private int velocityY = -2;
        private final int diameter = 20;

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void reverseX() {
            velocityX = -velocityX;
        }

        public void reverseY() {
            velocityY = -velocityY;
        }

        public void resetPosition() {
            positionX = width / 2 - 10;
            positionY = height / 2 - 10;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public int getDiameter() {
            return diameter;
        }
    }
}