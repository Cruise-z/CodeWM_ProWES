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
    private ArrayList<Brick> bricks = new ArrayList<>();
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int DELAY = 16; // Approximately 60 FPS

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle();
        ball = new Ball();
        createBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j  < 5; j++) {
                bricks.add(new Brick(i * 70 + 60, j * 20 + 50));
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        drawGame();
    }

    private void updateGame() {
        ball.move();
        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.reset();
            }
        }
        repaint();
    }

    private void checkCollisions() {
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounce();
                score += 10;
            }
        }
        if (bricks.isEmpty()) {
            createBricks();
            score += 100;
        }
        if (ball.intersects(paddle)) {
            ball.bounce();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }
        paddle.draw(g);
        ball.draw(g);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 20);
        g.drawString("Lives: " + lives, WIDTH - 100, 20);
    }

    private void restartGame() {
        score = 0;
        lives = 3;
        createBricks();
        ball.reset();
        paddle.reset();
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
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private class Brick {
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public boolean intersects(Ball ball) {
            return ball.intersects(x, y, 60, 20);
        }

        public void breakBrick() {
            isBroken = true;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, 60, 20);
            g.setColor(Color.WHITE);
            g.drawRect(x, y, 60, 20);
        }
    }

    private class Paddle {
        private int positionX;
        private static final int WIDTH = 100;
        private static final int HEIGHT = 15;
        private static final int MOVEMENT_SPEED = 15;

        public Paddle() {
            positionX = WIDTH / 2 - WIDTH / 2;
        }

        public void moveLeft() {
            positionX = Math.max(positionX - MOVEMENT_SPEED, 0);
        }

        public void moveRight() {
            positionX = Math.min(positionX + MOVEMENT_SPEED, WIDTH - WIDTH);
        }

        public void reset() {
            positionX = WIDTH / 2 - WIDTH / 2;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, HEIGHT - 50, WIDTH, HEIGHT);
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;
        private static final int DIAMETER = 20;

        public Ball() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = -2;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;

            if (positionX <= 0 || positionX >= WIDTH - DIAMETER) {
                velocityX = -velocityX;
            }
            if (positionY <= 0) {
                velocityY = -velocityY;
            }
        }

        public void bounce() {
            velocityY = -velocityY;
        }

        public boolean intersects(Brick brick) {
            return intersects(brick.x, brick.y, 60, 20);
        }

        public boolean intersects(Paddle paddle) {
            return intersects(paddle.positionX, HEIGHT - 50, Paddle.WIDTH, Paddle.HEIGHT);
        }

        private boolean intersects(int x, int y, int width, int height) {
            return getBounds().intersects(x, y, width, height);
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, DIAMETER, DIAMETER);
        }

        public void reset() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = -2;
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, DIAMETER, DIAMETER);
        }
    }
}