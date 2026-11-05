package com.example.games;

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
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private boolean isGameOver;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(400, 600));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        createBricks();
        paddle = new Paddle();
        ball = new Ball();

        timer = new Timer(10, this);
        timer.start();
    }

    private void createBricks() {
        bricks.clear();
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 10; j++) {
                bricks.add(new Brick(j * 40 + 30, i * 20 + 50));
            }
        }
    }

    public void startGame() {
        if (isGameOver) {
            restartGame();
        }
        isGameOver = false;
        timer.start();
    }

    public void updateGame() {
        if (!isGameOver) {
            paddle.update();
            ball.move();

            if (ball.getY() > getHeight()) {
                lives--;
                if (lives == 0) {
                    isGameOver = true;
                    timer.stop();
                } else {
                    ball.reset();
                }
            }

            checkCollisions();
        }
    }

    public void drawGame() {
        if (isGameOver) {
            Graphics g = getGraphics();
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Game Over! Press Enter to Restart", 50, getHeight() / 2);
            return;
        }

        super.paintComponent(getGraphics());
        Graphics g = getGraphics();
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 20, 20);
        g.drawString("Lives: " + lives, 20, 40);

        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                brick.draw(g);
            }
        }

        paddle.draw(g);
        ball.draw(g);
    }

    public void checkCollisions() {
        Rectangle ballBounds = ball.getBounds();
        Rectangle paddleBounds = paddle.getBounds();

        if (ballBounds.intersects(paddleBounds)) {
            ball.bounce(Paddle.DIRECTION_UP);
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                Rectangle brickBounds = brick.getBounds();
                if (ballBounds.intersects(brickBounds)) {
                    brick.breakBrick();
                    score += 10;
                    ball.bounce(Brick.getCollisionDirection(ballBounds, brickBounds));
                }
            }
        }
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        createBricks();
        paddle.reset();
        ball.reset();
        isGameOver = false;
    }

    public void runTests() {
        // Self-test logic can be added here
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        drawGame();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
        if (e.getKeyCode() == KeyEvent.VK_ENTER && isGameOver) {
            startGame();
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
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private class Brick {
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

        public Rectangle getBounds() {
            return new Rectangle(x, y, 35, 15);
        }

        public void draw(Graphics g) {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, 35, 15);
        }

        public static String getCollisionDirection(Rectangle ballBounds, Rectangle brickBounds) {
            int ballTop = ballBounds.y;
            int ballBottom = ballBounds.y + ballBounds.height;
            int ballLeft = ballBounds.x;
            int ballRight = ballBounds.x + ballBounds.width;

            int brickTop = brickBounds.y;
            int brickBottom = brickBounds.y + brickBounds.height;
            int brickLeft = brickBounds.x;
            int brickRight = brickBounds.x + brickBounds.width;

            if (ballLeft <= brickRight && ballRight >= brickLeft) {
                if (ballTop <= brickBottom && ballTop >= brickTop) {
                    return Paddle.DIRECTION_UP;
                }
                if (ballBottom >= brickTop && ballBottom <= brickBottom) {
                    return Paddle.DIRECTION_DOWN;
                }
            }

            if (ballTop <= brickBottom && ballBottom >= brickTop) {
                if (ballLeft <= brickRight && ballLeft >= brickLeft) {
                    return Paddle.DIRECTION_LEFT;
                }
                if (ballRight >= brickLeft && ballRight <= brickRight) {
                    return Paddle.DIRECTION_RIGHT;
                }
            }

            return Paddle.DIRECTION_UP;
        }
    }

    private class Paddle {
        public static final String DIRECTION_UP = "UP";
        public static final String DIRECTION_DOWN = "DOWN";
        public static final String DIRECTION_LEFT = "LEFT";
        public static final String DIRECTION_RIGHT = "RIGHT";

        private int positionX;
        private int width = 100;
        private int height = 15;
        private int velocityX = 0;

        public Paddle() {
            positionX = getWidth() / 2 - width / 2;
        }

        public void reset() {
            positionX = getWidth() / 2 - width / 2;
        }

        public void update() {
            positionX += velocityX;
            if (positionX < 0) {
                positionX = 0;
            }
            if (positionX > getWidth() - width) {
                positionX = getWidth() - width;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, getHeight() - height - 20, width, height);
        }

        public void moveLeft() {
            velocityX = -5;
        }

        public void moveRight() {
            velocityX = 5;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, getHeight() - height - 20, width, height);
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX = 2;
        private int velocityY = -2;
        private int diameter = 20;

        public Ball() {
            reset();
        }

        public void reset() {
            positionX = getWidth() / 2 - diameter / 2;
            positionY = getHeight() - 60;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce(String direction) {
            switch (direction) {
                case Paddle.DIRECTION_UP:
                    velocityY = -Math.abs(velocityY);
                    break;
                case Paddle.DIRECTION_DOWN:
                    velocityY = Math.abs(velocityY);
                    break;
                case Paddle.DIRECTION_LEFT:
                    velocityX = -Math.abs(velocityX);
                    break;
                case Paddle.DIRECTION_RIGHT:
                    velocityX = Math.abs(velocityX);
                    break;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, diameter, diameter);
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, diameter, diameter);
        }
    }
}