package com.example.games;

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
    private static final int BALL_SPEED = 3;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;

    private Timer timer;
    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public BrickBreaker() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        initializeGame();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2, BALL_SPEED);

        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH + 30, row * BRICK_HEIGHT + 50));
            }
        }

        timer = new Timer(10, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        g.setColor(Color.BLUE);
        paddle.draw(g);

        g.setColor(Color.GREEN);
        ball.draw(g);

        g.setColor(Color.RED);
        for (Brick brick : bricks) {
            brick.draw(g);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 50, 30);
        g.drawString("Lives: " + lives, WIDTH - 150, 30);

        if (lives == 0) {
            g.setColor(Color.YELLOW);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.YELLOW);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();
        ball.bounce();

        if (ball.positionY > HEIGHT) {
            lives--;
            restartGame();
        }

        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.positionY + BALL_DIAMETER >= paddle.positionY &&
                ball.positionY + BALL_DIAMETER <= paddle.positionY + PADDLE_HEIGHT &&
                ball.positionX + BALL_DIAMETER >= paddle.positionX &&
                ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.velocityY = -ball.velocityY;
        }

        for (Brick brick : bricks) {
            if (brick.isBroken) continue;

            if (ball.positionY + BALL_DIAMETER >= brick.positionY &&
                    ball.positionY <= brick.positionY + BRICK_HEIGHT &&
                    ball.positionX + BALL_DIAMETER >= brick.positionX &&
                    ball.positionX <= brick.positionX + BRICK_WIDTH) {
                ball.bounce();
                brick.breakBrick();
                score += 10;
            }
        }

        bricks.removeIf(brick -> brick.isBroken);
    }

    private void restartGame() {
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2, BALL_SPEED);
    }

    public void runTests() {
        // Implement test cases here
        System.out.println("Running tests...");
        // Example test case
        assert (new Ball(10, 10, 1).positionX == 10);
        System.out.println("All tests passed.");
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
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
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

        game.runTests();
    }

    class Brick {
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

        void draw(Graphics g) {
            if (!isBroken) {
                g.fillRect(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    class Paddle {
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
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 10;
            }
        }

        void draw(Graphics g) {
            g.fillRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int x, int y, int speed) {
            positionX = x;
            positionY = y;
            velocityX = speed;
            velocityY = -speed;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce() {
            if (positionX <= 0 || positionX + BALL_DIAMETER >= WIDTH) {
                velocityX = -velocityX;
            }
            if (positionY <= 0) {
                velocityY = -velocityY;
            }
        }

        void draw(Graphics g) {
            g.fillOval(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }
    }
}