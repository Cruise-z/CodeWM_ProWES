package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener {

    private static final int WIDTH = 300;
    private static final int HEIGHT = 400;
    private static final int DELAY = 15;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);

        bricks = new ArrayList<>();
        addBricks();

        paddle = new Paddle(WIDTH / 2 - 30, HEIGHT - 30);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        timer = new Timer(DELAY, this);
        timer.start();

        addKeyListener(new TAdapter());
    }

    private void addBricks() {
        int brickWidth = 40;
        int brickHeight = 15;
        int rows = 5;
        int cols = 7;
        int startX = (WIDTH - (cols * brickWidth)) / 2;
        int startY = 50;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                bricks.add(new Brick(startX + j * brickWidth, startY + i * brickHeight));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (lives == 0) {
            gameOver(g);
        } else {
            drawBricks(g);
            drawPaddle(g);
            drawBall(g);
            drawScore(g);
        }
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.getX(), ball.getY(), ball.getDiameter(), ball.getDiameter());
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Score: " + score, 10, 20);
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Verdana", Font.BOLD, 20));
        g.drawString("Game Over", WIDTH / 2 - 50, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        paddle.update();
        ball.move();
    }

    private void checkCollisions() {
        if (ball.getY() >= HEIGHT - ball.getDiameter()) {
            lives--;
            if (lives > 0) {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            }
        }

        if (ball.getX() <= 0 || ball.getX() >= WIDTH - ball.getDiameter()) {
            ball.reverseX();
        }

        if (ball.getY() <= 0) {
            ball.reverseY();
        }

        if (paddle.getBounds().intersects(ball.getBounds())) {
            ball.reverseY();
        }

        for (Brick brick : bricks) {
            if (brick.getBounds().intersects(ball.getBounds()) && !brick.isBroken()) {
                brick.breakBrick();
                ball.reverseY();
                score += 5;
            }
        }
    }

    private void restartGame() {
        score = 0;
        lives = 3;
        bricks.clear();
        addBricks();
        paddle.resetPosition(WIDTH / 2 - 30, HEIGHT - 30);
        ball.resetPosition(WIDTH / 2, HEIGHT / 2);
    }

    public void runTests() {
        // Placeholder for tests
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyReleased(KeyEvent e) {
            paddle.keyReleased(e);
        }

        @Override
        public void keyPressed(KeyEvent e) {
            paddle.keyPressed(e);
        }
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
        private static final int BRICK_WIDTH = 40;
        private static final int BRICK_HEIGHT = 15;
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return BRICK_WIDTH;
        }

        public int getHeight() {
            return BRICK_HEIGHT;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    class Paddle {
        private static final int PADDLE_WIDTH = 60;
        private static final int PADDLE_HEIGHT = 10;
        private int x;
        private int y;
        private int dx;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
            this.dx = 0;
        }

        public void move() {
            if (x >= 0 && x <= WIDTH - PADDLE_WIDTH) {
                x += dx;
            }
        }

        public void moveLeft() {
            dx = -2;
        }

        public void moveRight() {
            dx = 2;
        }

        public void stopMoving() {
            dx = 0;
        }

        public void update() {
            move();
        }

        public void resetPosition(int x, int y) {
            this.x = x;
            this.y = y;
            dx = 0;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return PADDLE_WIDTH;
        }

        public int getHeight() {
            return PADDLE_HEIGHT;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        private class PaddleKeyAdapter extends KeyAdapter {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();

                if (key == KeyEvent.VK_LEFT) {
                    moveLeft();
                }

                if (key == KeyEvent.VK_RIGHT) {
                    moveRight();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                int key = e.getKeyCode();

                if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT) {
                    stopMoving();
                }
            }
        }

        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if (key == KeyEvent.VK_LEFT) {
                moveLeft();
            }

            if (key == KeyEvent.VK_RIGHT) {
                moveRight();
            }
        }

        public void keyReleased(KeyEvent e) {
            int key = e.getKeyCode();

            if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT) {
                stopMoving();
            }
        }
    }

    class Ball {
        private static final int BALL_DIAMETER = 10;
        private int x;
        private int y;
        private int dx;
        private int dy;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
            this.dx = 1;
            this.dy = -1;
        }

        public void move() {
            x += dx;
            y += dy;
        }

        public void bounce() {
            dx = -dx;
            dy = -dy;
        }

        public void reverseX() {
            dx = -dx;
        }

        public void reverseY() {
            dy = -dy;
        }

        public void resetPosition(int x, int y) {
            this.x = x;
            this.y = y;
            dx = 1;
            dy = -1;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getDiameter() {
            return BALL_DIAMETER;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BALL_DIAMETER, BALL_DIAMETER);
        }
    }
}