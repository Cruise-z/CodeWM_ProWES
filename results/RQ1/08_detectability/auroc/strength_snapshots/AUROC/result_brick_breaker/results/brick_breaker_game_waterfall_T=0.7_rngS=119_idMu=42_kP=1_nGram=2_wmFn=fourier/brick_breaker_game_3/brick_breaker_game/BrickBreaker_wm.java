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
    private static final int DELAY = 16; // roughly 60 FPS

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle(WIDTH / 2 - 50, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2 - 20);
        createBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 5; j++) {
                bricks.add(new Brick(i * 75 + 20, j * 20 + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g2d);
            }
        }

        paddle.draw(g2d);
        ball.draw(g2d);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 10, 20);
        g2d.drawString("Lives: " + lives, WIDTH - 100, 20);

        if (lives == 0) {
            g2d.setFont(new Font("Arial", Font.BOLD, 50));
            g2d.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.y > HEIGHT) {
            lives--;
            if (lives > 0) {
                restartGame();
            } else {
                timer.stop();
            }
        }

        if (ball.y < 0 || ball.x < 0 || ball.x > WIDTH - Ball.SIZE) {
            ball.bounce('w');
        }

        if (ball.intersects(paddle)) {
            ball.bounce('p');
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && brick.intersects(ball)) {
                brick.breakBrick();
                ball.bounce('b');
                score += 10;
            }
        }
    }

    public void restartGame() {
        ball.reset(WIDTH / 2, HEIGHT / 2 - 20);
    }

    public void runTests() {
        // Self-testing logic can be added here
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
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
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
        private int x, y;
        private boolean isBroken = false;
        private static final int WIDTH = 70;
        private static final int HEIGHT = 20;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean intersects(Ball ball) {
            return ball.intersects(new Rectangle(x, y, WIDTH, HEIGHT));
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.BLUE);
            g2d.fillRect(x, y, WIDTH, HEIGHT);
            g2d.setColor(Color.WHITE);
            g2d.drawRect(x, y, WIDTH, HEIGHT);
        }
    }

    private class Paddle {
        private int x;
        private int width = 100;
        private int height = 10;
        private int speed = 15;

        public Paddle(int x, int y) {
            this.x = x;
        }

        public void moveLeft() {
            if (x > 0) {
                x -= speed;
            }
        }

        public void moveRight() {
            if (x < WIDTH - width) {
                x += speed;
            }
        }

        public boolean intersects(Ball ball) {
            return ball.intersects(new Rectangle(x, HEIGHT - height, width, height));
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.GREEN);
            g2d.fillRect(x, HEIGHT - height, width, height);
            g2d.setColor(Color.WHITE);
            g2d.drawRect(x, HEIGHT - height, width, height);
        }
    }

    private class Ball {
        public static final int SIZE = 20;
        private int x, y;
        private int velocityX = 2;
        private int velocityY = -2;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void reset(int x, int y) {
            this.x = x;
            this.y = y;
            velocityX = 2;
            velocityY = -2;
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounce(char type) {
            switch (type) {
                case 'w': // Wall
                    velocityY *= -1;
                    break;
                case 'p': // Paddle
                    velocityY *= -1;
                    break;
                case 'b': // Brick
                    velocityY *= -1;
                    break;
            }
        }

        public boolean intersects(Rectangle rect) {
            return rect.intersects(x, y, SIZE, SIZE);
        }

        public void draw(Graphics2D g2d) {
            g2d.setColor(Color.RED);
            g2d.fillOval(x, y, SIZE, SIZE);
            g2d.setColor(Color.WHITE);
            g2d.drawOval(x, y, SIZE, SIZE);
        }
    }
}