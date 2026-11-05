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

    private static final int WIDTH = 600;
    private static final int HEIGHT = 400;
    private static final int DELAY = 10;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j 3; j++) {
                bricks.add(new Brick(i * 50 + 50, j * 20 + 50));
            }
        }

        paddle = new Paddle(WIDTH / 2 - 50, HEIGHT - 30);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                brick.draw(g);
            }
        }
        paddle.draw(g);
        ball.draw(g);

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 100, 20);

        if (lives == 0) {
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Game Over", WIDTH / 2 - 50, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();

        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
        }
    }

    private void checkCollisions() {
        if (ball.intersects(paddle)) {
            ball.bounce('y');
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounce('y');
            }
        }
    }

    private void restartGame() {
        ball.setPosition(WIDTH / 2, HEIGHT / 2);
        ball.setVelocity(-1, -1);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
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
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    class Brick {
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

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, y, 50, 20);
            g.setColor(Color.BLACK);
            g.drawRect(x, y, 50, 20);
        }
    }

    class Paddle {
        private int positionX;
        private int width = 100;
        private int height = 10;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(positionX, HEIGHT - 30, width, height);
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - width) {
                positionX += 10;
            }
        }
    }

    class Ball {
        private int positionX;
        private int positionY;
        private int velocityX = -1;
        private int velocityY = -1;
        private int diameter = 20;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public boolean intersects(Brick brick) {
            return new Rectangle(positionX, positionY, diameter, diameter)
                    .intersects(brick.x, brick.y, 50, 20);
        }

        public boolean intersects(Paddle paddle) {
            return new Rectangle(positionX, positionY, diameter, diameter)
                    .intersects(paddle.positionX, HEIGHT - 30, paddle.width, paddle.height);
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, diameter, diameter);
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;

            if (positionX <= 0 || positionX >= WIDTH - diameter) {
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

        public void setPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public void setVelocity(int vx, int vy) {
            this.velocityX = vx;
            this.velocityY = vy;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }
    }
}