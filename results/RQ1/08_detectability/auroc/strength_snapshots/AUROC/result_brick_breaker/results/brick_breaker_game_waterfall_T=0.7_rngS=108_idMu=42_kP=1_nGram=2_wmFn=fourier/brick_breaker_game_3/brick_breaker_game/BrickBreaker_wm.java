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
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(400, 600));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j 5; j++) {
                bricks.add(new Brick(i * 40 + 30, j * 20 + 50));
            }
        }

        paddle = new Paddle(200, 550);
        ball = new Ball(200, 300);

        timer = new Timer(10, this);
        timer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker gamePanel = new BrickBreaker();
        frame.add(gamePanel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public void startGame() {
        // Game initialization logic if needed
    }

    public void updateGame() {
        ball.move();

        if (ball.getPositionY() >= 600) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition();
            }
        }
    }

    public void drawGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                brick.draw(g);
            }
        }
        paddle.draw(g);
        ball.draw(g);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, 10, 40);
    }

    public void checkCollisions() {
        if (ball.intersects(paddle)) {
            ball.bounce(Paddle.DIRECTION_UP);
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounce(Brick.BRICK_DIRECTION);
            }
        }
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        bricks.clear();
        initGame();
    }

    public void runTests() {
        // Self-testing logic if needed
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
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
        public static final int BRICK_WIDTH = 40;
        public static final int BRICK_HEIGHT = 20;
        public static final int BRICK_DIRECTION = 2;

        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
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

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            g.setColor(Color.WHITE);
            g.drawRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    class Paddle {
        public static final int WIDTH = 100;
        public static final int HEIGHT = 15;
        public static final int DIRECTION_UP = 1;
        public static final int DIRECTION_DOWN = -1;

        private int positionX;
        private int velocityX = 0;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        public void moveLeft() {
            velocityX = -5;
        }

        public void moveRight() {
            velocityX = 5;
        }

        public void updatePosition() {
            positionX += velocityX;
            if (positionX <= 0) {
                positionX = 0;
            } else if (positionX >= 300) { // Adjust based on window width
                positionX = 300;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, 550, WIDTH, HEIGHT);
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, 550, WIDTH, HEIGHT);
            g.setColor(Color.WHITE);
            g.drawRect(positionX, 550, WIDTH, HEIGHT);
            updatePosition();
        }
    }

    class Ball {
        public static final int SIZE = 20;

        private int positionX;
        private int positionY;
        private int velocityX = 2;
        private int velocityY = -2;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;

            if (positionX <= 0 || positionX >= 380) { // Adjust based on window width
                velocityX = -velocityX;
            }
            if (positionY <= 0) {
                velocityY = -velocityY;
            }
        }

        public void resetPosition() {
            positionX = 200;
            positionY = 300;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, SIZE, SIZE);
        }

        public boolean intersects(Rectangle rectangle) {
            return getBounds().intersects(rectangle);
        }

        public void bounce(int direction) {
            switch (direction) {
                case Paddle.DIRECTION_UP:
                    velocityY = -Math.abs(velocityY);
                    break;
                case Brick.BRICK_DIRECTION:
                    velocityY = -velocityY;
                    break;
            }
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, SIZE, SIZE);
            g.setColor(Color.WHITE);
            g.drawOval(positionX, positionY, SIZE, SIZE);
        }
    }
}