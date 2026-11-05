package com.example.games;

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
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROW_COUNT = 5;
    private static final int COL_COUNT = 10;
    private static final int DELAY = 10;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private boolean inGame;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        addKeyListener(this);
        setFocusable(true);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);

        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        createBricks();
        inGame = true;

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        for (int row = 0; row < ROW_COUNT; row++) {
            for (int col = 0; col < COL_COUNT; col++) {
                int x = col * (BRICK_WIDTH + 5) + 30;
                int y = row * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(x, y));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
        Toolkit.getDefaultToolkit().sync();
    }

    private void drawGame(Graphics g) {
        if (inGame) {
            g.setColor(Color.BLUE);
            g.fillRect(paddle.positionX, getHeight() - PADDLE_HEIGHT, PADDLE_WIDTH, PADDLE_HEIGHT);

            g.setColor(Color.RED);
            g.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

            g.setColor(Color.GREEN);
            for (Brick brick : bricks) {
                if (!brick.isBroken) {
                    g.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
                }
            }

            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, 20, 20);
            g.drawString("Lives: " + lives, WIDTH - 80, 20);
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = this.getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (WIDTH - metr.stringWidth(msg)) / 2, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            updateGame();
        }
        repaint();
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        // Check ball collision with top wall
        if (ball.positionY <= 0) {
            ball.bounceY();
        }
        // Check ball collision with left and right walls
        if (ball.positionX <= 0 || ball.positionX >= getWidth() - BALL_SIZE) {
            ball.bounceX();
        }
        // Check ball collision with bottom
        if (ball.positionY >= getHeight() - BALL_SIZE) {
            lives--;
            if (lives == 0) {
                inGame = false;
            }
            ball.resetPosition();
            paddle.resetPosition();
        }
        // Check ball collision with paddle
        if (ball.positionY >= getHeight() - PADDLE_HEIGHT - BALL_SIZE &&
            ball.positionX + BALL_SIZE >= paddle.positionX &&
            ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounceY();
        }
        // Check ball collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.isBroken = true;
                score += 10;
                ball.bounceY();
                if (score == ROW_COUNT * COL_COUNT * 10) {
                    inGame = false;
                }
            }
        }
    }

    private void restartGame() {
        score = 0;
        lives = 3;
        bricks.clear();
        createBricks();
        paddle.resetPosition();
        ball.resetPosition();
        inGame = true;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        } else if (key == KeyEvent.VK_SPACE && !inGame) {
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
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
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

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    class Paddle {
        int positionX;
        private final int speed = 15;

        Paddle(int x, int y) {
            positionX = x;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= speed;
            }
        }

        void moveRight() {
            if (positionX < getWidth() - PADDLE_WIDTH) {
                positionX += speed;
            }
        }

        void resetPosition() {
            positionX = WIDTH / 2;
        }
    }

    class Ball {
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

        void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
        }

        boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_SIZE, BALL_SIZE);
        }
    }
}