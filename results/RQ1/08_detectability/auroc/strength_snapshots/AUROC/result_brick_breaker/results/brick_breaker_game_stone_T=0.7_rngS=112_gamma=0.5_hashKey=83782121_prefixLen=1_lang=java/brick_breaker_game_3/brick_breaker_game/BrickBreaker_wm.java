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
        initializeGame();
    }

    private void initializeGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);

        bricks = new ArrayList<>();
        addBricks();

        paddle = new Paddle(WIDTH / 2 - 50, HEIGHT - 30);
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
        if (lives > 0) {
            drawBricks(g);
            drawPaddle(g);
            drawBall(g);
            drawScore(g);
        } else {
            drawGameOver(g);
        }
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.BLUE);
                g.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), paddle.getPositionY(), paddle.getWidth(), paddle.getHeight());
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), ball.getDiameter(), ball.getDiameter());
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 12));
        g.drawString("Score: " + score, 10, 20);
    }

    private void drawGameOver(Graphics g) {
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
        checkBallCollisionWithPaddle();
        checkBallCollisionWithBricks();
        checkBallCollisionWithBounds();
    }

    private void checkBallCollisionWithPaddle() {
        if (ball.getBounds().intersects(paddle.getBounds())) {
            ball.reverseYDirection();
        }
    }

    private void checkBallCollisionWithBricks() {
        for (Brick brick : bricks) {
            if ((brick.isVisible()) && (ball.getBounds().intersects(brick.getBounds()))) {
                ball.reverseYDirection();
                brick.breakBrick();
                score += 5;
            }
        }
    }

    private void checkBallCollisionWithBounds() {
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - ball.getDiameter()) {
            ball.reverseXDirection();
        }
        if (ball.getPositionY() <= 0) {
            ball.reverseYDirection();
        }
        if (ball.getPositionY() >= HEIGHT - ball.getDiameter()) {
            lives--;
            if (lives == 0) {
                timer.stop();
            } else {
                ball.resetPosition(WIDTH / 2, HEIGHT / 2);
            }
        }
    }

    public void startGame() {
        lives = 3;
        score = 0;
        bricks.clear();
        addBricks();
        paddle.resetPosition(WIDTH / 2 - 50, HEIGHT - 30);
        ball.resetPosition(WIDTH / 2, HEIGHT / 2);
        timer.start();
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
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
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.startGame();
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

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isVisible() {
            return !isBroken;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return WIDTH;
        }

        public int getHeight() {
            return HEIGHT;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, WIDTH, HEIGHT);
        }
    }

    class Paddle {
        private static final int WIDTH = 100;
        private static final int HEIGHT = 10;

        private int positionX;
        private int positionY;
        private int dx;

        public Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.dx = 0;
        }

        public void move() {
            positionX += dx;

            if (positionX <= 0) {
                positionX = 0;
            }

            if (positionX >= WIDTH - WIDTH) {
                positionX = WIDTH - WIDTH;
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

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public int getWidth() {
            return WIDTH;
        }

        public int getHeight() {
            return HEIGHT;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, WIDTH, HEIGHT);
        }

        public void update() {
            move();
        }

        public void resetPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            stopMoving();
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
                stopMoving();
            }

            if (key == KeyEvent.VK_RIGHT) {
                stopMoving();
            }
        }
    }

    class Ball {
        private static final int DIAMETER = 15;

        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 1;
            this.velocityY = -2;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounce() {
            reverseXDirection();
            reverseYDirection();
        }

        public void reverseXDirection() {
            velocityX = -velocityX;
        }

        public void reverseYDirection() {
            velocityY = -velocityY;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public int getDiameter() {
            return DIAMETER;
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, DIAMETER, DIAMETER);
        }

        public void resetPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = 1;
            this.velocityY = -2;
        }
    }
}