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
    private static final int BALL_SIZE = 20;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;
    private static final int DELAY = 10;

    private Timer timer;
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public BrickBreaker() {
        initializeGame();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
    }

    private void initializeGame() {
        bricks = new ArrayList<>();
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 50, i * BRICK_HEIGHT + 50));
            }
        }

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Verdana", Font.BOLD, 30));
            g.drawString("Game Over", WIDTH / 2 - 75, HEIGHT / 2);
            return;
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Verdana", Font.BOLD, 30));
            g.drawString("You Win!", WIDTH / 2 - 75, HEIGHT / 2);
            return;
        }

        paddle.draw(g);
        ball.draw(g);

        for (Brick brick : bricks) {
            brick.draw(g);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, 10, 40);
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.positionY + BALL_SIZE > HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
            } else {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            }
        }

        if (ball.positionY < 0) {
            ball.bounceY();
        }

        if (ball.positionX < 0 || ball.positionX + BALL_SIZE > WIDTH) {
            ball.bounceX();
        }

        if (paddle.intersects(ball)) {
            ball.bounceY();
        }

        ArrayList<Brick> bricksToRemove = new ArrayList<>();
        for (Brick brick : bricks) {
            if (brick.intersects(ball)) {
                bricksToRemove.add(brick);
                ball.bounceY();
                score += 10;
            }
        }

        bricks.removeAll(bricksToRemove);
    }

    private void restartGame() {
        initializeGame();
        repaint();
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
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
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

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static class Brick {
        private static final Color DEF_COLOR = Color.ORANGE;
        private static final Color BROKEN_COLOR = Color.GRAY;
        private boolean isBroken;
        private final int positionX;
        private final int positionY;

        public Brick(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.isBroken = false;
        }

        public void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(DEF_COLOR);
                g.fillRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
            } else {
                g.setColor(BROKEN_COLOR);
                g.fillRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        public boolean intersects(Ball ball) {
            if (isBroken) {
                return false;
            }
            Rectangle brickRect = new Rectangle(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
            Rectangle ballRect = new Rectangle(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);
            return brickRect.intersects(ballRect);
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    private static class Paddle {
        private static final Color DEF_COLOR = Color.CYAN;
        private int positionX;

        public Paddle(int x, int y) {
            this.positionX = x;
        }

        public void draw(Graphics g) {
            g.setColor(DEF_COLOR);
            g.fillRect(positionX, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 10;
            }
        }

        public boolean intersects(Ball ball) {
            Rectangle paddleRect = new Rectangle(positionX, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
            Rectangle ballRect = new Rectangle(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);
            return paddleRect.intersects(ballRect);
        }
    }

    private static class Ball {
        private static final Color DEF_COLOR = Color.YELLOW;
        private int positionX;
        private int positionY;
        private int velocityX = 2;
        private int velocityY = -2;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public void draw(Graphics g) {
            g.setColor(DEF_COLOR);
            g.fillOval(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceX() {
            velocityX = -velocityX;
        }

        public void bounceY() {
            velocityY = -velocityY;
        }

        public void resetPosition(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = 2;
            velocityY = -2;
        }

        public boolean intersects(Brick brick) {
            Rectangle ballRect = new Rectangle(positionX, positionY, BALL_SIZE, BALL_SIZE);
            Rectangle brickRect = new Rectangle(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
            return ballRect.intersects(brickRect);
        }
    }
}