package com.example.games;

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
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int DELAY = 10;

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
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH, row * BRICK_HEIGHT));
            }
        }

        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        score = 0;
        lives = 3;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        g.setColor(Color.GREEN);
        paddle.draw(g);

        g.setColor(Color.YELLOW);
        ball.draw(g);

        g.setColor(Color.RED);
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                brick.draw(g);
            }
        }

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 20, 20);
        g.drawString("Lives: " + lives, 20, 40);

        if (lives == 0) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Verdana", Font.BOLD, 30));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        }

        if (bricks.stream().allMatch(Brick::isBroken)) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Verdana", Font.BOLD, 30));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (lives == 0 || bricks.stream().allMatch(Brick::isBroken)) {
            timer.stop();
            return;
        }

        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - BALL_SIZE) {
            ball.bounceX();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceY();
        }
        if (ball.getPositionY() >= HEIGHT - BALL_SIZE) {
            lives--;
            restartGame();
        }

        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounceY();
                score += 10;
            }
        }
    }

    private void restartGame() {
        ball.setPosition(WIDTH / 2, HEIGHT / 2);
        ball.setVelocity(-2, -2);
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

    public void startGame() {
        JFrame frame = new JFrame("Brick Breaker");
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
        private final int x;
        private final int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void draw(Graphics g) {
            g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    private class Paddle {
        private int positionX;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        public void draw(Graphics g) {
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

        public Rectangle getBounds() {
            return new Rectangle(positionX, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = -2;
            this.velocityY = -2;
        }

        public void draw(Graphics g) {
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

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void setPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public void setVelocity(int vx, int vy) {
            this.velocityX = vx;
            this.velocityY = vy;
        }

        public boolean intersects(Rectangle rect) {
            return rect.intersects(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }
    }
}