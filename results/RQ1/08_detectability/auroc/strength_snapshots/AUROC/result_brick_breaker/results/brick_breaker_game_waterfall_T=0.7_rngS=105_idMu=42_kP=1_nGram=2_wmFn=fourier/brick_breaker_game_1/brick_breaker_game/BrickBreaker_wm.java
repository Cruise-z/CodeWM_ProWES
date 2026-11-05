package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_DIAMETER = 20;
    private static final int BRICK_WIDTH = 50;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROW_COUNT = 5;
    private static final int COLUMN_COUNT = 10;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);

        for (int i = 0; i < ROW_COUNT; i++) {
            for (int j = 0; j < COLUMN_COUNT; j++) {
                bricks.add(new Brick(j * (BRICK_WIDTH + 5) + 30, i * (BRICK_HEIGHT + 5) + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (lives > 0) {
            g.setColor(Color.BLUE);
            g.fillRect(paddle.positionX, HEIGHT - PADDLE_HEIGHT, PADDLE_WIDTH, PADDLE_HEIGHT);

            g.setColor(Color.RED);
            g.fillOval(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER);

            g.setColor(Color.GREEN);
            for (Brick brick : bricks) {
                if (!brick.isBroken) {
                    g.fillRect(brick.x, brick.y, BRICK_WIDTH, BRICK_HEIGHT);
                }
            }

            g.setColor(Color.BLACK);
            g.drawString("Score: " + score, 10, 20);
            g.drawString("Lives: " + lives, WIDTH - 60, 20);
        } else {
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            g.drawString("Press Enter to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 50);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        if (lives > 0) {
            ball.move();
        }
    }

    private void checkCollisions() {
        if (ball.positionY + ball.velocityY < 0 || ball.positionY + ball.velocityY + BALL_DIAMETER > HEIGHT) {
            ball.bounce('y');
        }
        if (ball.positionX + ball.velocityX < 0 || ball.positionX + ball.velocityX + BALL_DIAMETER > WIDTH) {
            ball.bounce('x');
        }
        if (ball.positionY + ball.velocityY + BALL_DIAMETER > HEIGHT - PADDLE_HEIGHT && 
            ball.positionX + ball.velocityX + BALL_DIAMETER > paddle.positionX &&
            ball.positionX + ball.velocityX < paddle.positionX + PADDLE_WIDTH) {
            ball.bounce('y');
        }
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionY + ball.velocityY + BALL_DIAMETER > brick.y &&
                ball.positionY + ball.velocityY < brick.y + BRICK_HEIGHT &&
                ball.positionX + ball.velocityX + BALL_DIAMETER > brick.x &&
                ball.positionX + ball.velocityX < brick.x + BRICK_WIDTH) {
                brick.breakBrick();
                ball.bounce('y');
                score += 10;
            }
        }
        if (ball.positionY + ball.velocityY + BALL_DIAMETER > HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
            } else {
                ball.resetPosition();
            }
        }
    }

    private void restartGame() {
        initializeGame();
        timer.start();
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
        if (key == KeyEvent.VK_ENTER && lives == 0) {
            restartGame();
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
        int x;
        int y;
        boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        int positionX;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 20;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 20;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = 2;
            this.velocityY = 2;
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

        public void resetPosition() {
            positionX = WIDTH / 2 - BALL_DIAMETER / 2;
            positionY = HEIGHT / 2 - BALL_DIAMETER / 2;
        }
    }
}