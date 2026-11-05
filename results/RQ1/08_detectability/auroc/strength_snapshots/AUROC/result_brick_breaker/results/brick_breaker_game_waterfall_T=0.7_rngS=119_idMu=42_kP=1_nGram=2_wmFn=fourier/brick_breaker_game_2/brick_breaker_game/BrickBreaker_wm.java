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
    private ArrayList<Brick> bricks = new ArrayList<>();
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private boolean isGameOver = false;
    private boolean isGameStarted = false;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        paddle = new Paddle();
        ball = new Ball();

        createBricks();
        timer = new Timer(10, this);
    }

    private void createBricks() {
        bricks.clear();
        int brickWidth = 70;
        int brickHeight = 20;
        int rows = 5;
        int cols = 10;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                bricks.add(new Brick(j * brickWidth + 10, i * brickHeight + 50, brickWidth, brickHeight));
            }
        }
    }

    public void startGame() {
        if (!isGameStarted) {
            timer.start();
            isGameStarted = true;
        }
    }

    public void updateGame() {
        if (!isGameOver) {
            ball.move();
            checkCollisions();
            if (ball.getPositionY() > getHeight()) {
                lives--;
                if (lives == 0) {
                    isGameOver = true;
                    timer.stop();
                } else {
                    resetBallAndPaddle();
                }
            }
        }
    }

    public void drawGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (!isGameOver) {
            paddle.draw(g);
            ball.draw(g);
            for (Brick brick : bricks) {
                brick.draw(g);
            }
            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, 10, 20);
            g.drawString("Lives: " + lives, getWidth() - 100, 20);
        } else {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", getWidth() / 2 - 100, getHeight() / 2);
            g.drawString("Press R to Restart", getWidth() / 2 - 150, getHeight() / 2 + 50);
        }
    }

    public void checkCollisions() {
        if (ball.intersects(paddle)) {
            ball.bounce(true);
        }
        for (Brick brick : bricks) {
            if (brick.isBroken()) {
                continue;
            }
            if (ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounce(false);
            }
        }
        bricks.removeIf(Brick::isBroken);
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        createBricks();
        resetBallAndPaddle();
        isGameOver = false;
        isGameStarted = false;
        startGame();
    }

    private void resetBallAndPaddle() {
        ball.reset(getWidth(), getHeight());
        paddle.reset(getWidth());
    }

    public void runTests() {
        // Self-testing can be implemented here if necessary
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        drawGame();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        } else if (e.getKeyCode() == KeyEvent.VK_SPACE && !isGameStarted) {
            startGame();
        } else if (e.getKeyCode() == KeyEvent.VK_R && isGameOver) {
            restartGame();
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
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
        private int x;
        private int y;
        private int width;
        private int height;
        private boolean isBroken = false;

        public Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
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
            if (!isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(x, y, width, height);
            }
        }
    }

    private class Paddle {
        private int positionX;
        private final int width = 100;
        private final int height = 20;

        public Paddle() {
            reset(getWidth());
        }

        public void reset(int panelWidth) {
            positionX = (panelWidth - width) / 2;
        }

        public void moveLeft() {
            positionX -= 20;
            if (positionX < 0) {
                positionX = 0;
            }
        }

        public void moveRight() {
            positionX += 20;
            if (positionX > getWidth() - width) {
                positionX = getWidth() - width;
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, getHeight() - height - 20, width, height);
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
        private final int diameter = 20;

        public Ball() {
            reset(getWidth(), getHeight());
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void reset(int panelWidth, int panelHeight) {
            positionX = panelWidth / 2;
            positionY = panelHeight / 2;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;

            if (positionX < 0 || positionX > getWidth() - diameter) {
                velocityX = -velocityX;
            }
            if (positionY < 0) {
                velocityY = -velocityY;
            }
        }

        public void bounce(boolean isPaddle) {
            if (isPaddle) {
                velocityY = -Math.abs(velocityY);
            } else {
                velocityY = Math.abs(velocityY);
            }
        }

        public Rectangle getBounds() {
            return new Rectangle(positionX, positionY, diameter, diameter);
        }

        public boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }

        public boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.getBounds());
        }

        public void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(positionX, positionY, diameter, diameter);
        }
    }
}