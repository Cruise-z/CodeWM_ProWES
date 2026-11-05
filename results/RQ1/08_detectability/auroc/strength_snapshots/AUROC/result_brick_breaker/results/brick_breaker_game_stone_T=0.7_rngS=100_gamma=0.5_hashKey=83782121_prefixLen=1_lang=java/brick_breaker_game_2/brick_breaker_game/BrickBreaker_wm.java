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
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_DIAMETER = 20;
    private static final int BALL_SPEED_X = 2;
    private static final int BALL_SPEED_Y = 3;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 50) / BRICK_COLUMNS;
    private static final int BRICK_HEIGHT = 20;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, BALL_DIAMETER, BALL_SPEED_X, BALL_SPEED_Y);

        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLUMNS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 25, i * BRICK_HEIGHT + 50, BRICK_WIDTH, BRICK_HEIGHT));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        paddle.draw(g);
        ball.draw(g);
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 50, 30);
        g.drawString("Lives: " + lives, WIDTH - 150, 30);

        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }

        if (bricks.stream().allMatch(brick -> brick.isBroken)) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.positionY + ball.diameter >= HEIGHT) {
            lives--;
            restartGame();
        }

        if (ball.positionY <= 0 || ball.positionX <= 0 || ball.positionX + ball.diameter >= WIDTH) {
            ball.bounce(true, false);
        }

        if (ball.intersects(paddle)) {
            ball.bounce(false, true);
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounce(false, true);
                score += 10;
            }
        }
    }

    private void restartGame() {
        if (lives > 0) {
            ball = new Ball(WIDTH / 2, HEIGHT / 2, BALL_DIAMETER, BALL_SPEED_X, BALL_SPEED_Y);
            paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    class Brick {
        int x, y, width, height;
        boolean isBroken;

        Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, width, height);
        }

        void breakBrick() {
            isBroken = true;
        }

        Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }
    }

    class Paddle {
        int positionX, positionY, width, height;

        Paddle(int x, int y, int width, int height) {
            this.positionX = x;
            this.positionY = y;
            this.width = width;
            this.height = height;
        }

        void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, positionY, width, height);
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        void moveRight() {
            if (positionX + width < WIDTH) {
                positionX += 10;
            }
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, width, height);
        }
    }

    class Ball {
        int positionX, positionY, diameter, velocityX, velocityY;

        Ball(int x, int y, int diameter, int velocityX, int velocityY) {
            this.positionX = x;
            this.positionY = y;
            this.diameter = diameter;
            this.velocityX = velocityX;
            this.velocityY = velocityY;
        }

        void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(positionX, positionY, diameter, diameter);
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce(boolean horizontal, boolean vertical) {
            if (horizontal) {
                velocityX = -velocityX;
            }
            if (vertical) {
                velocityY = -velocityY;
            }
        }

        boolean intersects(Rectangle rect) {
            return getBounds().intersects(rect);
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, diameter, diameter);
        }
    }
}