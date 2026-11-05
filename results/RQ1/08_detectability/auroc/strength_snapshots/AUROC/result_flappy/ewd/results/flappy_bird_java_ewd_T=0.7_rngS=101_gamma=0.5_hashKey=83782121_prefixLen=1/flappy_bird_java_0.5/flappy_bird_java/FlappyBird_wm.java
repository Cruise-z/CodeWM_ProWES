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
    private static final int BIRD_SIZE = 50;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int OBSTACLE_SPEED = 5;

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
        initGame();
    }

    private void initGame() {
        score = 0;
        gameRunning = true;
        birdY = HEIGHT / 2;
        obstacles = new ArrayList<>();
        random = new Random();
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawObstacles(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.getX(), 0, OBSTACLE_WIDTH, obstacle.getTopHeight());
            g.fillRect(obstacle.getX(), obstacle.getTopHeight() + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        g.drawString("Press Space to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdY += GRAVITY;
        for (Obstacle obstacle : obstacles) {
            obstacle.move();
            if (obstacle.getX() + OBSTACLE_WIDTH < 0) {
                obstacles.remove(obstacle);
                score++;
            }
            if (checkCollisions(obstacle)) {
                gameRunning = false;
            }
        }
        if (birdY > HEIGHT || birdY < 0) {
            gameRunning = false;
        }
        if (random.nextInt(200) == 0) {
            int topHeight = random.nextInt(HEIGHT - OBSTACLE_GAP);
            obstacles.add(new Obstacle(WIDTH, topHeight));
        }
    }

    private boolean checkCollisions(Obstacle obstacle) {
        int obstacleX = obstacle.getX();
        int obstacleTopHeight = obstacle.getTopHeight();
        return (birdY < obstacleTopHeight || birdY + BIRD_SIZE > obstacleTopHeight + OBSTACLE_GAP)
                && obstacleX < WIDTH / 4 + BIRD_SIZE && obstacleX + OBSTACLE_WIDTH > WIDTH / 4;
    }

    public void startGame() {
        initGame();
        repaint();
    }

    public void updateGame() {
        // Update game state, called by actionPerformed
    }

    public void renderGame() {
        // Rendering is handled by paintComponent
    }

    public boolean checkCollisions() {
        // Collision checking is handled within updateGame
        return false;
    }

    public void restartGame() {
        initGame();
        repaint();
    }

    public void runTests() {
        // Self-test suite can be implemented here
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static class Obstacle {
        private int x;
        private int topHeight;

        public Obstacle(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public void move() {
            x -= OBSTACLE_SPEED;
        }
    }
}