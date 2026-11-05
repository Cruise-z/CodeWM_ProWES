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
        g.drawString("Score: " + score, WIDTH - 150, 50);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 3, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (!gameRunning) {
            return;
        }
        birdY += GRAVITY;
        moveObstacles();
        generateObstacles();
        checkCollisions();
    }

    private void moveObstacles() {
        for (Obstacle obstacle : obstacles) {
            obstacle.setX(obstacle.getX() - OBSTACLE_SPEED);
        }
        obstacles.removeIf(obstacle -> obstacle.getX() + OBSTACLE_WIDTH < 0);
    }

    private void generateObstacles() {
        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).getX() < WIDTH - 300) {
            int topHeight = random.nextInt(HEIGHT - OBSTACLE_GAP - 100) + 50;
            obstacles.add(new Obstacle(WIDTH, topHeight));
        }
    }

    private void checkCollisions() {
        if (birdY < 0 || birdY + BIRD_SIZE > HEIGHT) {
            gameRunning = false;
        }
        for (Obstacle obstacle : obstacles) {
            if (birdY < obstacle.getTopHeight() || birdY + BIRD_SIZE > obstacle.getTopHeight() + OBSTACLE_GAP) {
                if (obstacle.getX() < WIDTH / 4 + BIRD_SIZE && obstacle.getX() + OBSTACLE_WIDTH > WIDTH / 4) {
                    gameRunning = false;
                }
            } else {
                if (obstacle.getX() + OBSTACLE_WIDTH < WIDTH / 4) {
                    score++;
                }
            }
        }
    }

    public void restartGame() {
        timer.stop();
        initGame();
    }

    public void runTests() {
        // Placeholder for running tests
        System.out.println("Running tests...");
        // Add test cases here
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests();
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

        public void setX(int x) {
            this.x = x;
        }

        public int getTopHeight() {
            return topHeight;
        }
    }
}