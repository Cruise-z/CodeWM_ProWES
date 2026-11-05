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
    private static final int DELAY = 10;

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
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = createBricks();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
    }

    private ArrayList<Brick> createBricks() {
        ArrayList<Brick> bricks = new ArrayList<>();
        int rows = 5;
        int cols = 10;
        int brickWidth = 75;
        int brickHeight = 20;
        int startX = (WIDTH - cols * brickWidth) / 2;
        int startY = 50;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                bricks.add(new Brick(startX + j * brickWidth, startY + i * brickHeight));
            }
        }
        return bricks;
    }

    public void startGame() {
        initializeGame();
        repaint();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
        if (ball.positionY > HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                restartGame();
            } else {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            }
        }
    }

    public void drawGame(Graphics g) {
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 50, 25);
        g.drawString("Lives: " + lives, WIDTH - 100, 25);

        paddle.draw(g);
        ball.draw(g);
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }
    }

    public void checkCollisions() {
        if (ball.positionY <= 0 || ball.positionY + ball.size >= HEIGHT) {
            ball.bounceY();
        }
        if (ball.positionX <= 0 || ball.positionX + ball.size >= WIDTH) {
            ball.bounceX();
        }

        if (paddle.getBounds().intersects(ball.getBounds())) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && brick.getBounds().intersects(ball.getBounds())) {
                brick.breakBrick();
                ball.bounceY();
                score += 10;
            }
        }
    }

    public void restartGame() {
        initializeGame();
        timer.restart();
    }

    public void runTests() {
        // Placeholder for running tests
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    class Brick {
        public static final int BRICK_WIDTH = 75;
        public static final int BRICK_HEIGHT = 20;
        public int x;
        public int y;
        public boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            g.setColor(Color.GRAY);
            g.drawRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        public void breakBrick() {
            isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    class Paddle {
        public static final int PADDLE_WIDTH = 100;
        public static final int PADDLE_HEIGHT = 10;
        public int positionX;

        public Paddle(int x, int y) {
            this.positionX = x;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, HEIGHT - PADDLE_HEIGHT, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        public void moveRight() {
            if (positionX + PADDLE_WIDTH < WIDTH) {
                positionX += 10;
            }
        }
    }

    class Ball {
        public static final int BALL_SIZE = 15;
        public int positionX;
        public int positionY;
        public int velocityX;
        public int velocityY;
        public int size;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 2;
            this.velocityY = -2;
            this.size = BALL_SIZE;
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, size, size);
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

        public void resetPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            velocityX = 2;
            velocityY = -2;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, size, size);
        }
    }
}