package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class FlappyBird extends JPanel implements ActionListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = 15;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_FREQUENCY = 120;

    private int score;
    private boolean gameRunning;
    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private int obstacleX;
    private int obstacleY;
    private Random random;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    birdVelocity = -JUMP_STRENGTH;
                }
            }
        });
        resetGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.startGame();
    }

    public void startGame() {
        gameRunning = true;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacleX = WIDTH;
        obstacleY = random.nextInt(HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP);
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            gameRunning = false;
        }

        obstacleX -= 5;
        if (obstacleX < -OBSTACLE_WIDTH) {
            obstacleX = WIDTH;
            obstacleY = random.nextInt(HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP);
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            return true;
        }
        if (obstacleX < BIRD_WIDTH && obstacleX + OBSTACLE_WIDTH > 0) {
            if (birdY < obstacleY || birdY + BIRD_HEIGHT > obstacleY + OBSTACLE_HEIGHT + OBSTACLE_GAP) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        if (!gameRunning) {
            timer.stop();
            resetGame();
            startGame();
        }
    }

    public void runTests() {
        // Self-test suite can be implemented here if necessary
    }

    private void resetGame() {
        score = 0;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacleX = WIDTH;
        obstacleY = random.nextInt(HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP);
        random = new Random();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawObstacle(g);
        drawScore(g);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(50, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawObstacle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(obstacleX, 0, OBSTACLE_WIDTH, obstacleY);
        g.fillRect(obstacleX, obstacleY + OBSTACLE_HEIGHT + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }
}