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
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROW_COUNT = 5;
    private static final int COL_COUNT = 10;
    private static final int DELAY = 10;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        createBricks();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        for (int i = 0; i < ROW_COUNT; i++) {
            for (int j = 0; j < COL_COUNT; j++) {
                int x = j * (BRICK_WIDTH + 5) + 30;
                int y = i * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT));
            }
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (lives == 0) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", (WIDTH - g.getFontMetrics().stringWidth("Game Over")) / 2, HEIGHT / 2);
            return;
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("You Win!", (WIDTH - g.getFontMetrics().stringWidth("You Win!")) / 2, HEIGHT / 2);
            return;
        }

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 20, 20);
        g.drawString("Lives: " + lives, WIDTH - 100, 20);

        paddle.draw(g);
        ball.draw(g);

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                brick.draw(g);
            }
        }
    }

    private void updateGame() {
        ball.move();

        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
            } else {
                restartGame();
            }
        }
    }

    private void checkCollisions() {
        if (ball.intersects(paddle)) {
            ball.bounce(Paddle.DIRECTION_UP);
        }

        for (Brick brick : bricks) {
            if (brick.isBroken()) {
                continue;
            }
            if (ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounce(Brick.getCollisionDirection(ball, brick));
            }
        }
    }

    private void restartGame() {
        paddle.setPositionX((WIDTH - PADDLE_WIDTH) / 2);
        ball.setPosition(WIDTH / 2, HEIGHT / 2);
    }

    public void runTests() {
        // Placeholder for any self-tests
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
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
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    private class Brick {
        private int x, y, width, height;
        private boolean isBroken;

        public Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, width, height);
        }

        public static String getCollisionDirection(Ball ball, Brick brick) {
            int ballTop = ball.getPositionY();
            int ballBottom = ballTop + ball.getSize();
            int ballLeft = ball.getPositionX();
            int ballRight = ballLeft + ball.getSize();

            int brickTop = brick.y;
            int brickBottom = brickTop + brick.height;
            int brickLeft = brick.x;
            int brickRight = brick.x + brick.width;

            if (ballBottom <= brickTop + 1 || ballTop >= brickBottom - 1) {
                return Ball.DIRECTION_UP;
            } else if (ballRight <= brickLeft + 1 || ballLeft >= brickRight - 1) {
                return Ball.DIRECTION_LEFT;
            }
            return "";
        }
    }

    private class Paddle {
        private int positionX;
        private int positionY;
        private int width;
        private int height;
        private int velocityX = 10;

        public static final String DIRECTION_LEFT = "LEFT";
        public static final String DIRECTION_RIGHT = "RIGHT";

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.width = PADDLE_WIDTH;
            this.height = PADDLE_HEIGHT;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= velocityX;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - width) {
                positionX += velocityX;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, width, height);
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, positionY, width, height);
        }

        public void setPositionX(int positionX) {
            this.positionX = positionX;
        }
    }

    private class Ball {
        private int positionX, positionY;
        private int velocityX = 2;
        private int velocityY = 2;
        private int size;

        public static final String DIRECTION_UP = "UP";
        public static final String DIRECTION_DOWN = "DOWN";
        public static final String DIRECTION_LEFT = "LEFT";
        public static final String DIRECTION_RIGHT = "RIGHT";

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.size = BALL_SIZE;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;

            if (positionX <= 0 || positionX >= WIDTH - size) {
                velocityX = -velocityX;
            }
            if (positionY <= 0) {
                velocityY = -velocityY;
            }
        }

        public void bounce(String direction) {
            switch (direction) {
                case DIRECTION_UP:
                    velocityY = -Math.abs(velocityY);
                    break;
                case DIRECTION_DOWN:
                    velocityY = Math.abs(velocityY);
                    break;
                case DIRECTION_LEFT:
                    velocityX = -Math.abs(velocityX);
                    break;
                case DIRECTION_RIGHT:
                    velocityX = Math.abs(velocityX);
                    break;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, size, size);
        }

        public boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.getBounds());
        }

        public boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, size, size);
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void setPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public int getSize() {
            return size;
        }
    }
}