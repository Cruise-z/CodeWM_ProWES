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

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_DIAMETER = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROW_COUNT = 5;
    private static final int COLUMN_COUNT = 10;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);

        for (int i = 0; i < ROW_COUNT; i++) {
            for (int j = 0; j < COLUMN_COUNT; j++) {
                bricks.add(new Brick(j * (BRICK_WIDTH + 5) + 30, i * (BRICK_HEIGHT + 5) + 50));
            }
        }

        timer = new Timer(10, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (lives == 0) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Game Over! Score: " + score, WIDTH / 2 - 150, HEIGHT / 2);
            return;
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("You Win! Score: " + score, WIDTH / 2 - 150, HEIGHT / 2);
            return;
        }

        paddle.draw(g);
        ball.draw(g);

        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 100, 20);
    }

    private void updateGame() {
        ball.move();

        if (ball.positionY >= HEIGHT - BALL_DIAMETER) {
            lives--;
            if (lives > 0) {
                restartGame();
            } else {
                timer.stop();
            }
        }

        if (ball.positionY <= 0) {
            ball.bounce('y');
        }

        if (ball.positionX >= WIDTH - BALL_DIAMETER || ball.positionX <= 0) {
            ball.bounce('x');
        }
    }

    private void checkCollisions() {
        if (ball.intersects(paddle)) {
            ball.bounce('y');
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounce('y');
                score += 10;
            }
        }
    }

    private void restartGame() {
        ball.positionX = WIDTH / 2 - BALL_DIAMETER / 2;
        ball.positionY = HEIGHT / 2 - BALL_DIAMETER / 2;
        ball.velocityX = -1;
        ball.velocityY = -1;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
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

    public class Brick {
        private int x, y;
        public boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            g.setColor(Color.WHITE);
            g.drawRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    public class Paddle {
        private int x, y;
        private int width = PADDLE_WIDTH;
        private int height = PADDLE_HEIGHT;
        private int velocity = 15;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void moveLeft() {
            if (x > 0) {
                x -= velocity;
            }
        }

        public void moveRight() {
            if (x < WIDTH - width) {
                x += velocity;
            }
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, y, width, height);
            g.setColor(Color.WHITE);
            g.drawRect(x, y, width, height);
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }
    }

    public class Ball {
        public int positionX, positionY;
        public int velocityX = -1, velocityY = -1;
        private int diameter = BALL_DIAMETER;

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

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, diameter, diameter);
            g.setColor(Color.WHITE);
            g.drawOval(positionX, positionY, diameter, diameter);
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, diameter, diameter);
        }

        public boolean intersects(Rectangle rect) {
            return getBounds().intersects(rect);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}