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
    private boolean isGameOver = false;
    private static final int WIDTH = 600;
    private static final int HEIGHT = 400;

    public BrickBreaker() {
        initGame();
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
    }

    private void initGame() {
        createBricks();
        paddle = new Paddle(WIDTH / 2 - 50, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2 - 15);
        timer = new Timer(10, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 5; j++) {
                bricks.add(new Brick(i * 60 + 30, j * 20 + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (!isGameOver) {
            drawBricks(g);
            paddle.draw(g);
            ball.draw(g);
            g.drawString("Score: " + score, 10, 20);
            g.drawString("Lives: " + lives, WIDTH - 60, 20);
        } else {
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Game Over! Your Score: " + score, WIDTH / 2 - 150, HEIGHT / 2);
            g.drawString("Press Enter to Restart", WIDTH / 2 - 130, HEIGHT / 2 + 30);
        }
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!isGameOver) {
            updateGame();
            checkCollisions();
            repaint();
        }
    }

    private void updateGame() {
        paddle.update();
        ball.move();
    }

    private void checkCollisions() {
        if (ball.positionY >= HEIGHT - ball.radius) {
            lives--;
            if (lives == 0) {
                isGameOver = true;
                timer.stop();
            } else {
                restartGame();
            }
        }

        if (ball.positionY <= 0) {
            ball.bounce('y');
        }

        if (ball.positionX >= WIDTH - ball.radius || ball.positionX <= 0) {
            ball.bounce('x');
        }

        if (ball.intersects(paddle)) {
            ball.bounce('y');
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounce('y');
                if (bricks.stream().noneMatch(b -> !b.isBroken)) {
                    createBricks();
                }
            }
        }
    }

    private void restartGame() {
        ball = new Ball(WIDTH / 2, HEIGHT / 2 - 15);
    }

    public void runTests() {
        // Add test cases here if necessary
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
        if (isGameOver && e.getKeyCode() == KeyEvent.VK_ENTER) {
            restartGame();
            lives = 3;
            score = 0;
            isGameOver = false;
            timer.start();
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
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    class Brick {
        private int x, y;
        private boolean isBroken = false;
        private static final int WIDTH = 50;
        private static final int HEIGHT = 20;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean intersects(Ball ball) {
            return ball.positionX + ball.radius >= x && ball.positionX - ball.radius <= x + WIDTH &&
                   ball.positionY + ball.radius >= y && ball.positionY - ball.radius <= y + HEIGHT;
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillRect(x, y, WIDTH, HEIGHT);
            g.setColor(Color.BLACK);
            g.drawRect(x, y, WIDTH, HEIGHT);
        }
    }

    class Paddle {
        private int positionX;
        private int width = 100;
        private int height = 10;
        private int velocityX = 0;
        private static final int MAX_VELOCITY = 10;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        public void moveLeft() {
            velocityX = -MAX_VELOCITY;
        }

        public void moveRight() {
            velocityX = MAX_VELOCITY;
        }

        public void update() {
            positionX += velocityX;
            if (positionX < 0) {
                positionX = 0;
            } else if (positionX > WIDTH - width) {
                positionX = WIDTH - width;
            }
            velocityX = 0;
        }

        public boolean intersects(Ball ball) {
            return ball.positionX + ball.radius >= positionX && ball.positionX - ball.radius <= positionX + width &&
                   ball.positionY + ball.radius >= HEIGHT - height;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(positionX, HEIGHT - height, width, height);
        }
    }

    class Ball {
        private int positionX, positionY;
        private int velocityX = 2, velocityY = -2;
        private int radius = 15;
        private Color color = Color.YELLOW;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            } else if (axis == 'y') {
                velocityY = -velocityY;
            }
        }

        public boolean intersects(Brick brick) {
            return positionX + radius >= brick.x && positionX - radius <= brick.x + Brick.WIDTH &&
                   positionY + radius >= brick.y && positionY - radius <= brick.y + Brick.HEIGHT;
        }

        public boolean intersects(Paddle paddle) {
            return positionX + radius >= paddle.positionX && positionX - radius <= paddle.positionX + paddle.width &&
                   positionY + radius >= HEIGHT - paddle.height;
        }

        public void draw(Graphics g) {
            g.setColor(color);
            g.fillOval(positionX - radius, positionY - radius, 2 * radius, 2 * radius);
            g.setColor(Color.BLACK);
            g.drawOval(positionX - radius, positionY - radius, 2 * radius, 2 * radius);
        }
    }
}