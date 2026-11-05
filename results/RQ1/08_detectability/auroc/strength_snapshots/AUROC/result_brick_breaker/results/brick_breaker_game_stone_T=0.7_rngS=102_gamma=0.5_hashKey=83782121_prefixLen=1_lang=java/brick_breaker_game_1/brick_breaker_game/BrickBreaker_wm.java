package com.example.games;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_DIAMETER = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = WIDTH / BRICK_COLUMNS;
    private static final int BRICK_HEIGHT = 20;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);

        game.startGame();
    }

    public BrickBreaker() {
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        initializeGame();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);
        createBricks();
        timer = new Timer(10, this);
    }

    private void createBricks() {
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH, row * BRICK_HEIGHT));
            }
        }
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void drawGame(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);

        paddle.draw(g);
        ball.draw(g);

        for (Brick brick : bricks) {
            brick.draw(g);
        }
    }

    public void checkCollisions() {
        if (ball.positionY + ball.velocityY < 0) {
            ball.bounceY();
        }
        if (ball.positionX + ball.velocityX < 0 || ball.positionX + ball.velocityX + BALL_DIAMETER > WIDTH) {
            ball.bounceX();
        }
        if (ball.positionY + ball.velocityY + BALL_DIAMETER > HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
                restartGame();
            } else {
                resetBall();
            }
        }

        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounceY();
                score += 10;
            }
        }

        bricks.removeIf(brick -> brick.isBroken);
        if (bricks.isEmpty()) {
            timer.stop();
            restartGame();
        }
    }

    public void restartGame() {
        initializeGame();
        startGame();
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
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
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

    private void resetBall() {
        ball.positionX = WIDTH / 2 - BALL_DIAMETER / 2;
        ball.positionY = HEIGHT / 2 - BALL_DIAMETER / 2;
        ball.velocityX = 1;
        ball.velocityY = 1;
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
            isBroken = true;
        }

        void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(Color.RED);
                g.fillRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    class Paddle {
        int positionX;
        int positionY;

        Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 10;
            }
        }

        void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 1;
            this.velocityY = 1;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounceX() {
            velocityX = -velocityX;
        }

        void bounceY() {
            velocityY = -velocityY;
        }

        boolean intersects(Paddle paddle) {
            return new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER)
                    .intersects(new Rectangle(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT));
        }

        boolean intersects(Brick brick) {
            return new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER)
                    .intersects(new Rectangle(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT));
        }

        void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }
    }
}