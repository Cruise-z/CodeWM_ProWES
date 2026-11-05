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
    private static final int DELAY = 10;

    public BrickBreaker() {
        initializeGame();
    }

    private void initializeGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        createBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        int rows = 5;
        int cols = 10;
        int brickWidth = WIDTH / cols;
        int brickHeight = 20;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                bricks.add(new Brick(j * brickWidth, i * brickHeight));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        drawBricks(g);
        drawPaddle(g);
        drawBall(g);
        drawScoreAndLives(g);
        if (lives == 0) {
            gameOver(g);
        } else if (bricks.isEmpty()) {
            gameWon(g);
        }
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.RED);
                g.fillRect(brick.positionX, brick.positionY, Brick.WIDTH, Brick.HEIGHT);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, paddle.positionY, Paddle.WIDTH, Paddle.HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.positionX, ball.positionY, Ball.DIAMETER, Ball.DIAMETER);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    private void gameWon(Graphics g) {
        g.setColor(Color.GREEN);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("You Won!", WIDTH / 2 - 100, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
        if (ball.positionY > HEIGHT) {
            lives--;
            if (lives > 0) {
                restartGame();
            } else {
                timer.stop();
            }
        }
    }

    private void checkCollisions() {
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - Ball.DIAMETER) {
            ball.bounceX();
        }
        if (ball.positionY <= 0) {
            ball.bounceY();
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
    }

    private void restartGame() {
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
        // Add test cases here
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
        } else if (key == KeyEvent.VK_RIGHT) {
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
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run tests after setting up the game
    }

    class Brick {
        static final int WIDTH = 75;
        static final int HEIGHT = 20;
        int positionX;
        int positionY;
        boolean isBroken;

        Brick(int x, int y) {
            positionX = x;
            positionY = y;
            isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, WIDTH, HEIGHT);
        }
    }

    class Paddle {
        static final int WIDTH = 100;
        static final int HEIGHT = 10;
        int positionX;
        int positionY;

        Paddle(int x, int y) {
            positionX = x;
            positionY = y;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - WIDTH) {
                positionX += 10;
            }
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, WIDTH, HEIGHT);
        }
    }

    class Ball {
        static final int DIAMETER = 20;
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = 2;
            velocityY = -2;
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

        boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }

        boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.getBounds());
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, DIAMETER, DIAMETER);
        }
    }
}