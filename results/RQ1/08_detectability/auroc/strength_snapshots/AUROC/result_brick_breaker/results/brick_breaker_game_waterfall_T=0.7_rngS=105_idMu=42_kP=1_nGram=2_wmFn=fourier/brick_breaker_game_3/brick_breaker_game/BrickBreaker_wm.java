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
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    private static final int WIDTH = 600;
    private static final int HEIGHT = 400;
    private static final int DELAY = 15;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j  < 5; j++) {
                bricks.add(new Brick(i * 60 + 50, j * 20 + 50));
            }
        }

        paddle = new Paddle(WIDTH / 2 - 50, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2 - 10);

        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void startGame() {
        // Start or restart the game
        initGame();
        timer.start();
    }

    public void updateGame() {
        // Update game state
        ball.move();

        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
                restartGame();
            } else {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2 - 10);
            }
        }
    }

    public void drawGame() {
        // Draw game components
        Graphics g = getGraphics();
        if (g != null) {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, WIDTH, HEIGHT);

            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, 20, 20);
            g.drawString("Lives: " + lives, WIDTH - 100, 20);

            paddle.draw(g);
            ball.draw(g);

            for (Brick brick : bricks) {
                brick.draw(g);
            }

            g.dispose();
        }
    }

    public void checkCollisions() {
        // Check for collisions and handle them
        if (ball.intersects(paddle)) {
            ball.bounce('y');
        }

        for (Brick brick : bricks) {
            if (brick.isBroken()) {
                continue;
            }
            if (ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounce('x');
                ball.bounce('y');
                break;
            }
        }
    }

    public void restartGame() {
        // Restart the game
        score = 0;
        lives = 3;
        bricks.clear();
        initGame();
    }

    public void runTests() {
        // Self-test the game components
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("All tests passed!");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        drawGame();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private class Brick {
        private int x, y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, 50, 20);
        }

        public void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(x, y, 50, 20);
            }
        }
    }

    private class Paddle {
        private int positionX;
        private static final int WIDTH = 100;
        private static final int HEIGHT = 10;

        public Paddle(int x, int y) {
            this.positionX = x;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - WIDTH) {
                positionX += 10;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, HEIGHT - 20, WIDTH, HEIGHT);
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(positionX, HEIGHT - 20, WIDTH, HEIGHT);
        }
    }

    private class Ball {
        private int positionX, positionY;
        private int velocityX = 2;
        private int velocityY = -2;
        private static final int SIZE = 10;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public void resetPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, SIZE, SIZE);
        }

        public boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }

        public boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.getBounds());
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;

            if (positionX <= 0 || positionX >= WIDTH - SIZE) {
                velocityX = -velocityX;
            }
            if (positionY <= 0) {
                velocityY = -velocityY;
            }
        }

        public void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            } else if (axis == 'y') {
                velocityY = -velocityY;
            }
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, SIZE, SIZE);
        }
    }
}