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
        int brickWidth = 75;
        int brickHeight = 20;
        int rows = 5;
        int cols = WIDTH / brickWidth;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                bricks.add(new Brick(col * brickWidth, row * brickHeight + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        drawPaddle(g);
        drawBall(g);
        drawBricks(g);
        drawScoreAndLives(g);
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, getHeight() - 50, 100, 10);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.positionX, ball.positionY, 20, 20);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), 75, 20);
            }
        }
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
        if (lives <= 0) {
            restartGame();
        }
    }

    private void checkCollisions() {
        checkBallWallCollision();
        checkBallPaddleCollision();
        checkBallBrickCollision();
    }

    private void checkBallWallCollision() {
        if (ball.positionX <= 0 || ball.positionX >= getWidth() - 20) {
            ball.bounce(true, false);
        }
        if (ball.positionY <= 0) {
            ball.bounce(false, true);
        }
        if (ball.positionY >= getHeight()) {
            lives--;
            ball.resetPosition();
        }
    }

    private void checkBallPaddleCollision() {
        if (ball.positionY + 20 >= getHeight() - 50 &&
            ball.positionX + 20 >= paddle.positionX &&
            ball.positionX <= paddle.positionX + 100) {
            ball.bounce(false, true);
        }
    }

    private void checkBallBrickCollision() {
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounce(false, true);
                break;
            }
        }
    }

    private void restartGame() {
        score = 0;
        lives = 3;
        createBricks();
        paddle.resetPosition();
        ball.resetPosition();
    }

    public void startGame() {
        JFrame frame = new JFrame("Brick Breaker Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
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

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BrickBreaker game = new BrickBreaker();
            game.startGame();
        });
    }

    class Brick {
        private int x;
        private int y;
        boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean intersects(Ball ball) {
            return ball.positionX + 20 > x && ball.positionX < x + 75 &&
                   ball.positionY + 20 > y && ball.positionY < y + 20;
        }
    }

    class Paddle {
        int positionX;
        private static final int WIDTH = 100;
        private static final int STEP = 20;

        public Paddle(int x, int y) {
            this.positionX = x;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= STEP;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - WIDTH) {
                positionX += STEP;
            }
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
        }
    }

    class Ball {
        int positionX;
        int positionY;
        private int velocityX = 2;
        private int velocityY = 2;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce(boolean horizontal, boolean vertical) {
            if (horizontal) {
                velocityX = -velocityX;
            }
            if (vertical) {
                velocityY = -velocityY;
            }
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
        }
    }
}