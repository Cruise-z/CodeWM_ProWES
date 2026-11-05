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
        int brickWidth = 45;
        int brickHeight = 20;
        int rows = 5;
        int cols = 6;
        int xStart = (WIDTH - brickWidth * cols) / 2;
        int yStart = 30;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                bricks.add(new Brick(xStart + col * brickWidth, yStart + row * brickHeight));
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

        paddle.draw(g);
        ball.draw(g);

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                brick.draw(g);
            }
        }

        if (lives == 0 || bricks.stream().allMatch(Brick::isBroken)) {
            gameOver(g);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Score: " + score, 20, 20);
    }

    private void drawLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Lives: " + lives, WIDTH - 90, 20);
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = this.getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (WIDTH - metr.stringWidth(msg)) / 2, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.getPositionY() >= HEIGHT - Ball.SIZE) {
            lives--;
            if (lives > 0) {
                restartGame();
            } else {
                timer.stop();
            }
        }

        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - Ball.SIZE) {
            ball.bounceHorizontal();
        }

        if (ball.getPositionY() <= 0) {
            ball.bounceVertical();
        }

        Rectangle ballRect = ball.getBounds();
        Rectangle paddleRect = paddle.getBounds();

        if (ballRect.intersects(paddleRect)) {
            ball.bounceVertical();
        }

        for (Brick brick : bricks) {
            Rectangle brickRect = brick.getBounds();
            if (brickRect.intersects(ballRect)) {
                score += 5;
                brick.breakBrick();
                ball.bounceVertical();
            }
        }
    }

    private void restartGame() {
        paddle.resetPosition();
        ball.resetPosition();
    }

    public void startGame() {
        initGame();
    }

    public void runTests() {
        // Implement self-tests here
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.startGame();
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

    class Brick {
        private static final int BRICK_WIDTH = 45;
        private static final int BRICK_HEIGHT = 20;
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
                g.setColor(Color.GRAY);
                g.drawRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        private static final int PADDLE_WIDTH = 60;
        private static final int PADDLE_HEIGHT = 10;
        private static final int INITIAL_X = (WIDTH - PADDLE_WIDTH) / 2;
        private int positionX;
        private boolean leftPressed;
        private boolean rightPressed;

        public Paddle() {
            positionX = INITIAL_X;
            leftPressed = false;
            rightPressed = false;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void move() {
            if (leftPressed && positionX > 0) {
                positionX -= 2;
            }
            if (rightPressed && positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 2;
            }
        }

        public void resetPosition() {
            positionX = INITIAL_X;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if (key == KeyEvent.VK_LEFT) {
                leftPressed = true;
            }

            if (key == KeyEvent.VK_RIGHT) {
                rightPressed = true;
            }
        }

        public void keyReleased(KeyEvent e) {
            int key = e.getKeyCode();

            if (key == KeyEvent.VK_LEFT) {
                leftPressed = false;
            }

            if (key == KeyEvent.VK_RIGHT) {
                rightPressed = false;
            }
        }
    }

    class Ball {
        public static final int SIZE = 15;
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = -2;
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, SIZE, SIZE);
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceHorizontal() {
            velocityX = -velocityX;
        }

        public void bounceVertical() {
            velocityY = -velocityY;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, SIZE, SIZE);
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
        }
    }
}