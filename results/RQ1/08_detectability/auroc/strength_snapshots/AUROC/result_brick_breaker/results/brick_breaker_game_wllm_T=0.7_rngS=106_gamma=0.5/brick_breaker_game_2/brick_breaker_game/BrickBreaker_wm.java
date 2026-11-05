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
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private boolean isGameOver;
    private boolean isGameWon;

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
        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH, i * BRICK_HEIGHT));
            }
        }
        isGameOver = false;
        isGameWon = false;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
        if (isGameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", WIDTH / 2 - 80, HEIGHT / 2);
        } else if (isGameWon) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("You Won!", WIDTH / 2 - 80, HEIGHT / 2);
        }
    }

    public void startGame() {
        initializeGame();
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
        repaint();
    }

    public void drawGame(Graphics g) {
        paddle.draw(g);
        ball.draw(g);
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    public void checkCollisions() {
        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_SIZE) {
            ball.bounceHorizontal();
        }
        if (ball.positionY <= 0) {
            ball.bounceVertical();
        }
        if (ball.positionY >= HEIGHT) {
            lives--;
            if (lives > 0) {
                ball.resetPosition();
            } else {
                gameOver();
            }
        }

        // Check collision with paddle
        if (ball.positionY >= HEIGHT - PADDLE_HEIGHT - BALL_SIZE &&
            ball.positionX + BALL_SIZE >= paddle.positionX &&
            ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounceVertical();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionY + BALL_SIZE >= brick.y &&
                ball.positionY <= brick.y + BRICK_HEIGHT &&
                ball.positionX + BALL_SIZE >= brick.x &&
                ball.positionX <= brick.x + BRICK_WIDTH) {
                brick.breakBrick();
                score += 10;
                ball.bounceVertical();
                checkWinCondition();
            }
        }
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Placeholder for running tests
    }

    private void gameOver() {
        timer.stop();
        isGameOver = true;
    }

    private void checkWinCondition() {
        boolean allBricksBroken = true;
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                allBricksBroken = false;
                break;
            }
        }
        if (allBricksBroken) {
            timer.stop();
            isGameWon = true;
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        } else if (key == KeyEvent.VK_R && (isGameOver || isGameWon)) {
            restartGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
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
        int x;
        int y;
        boolean isBroken;

        Brick(int x, int y) {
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
        }
    }

    class Paddle {
        int positionX;
        int positionY;

        Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 15;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 15;
            }
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 2;
            this.velocityY = -2;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceHorizontal() {
            velocityX = -velocityX;
        }

        public void bounceVertical() {
            velocityY = -velocityY;
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = -2;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }
    }
}