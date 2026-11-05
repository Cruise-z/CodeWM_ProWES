package com.example.games;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements KeyListener, ActionListener {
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
        setFocusTraversalKeysEnabled(false);
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));

        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        createBricks();

        timer = new Timer(DELAY, this);
        timer.start();
        inGame = true;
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
        if (!inGame) {
            gameOver(g);
        }
    }

    private void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g2d.setColor(Color.BLUE);
                g2d.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.getX(), paddle.getY(), PADDLE_WIDTH, PADDLE_HEIGHT);

        g2d.setColor(Color.YELLOW);
        g2d.fillOval(ball.getX(), ball.getY(), BALL_SIZE, BALL_SIZE);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Serif", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 30, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    private void gameOver(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        Font font = new Font("Serif", Font.BOLD, 48);
        FontMetrics fm = getFontMetrics(font);
        g2d.setFont(font);
        g2d.setColor(Color.RED);
        String message = "Game Over";
        g2d.drawString(message, (WIDTH - fm.stringWidth(message)) / 2, HEIGHT / 2);

        message = "Press R to Restart";
        font = new Font("Serif", Font.BOLD, 24);
        fm = getFontMetrics(font);
        g2d.setFont(font);
        g2d.drawString(message, (WIDTH - fm.stringWidth(message)) / 2, HEIGHT / 2 + 40);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            updateGame();
            checkCollisions();
        }
        repaint();
    }

    private void updateGame() {
        paddle.update();
        ball.move();
    }

    private void checkCollisions() {
        if (ball.getX() <= 0 || ball.getX() >= WIDTH - BALL_SIZE) {
            ball.bounceHorizontal();
        }
        if (ball.getY() <= 0) {
            ball.bounceVertical();
        }
        if (ball.intersects(paddle.getBounds())) {
            ball.bounceVertical();
        }
        if (ball.getY() > HEIGHT) {
            lives--;
            if (lives == 0) {
                inGame = false;
            } else {
                resetBallAndPaddle();
            }
        }
        for (Brick brick : bricks) {
            if (brick.intersects(ball.getBounds())) {
                score += 10;
                ball.bounceVertical();
                brick.breakBrick();
            }
        }
        if (bricks.stream().noneMatch(brick -> !brick.isBroken())) {
            inGame = false;
        }
    }

    private void resetBallAndPaddle() {
        paddle.reset(WIDTH / 2, HEIGHT - 50);
        ball.reset(WIDTH / 2, HEIGHT / 2);
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        bricks.clear();
        createBricks();
        paddle.reset(WIDTH / 2, HEIGHT - 50);
        ball.reset(WIDTH / 2, HEIGHT / 2);
        inGame = true;
    }

    public void runTests() {
        // Placeholder for running tests
        System.out.println("Running tests...");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run tests when the game starts
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            paddle.setMoveLeft(true);
        }
        if (key == KeyEvent.VK_RIGHT) {
            paddle.setMoveRight(true);
        }
        if (key == KeyEvent.VK_R && !inGame) {
            restartGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            paddle.setMoveLeft(false);
        }
        if (key == KeyEvent.VK_RIGHT) {
            paddle.setMoveRight(false);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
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

        public void breakBrick() {
            isBroken = true;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    class Paddle {
        private int x;
        private int y;
        private boolean moveLeft;
        private boolean moveRight;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
            this.moveLeft = false;
            this.moveRight = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void move() {
            if (moveLeft && x > 0) {
                x -= 10;
            }
            if (moveRight && x < WIDTH - PADDLE_WIDTH) {
                x += 10;
            }
        }

        public void reset(int x, int y) {
            this.x = x;
            this.y = y;
            moveLeft = false;
            moveRight = false;
        }

        public void setMoveLeft(boolean moveLeft) {
            this.moveLeft = moveLeft;
        }

        public void setMoveRight(boolean moveRight) {
            this.moveRight = moveRight;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        public void update() {
            move();
        }
    }

    class Ball {
        private int x;
        private int y;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocityX = 2;
            this.velocityY = -2;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void reset(int x, int y) {
            this.x = x;
            this.y = y;
            velocityX = 2;
            velocityY = -2;
        }

        public void bounceHorizontal() {
            velocityX = -velocityX;
        }

        public void bounceVertical() {
            velocityY = -velocityY;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BALL_SIZE, BALL_SIZE);
        }
    }
}