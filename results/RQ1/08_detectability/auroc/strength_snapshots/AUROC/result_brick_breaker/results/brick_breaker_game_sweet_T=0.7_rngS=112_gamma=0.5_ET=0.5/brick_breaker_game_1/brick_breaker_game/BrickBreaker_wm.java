package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener {

    private static final int WIDTH = 300;
    private static final int HEIGHT = 400;
    private static final int DELAY = 15;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setFocusable(true);
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));

        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle();
        ball = new Ball();

        initBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initBricks() {
        int rows = 5;
        int cols = 6;
        int brickWidth = 40;
        int brickHeight = 15;
        int padding = 5;
        int startX = (WIDTH - (cols * (brickWidth + padding))) / 2;
        int startY = 30;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x = startX + col * (brickWidth + padding);
                int y = startY + row * (brickHeight + padding);
                bricks.add(new Brick(x, y, brickWidth, brickHeight));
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
            victory(g);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Score: " + score, 10, 20);
    }

    private void drawLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Lives: " + lives, WIDTH - 60, 20);
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), HEIGHT - 30, Paddle.WIDTH, Paddle.HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), Ball.SIZE, Ball.SIZE);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            }
        }
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 20));
        g.drawString("Game Over", WIDTH / 2 - 50, HEIGHT / 2);
        timer.stop();
    }

    private void victory(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 20));
        g.drawString("Victory!", WIDTH / 2 - 50, HEIGHT / 2);
        timer.stop();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
        paddle.update();
    }

    private void checkCollisions() {
        if (ball.getPositionY() <= 0) {
            ball.bounceY();
        }

        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - Ball.SIZE) {
            ball.bounceX();
        }

        if (ball.getPositionY() >= HEIGHT - Ball.SIZE) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
        }

        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounceY();
                break;
            }
        }
    }

    private void restartGame() {
        ball.resetPosition();
        paddle.resetPosition();
    }

    public void startGame() {
        // Start the game loop
        timer.start();
    }

    public void runTests() {
        // Placeholder for self-testing logic
        System.out.println("Running tests...");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run self-tests
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {
            paddle.keyPressed(e);
        }

        @Override
        public void keyReleased(KeyEvent e) {
            paddle.keyReleased(e);
        }
    }

    static class Brick {
        private int x;
        private int y;
        private int width;
        private int height;
        private boolean isBroken;

        public Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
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

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    static class Paddle {
        public static final int WIDTH = 60;
        public static final int HEIGHT = 10;
        private int positionX;
        private int velocityX;

        public Paddle() {
            positionX = (WIDTH - WIDTH) / 2;
            velocityX = 0;
        }

        public int getPositionX() {
            return positionX;
        }

        public void move() {
            positionX += velocityX;
            if (positionX < 0) {
                positionX = 0;
            }
            if (positionX > WIDTH - WIDTH) {
                positionX = WIDTH - WIDTH;
            }
        }

        public void resetPosition() {
            positionX = (WIDTH - WIDTH) / 2;
        }

        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();
            if (key == KeyEvent.VK_LEFT) {
                velocityX = -2;
            }
            if (key == KeyEvent.VK_RIGHT) {
                velocityX = 2;
            }
        }

        public void keyReleased(KeyEvent e) {
            int key = e.getKeyCode();
            if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT) {
                velocityX = 0;
            }
        }

        public void update() {
            move();
        }
    }

    static class Ball {
        public static final int SIZE = 15;
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball() {
            positionX = WIDTH / 2 - SIZE / 2;
            positionY = HEIGHT / 2 - SIZE / 2;
            velocityX = 2;
            velocityY = -2;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void resetPosition() {
            positionX = WIDTH / 2 - SIZE / 2;
            positionY = HEIGHT / 2 - SIZE / 2;
        }

        public void bounceX() {
            velocityX = -velocityX;
        }

        public void bounceY() {
            velocityY = -velocityY;
        }

        public boolean intersects(Brick brick) {
            Rectangle ballRect = new Rectangle(positionX, positionY, SIZE, SIZE);
            Rectangle brickRect = new Rectangle(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            return ballRect.intersects(brickRect);
        }

        public boolean intersects(Paddle paddle) {
            Rectangle ballRect = new Rectangle(positionX, positionY, SIZE, SIZE);
            Rectangle paddleRect = new Rectangle(paddle.getPositionX(), HEIGHT - 30, Paddle.WIDTH, Paddle.HEIGHT);
            return ballRect.intersects(paddleRect);
        }
    }
}