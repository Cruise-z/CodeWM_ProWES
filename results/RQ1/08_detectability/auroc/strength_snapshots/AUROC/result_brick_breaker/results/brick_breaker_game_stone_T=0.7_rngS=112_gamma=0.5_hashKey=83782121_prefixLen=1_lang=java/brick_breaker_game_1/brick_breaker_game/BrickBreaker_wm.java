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
        int cols = 6;
        int startX = (WIDTH - (cols * brickWidth)) / 2;
        int startY = 30;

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
            drawObjects(g);
        }
    }

    private void drawObjects(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), paddle.getPositionY(), Paddle.WIDTH, Paddle.HEIGHT);

        g.setColor(Color.YELLOW);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), Ball.SIZE, Ball.SIZE);

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), Brick.WIDTH, Brick.HEIGHT);
            }
        }

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, 10, 40);
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (WIDTH - metr.stringWidth(msg)) / 2, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
        paddle.updatePosition();
    }

    private void checkCollisions() {
        if (ball.getPositionY() >= HEIGHT - Ball.SIZE) {
            lives--;
            if (lives > 0) {
                ball.reset();
            } else {
                timer.stop();
            }
        }

        if (ball.getPositionY() <= 0) {
            ball.bounceY();
        }

        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - Ball.SIZE) {
            ball.bounceX();
        }

        if (ball.intersects(paddle)) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (brick.intersects(ball) && !brick.isBroken()) {
                brick.breakBrick();
                ball.bounceY();
                score += 10;
            }
        }
    }

    private void restartGame() {
        score = 0;
        lives = 3;
        bricks.clear();
        addBricks();
        paddle.reset();
        ball.reset();
        timer.start();
    }

    private void runTests() {
        // Placeholder for tests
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

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            paddle.keyPressed(e);
        }

        @Override
        public void keyReleased(KeyEvent e) {
            paddle.keyReleased(e);
        }
    }

    class Brick {
        private static final int WIDTH = 40;
        private static final int HEIGHT = 15;
        private int x;
        private int y;
        private boolean isBroken;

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

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, WIDTH, HEIGHT);
        }

        public boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
        }
    }

    class Paddle {
        private static final int WIDTH = 60;
        private static final int HEIGHT = 10;
        private int positionX;
        private int positionY;
        private int dx;

        public Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.dx = 0;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void moveLeft() {
            dx = -2;
        }

        public void moveRight() {
            dx = 2;
        }

        public void updatePosition() {
            positionX += dx;

            if (positionX <= 0) {
                positionX = 0;
            }

            if (positionX >= WIDTH - WIDTH) {
                positionX = WIDTH - WIDTH;
            }
        }

        public void reset() {
            positionX = WIDTH / 2 - WIDTH / 2;
            dx = 0;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, WIDTH, HEIGHT);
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

            if (key == KeyEvent.VK_LEFT) {
                dx = 0;
            }

            if (key == KeyEvent.VK_RIGHT) {
                dx = 0;
            }
        }
    }

    class Ball {
        private static final int SIZE = 10;
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 1;
            this.velocityY = -1;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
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

        public void reset() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 1;
            velocityY = -1;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, SIZE, SIZE);
        }

        public boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.getBounds());
        }
    }
}