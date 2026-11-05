package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 50;
    private static final int BIRD_SIZE = 30;
    private static final int OBSTACLE_WIDTH = 50;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 5;
    private static final int GRAVITY = 2;
    private static final int FLAP_STRENGTH = -15;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Obstacle> obstacles;
    private Random random;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += FLAP_STRENGTH;
                }
            }
        });

        timer = new Timer(20, this);
        random = new Random();
        resetGame();
    }

    public void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new FlappyBird());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        startGame();
        runTests();
    }

    public void startGame() {
        gameRunning = true;
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        birdY += GRAVITY;
        for (Obstacle obstacle : obstacles) {
            obstacle.move();
        }

        if (birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0 || checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (obstacle.collidesWith(birdY)) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        resetGame();
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and stops correctly
        startGame();
        try {
            Thread.sleep(2000); // Run for 2 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        gameRunning = false;
        System.out.println("Test completed with score: " + score);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawObstacles(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        for (Obstacle obstacle : obstacles) {
            g.setColor(Color.ORANGE);
            g.fillRect(obstacle.getX(), 0, OBSTACLE_WIDTH, obstacle.getTopHeight());
            g.fillRect(obstacle.getX(), obstacle.getBottomHeight(), OBSTACLE_WIDTH, HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 3, HEIGHT / 2);
    }

    private void resetGame() {
        birdY = HEIGHT / 2;
        obstacles = new ArrayList<>();
        score = 0;
        generateObstacles();
    }

    private void generateObstacles() {
        int x = WIDTH;
        while (x < WIDTH * 2) {
            int topHeight = random.nextInt(HEIGHT - OBSTACLE_GAP - GROUND_HEIGHT) + GROUND_HEIGHT;
            obstacles.add(new Obstacle(x, topHeight));
            x += OBSTACLE_WIDTH * 3;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
        checkForNewObstacles();
        checkForScore();
    }

    private void checkForNewObstacles() {
        Obstacle firstObstacle = obstacles.get(0);
        if (firstObstacle.getX() < -OBSTACLE_WIDTH) {
            obstacles.remove(firstObstacle);
            int topHeight = random.nextInt(HEIGHT - OBSTACLE_GAP - GROUND_HEIGHT) + GROUND_HEIGHT;
            obstacles.add(new Obstacle(WIDTH, topHeight));
        }
    }

    private void checkForScore() {
        Obstacle firstObstacle = obstacles.get(0);
        if (firstObstacle.getX() < WIDTH / 4 && !firstObstacle.isScored()) {
            score++;
            firstObstacle.setScored(true);
        }
    }

    private static class Obstacle {
        private int x;
        private int topHeight;
        private boolean scored;

        public Obstacle(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.scored = false;
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public int getBottomHeight() {
            return topHeight + OBSTACLE_GAP;
        }

        public boolean isScored() {
            return scored;
        }

        public void setScored(boolean scored) {
            this.scored = scored;
        }

        public void move() {
            x -= OBSTACLE_SPEED;
        }

        public boolean collidesWith(int birdY) {
            return x < WIDTH / 4 + BIRD_SIZE &&
                   (birdY < topHeight || birdY > topHeight + OBSTACLE_GAP);
        }
    }
}