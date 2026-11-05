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
        addKeyListener(new TAdapter());
        setFocusable(true);
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));

        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle();
        ball = new Ball();

        initBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initBricks() {
        int rows = 5;
        int cols = 6;
        int brickWidth = 40;
        int brickHeight = 15;
        int startX = (WIDTH - cols * brickWidth) / 2;
        int startY = 30;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                bricks.add(new Brick(startX + j * brickWidth, startY + i * brickHeight));
            }
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (lives > 0) {
            drawObjects(g);
        } else {
            gameOver(g);
        }
    }

    private void drawObjects(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(paddle.getPositionX(), HEIGHT - 30, Paddle.WIDTH, Paddle.HEIGHT);

        g.setColor(Color.RED);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), Ball.SIZE, Ball.SIZE);

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.GREEN);
                g.fillRect(brick.getX(), brick.getY(), Brick.WIDTH, Brick.HEIGHT);
            }
        }

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 60, 20);
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 20));
        FontMetrics fm = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - fm.stringWidth("Game Over")) / 2, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
        paddle.update();
    }

    private void checkCollisions() {
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - Ball.SIZE) {
            ball.bounceX();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceY();
        }
        if (ball.getPositionY() >= HEIGHT - Ball.SIZE) {
            lives--;
            if (lives > 0) {
                ball.resetPosition();
            }
        }

        if (paddle.getBounds().intersects(ball.getBounds())) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken() && brick.getBounds().intersects(ball.getBounds())) {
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
        initBricks();
        ball.resetPosition();
        paddle.resetPosition();
        timer.start();
    }

    private void runTests() {
        // Placeholder for tests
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

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Brick Breaker");
            BrickBreaker game = new BrickBreaker();
            frame.add(game);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    class Brick {
        public static final int WIDTH = 40;
        public static final int HEIGHT = 15;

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
    }

    class Paddle {
        public static final int WIDTH = 60;
        public static final int HEIGHT = 10;

        private int positionX;
        private int velocityX;

        public Paddle() {
            positionX = WIDTH / 2 - WIDTH / 2;
            velocityX = 0;
        }

        public int getPositionX() {
            return positionX;
        }

        public void move() {
            positionX += velocityX;
            if (positionX <= 0) {
                positionX = 0;
            }
            if (positionX >= WIDTH - WIDTH) {
                positionX = WIDTH - WIDTH;
            }
        }

        public void update() {
            move();
        }

        public void resetPosition() {
            positionX = WIDTH / 2 - WIDTH / 2;
        }

        public void moveLeft() {
            velocityX = -2;
        }

        public void moveRight() {
            velocityX = 2;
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
                velocityX = 0;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, HEIGHT - 30, WIDTH, HEIGHT);
        }
    }

    class Ball {
        public static final int SIZE = 10;

        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball() {
            positionX = WIDTH / 2 - SIZE / 2;
            positionY = HEIGHT / 2 - SIZE / 2;
            velocityX = 1;
            velocityY = -1;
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

        public void resetPosition() {
            positionX = WIDTH / 2 - SIZE / 2;
            positionY = HEIGHT / 2 - SIZE / 2;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, SIZE, SIZE);
        }
    }
}