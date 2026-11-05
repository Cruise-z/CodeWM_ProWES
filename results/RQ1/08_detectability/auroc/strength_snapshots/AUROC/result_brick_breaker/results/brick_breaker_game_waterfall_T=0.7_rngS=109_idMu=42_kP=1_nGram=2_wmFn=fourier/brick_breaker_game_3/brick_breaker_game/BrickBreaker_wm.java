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
    private static final int GAME_WIDTH = 600;
    private static final int GAME_HEIGHT = 400;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_DIAMETER = 20;
    private static final int BRICK_WIDTH = 60;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROW_COUNT = 5;
    private static final int COL_COUNT = 10;

    public BrickBreaker() {
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);

        paddle = new Paddle((GAME_WIDTH - PADDLE_WIDTH) / 2, GAME_HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball((GAME_WIDTH - BALL_DIAMETER) / 2, (GAME_HEIGHT - BALL_DIAMETER) / 2);

        for (int i = 0; i < ROW_COUNT; i++) {
            for (int j = 0; j < COL_COUNT; j++) {
                bricks.add(new Brick(j * (BRICK_WIDTH + 5), i * (BRICK_HEIGHT + 5)));
            }
        }

        timer = new Timer(10, this);
        timer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(GAME_WIDTH, GAME_HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        drawGame();
    }

    public void updateGame() {
        ball.move();

        if (ball.getPositionY() > GAME_HEIGHT - BALL_DIAMETER) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition();
            }
        }
    }

    public void checkCollisions() {
        if (ball.intersects(paddle)) {
            ball.bounce('y');
        }

        for (Brick brick : bricks) {
            if (brick.isBroken()) continue;
            if (ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounce('y');
                score += 10;
            }
        }
    }

    public void drawGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        paddle.draw(g2d);
        ball.draw(g2d);

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                brick.draw(g2d);
            }
        }

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 10, 20);
        g2d.drawString("Lives: " + lives, GAME_WIDTH - 100, 20);
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        bricks.clear();

        for (int i = 0; i < ROW_COUNT; i++) {
            for (int j = 0; j < COL_COUNT; j++) {
                bricks.add(new Brick(j * (BRICK_WIDTH + 5), i * (BRICK_HEIGHT + 5)));
            }
        }

        paddle.resetPosition();
        ball.resetPosition();
    }

    public void runTests() {
        // Self-testing logic can be added here if necessary
    }

    @Override
    public void keyTyped(KeyEvent e) {}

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
    public void keyReleased(KeyEvent e) {}

    private class Brick {
        private int positionX;
        private int positionY;
        private boolean isBroken = false;

        public Brick(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.BLUE);
            g2d.fillRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    private class Paddle {
        private int positionX;
        private int positionY;
        private int velocityX = 0;
        private static final int MAX_SPEED = 10;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public void resetPosition() {
            positionX = (GAME_WIDTH - PADDLE_WIDTH) / 2;
        }

        public void moveLeft() {
            velocityX = -MAX_SPEED;
        }

        public void moveRight() {
            velocityX = MAX_SPEED;
        }

        public void update() {
            positionX += velocityX;
            if (positionX < 0) {
                positionX = 0;
            }
            if (positionX > GAME_WIDTH - PADDLE_WIDTH) {
                positionX = GAME_WIDTH - PADDLE_WIDTH;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.GREEN);
            g2d.fillRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX = 2;
        private int velocityY = -2;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public void resetPosition() {
            positionX = (GAME_WIDTH - BALL_DIAMETER) / 2;
            positionY = (GAME_HEIGHT - BALL_DIAMETER) / 2;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;

            if (positionX <= 0 || positionX >= GAME_WIDTH - BALL_DIAMETER) {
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

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }

        public boolean intersects(Rectangle rect) {
            return getBounds().intersects(rect);
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.RED);
            g2d.fillOval(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
            g2d.setColor(Color.BLACK);
            g2d.drawOval(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }
    }
}