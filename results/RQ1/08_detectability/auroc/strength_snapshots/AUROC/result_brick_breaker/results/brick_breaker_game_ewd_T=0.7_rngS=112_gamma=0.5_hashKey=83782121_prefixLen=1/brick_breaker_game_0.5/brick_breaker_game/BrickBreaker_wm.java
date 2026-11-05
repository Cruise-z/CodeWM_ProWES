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

    private Timer timer;
    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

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
        if (lives == 0) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Verdana", Font.BOLD, 20));
            g.drawString("Game Over", WIDTH / 2 - 50, HEIGHT / 2);
        } else {
            drawScore(g);
            drawLives(g);
            drawPaddle(g);
            drawBall(g);
            drawBricks(g);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Score: " + score, 10, 20);
    }

    private void drawLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Lives: " + lives, WIDTH - 60, 20);
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), HEIGHT - 30, 60, 10);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), 15, 15);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), 40, 15);
            }
        }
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
        if (ball.getPositionY() + ball.getVelocityY() < 0) {
            ball.bounce('Y');
        }
        if (ball.getPositionX() + ball.getVelocityX() < 0 || ball.getPositionX() + ball.getVelocityX() > WIDTH - 15) {
            ball.bounce('X');
        }
        if (ball.getPositionY() + ball.getVelocityY() > HEIGHT - 15) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
        }

        if (paddle.getBounds().intersects(ball.getBounds())) {
            ball.bounce('Y');
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken() && brick.getBounds().intersects(ball.getBounds())) {
                brick.breakBrick();
                ball.bounce('Y');
                score += 10;
            }
        }
    }

    private void restartGame() {
        ball = new Ball();
        paddle = new Paddle();
    }

    public void startGame() {
        JFrame frame = new JFrame("Brick Breaker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            BrickBreaker game = new BrickBreaker();
            game.startGame();
        });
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

        public Rectangle getBounds() {
            return new Rectangle(x, y, 40, 15);
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        private static final int PADDLE_WIDTH = 60;
        private static final int PADDLE_HEIGHT = 10;
        private int positionX;
        private boolean leftPressed;
        private boolean rightPressed;

        public Paddle() {
            positionX = (WIDTH - PADDLE_WIDTH) / 2;
            leftPressed = false;
            rightPressed = false;
        }

        public int getPositionX() {
            return positionX;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, HEIGHT - 30, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 5;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 5;
            }
        }

        public void updatePosition() {
            if (leftPressed) {
                moveLeft();
            }
            if (rightPressed) {
                moveRight();
            }
        }

        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if (key == KeyEvent.VK_LEFT) {
                leftPressed = true;
            }

            if (key == KeyEvent.VK_RIGHT) {
                rightPressed = true;
            }
        }

        public void keyReleased(KeyEvent e) {
            int key = e.getKeyCode();

            if (key == KeyEvent.VK_LEFT) {
                leftPressed = false;
            }

            if (key == KeyEvent.VK_RIGHT) {
                rightPressed = false;
            }
        }
    }

    class Ball {
        private static final int BALL_DIAMETER = 15;
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball() {
            positionX = WIDTH / 2 - BALL_DIAMETER / 2;
            positionY = HEIGHT / 2 - BALL_DIAMETER / 2;
            velocityX = 1;
            velocityY = -1;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public int getVelocityX() {
            return velocityX;
        }

        public int getVelocityY() {
            return velocityY;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce(char axis) {
            if (axis == 'X') {
                velocityX = -velocityX;
            } else if (axis == 'Y') {
                velocityY = -velocityY;
            }
        }
    }
}