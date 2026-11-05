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
        int padding = 5;
        int startX = (WIDTH - (cols * (brickWidth + padding))) / 2;
        int startY = 30;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x = startX + col * (brickWidth + padding);
                int y = startY + row * (brickHeight + padding);
                bricks.add(new Brick(x, y, brickWidth, brickHeight));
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
            g.setColor(Color.WHITE);
            g.setFont(new Font("Verdana", Font.BOLD, 20));
            g.drawString("Game Over", WIDTH / 2 - 40, HEIGHT / 2);
            return;
        }

        if (bricks.isEmpty()) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Verdana", Font.BOLD, 20));
            g.drawString("You Win!", WIDTH / 2 - 40, HEIGHT / 2);
            return;
        }

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 20, 20);

        g.setColor(Color.BLUE);
        g.fillRect(paddle.positionX, HEIGHT - 30, Paddle.WIDTH, Paddle.HEIGHT);

        g.setColor(Color.RED);
        g.fillOval(ball.positionX, ball.positionY, Ball.SIZE, Ball.SIZE);

        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.GREEN);
                g.fillRect(brick.x, brick.y, brick.width, brick.height);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        ball.move();

        if (ball.positionX <= 0 || ball.positionX >= WIDTH - Ball.SIZE) {
            ball.bounceHorizontal();
        }
        if (ball.positionY <= 0) {
            ball.bounceVertical();
        }
        if (ball.positionY >= HEIGHT - Ball.SIZE) {
            lives--;
            if (lives > 0) {
                restartGame();
            } else {
                timer.stop();
            }
        }

        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.positionY + Ball.SIZE >= HEIGHT - 30 && ball.positionX + Ball.SIZE >= paddle.positionX &&
                ball.positionX <= paddle.positionX + Paddle.WIDTH) {
            ball.bounceVertical();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionX + Ball.SIZE >= brick.x && ball.positionX <= brick.x + brick.width &&
                    ball.positionY + Ball.SIZE >= brick.y && ball.positionY <= brick.y + brick.height) {
                brick.breakBrick();
                ball.bounceVertical();
                score += 5;
            }
        }
    }

    private void restartGame() {
        ball = new Ball();
    }

    public void startGame() {
        JFrame frame = new JFrame("Brick Breaker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if (key == KeyEvent.VK_LEFT) {
                paddle.moveLeft();
            }

            if (key == KeyEvent.VK_RIGHT) {
                paddle.moveRight();
            }
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            BrickBreaker game = new BrickBreaker();
            game.startGame();
        });
    }

    private static class Brick {
        int x;
        int y;
        int width;
        int height;
        boolean isBroken;

        Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }
    }

    private static class Paddle {
        static final int WIDTH = 60;
        static final int HEIGHT = 10;
        int positionX;

        Paddle() {
            positionX = (WIDTH - WIDTH) / 2;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - WIDTH) {
                positionX += 10;
            }
        }
    }

    private static class Ball {
        static final int SIZE = 10;
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = -2;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounceHorizontal() {
            velocityX = -velocityX;
        }

        void bounceVertical() {
            velocityY = -velocityY;
        }
    }
}