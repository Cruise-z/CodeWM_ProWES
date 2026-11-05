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
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_FREQUENCY = 120; // Number of frames between obstacles

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private int birdVelocity;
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
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });

        resetGame();
    }

    private void resetGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        score = 0;
        obstacles = new ArrayList<>();
        random = new Random();
        gameRunning = true;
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
        g.fillRect(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Obstacle obstacle : obstacles) {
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
        g.drawString("Game Over", WIDTH / 2 - 150, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Obstacle obstacle : obstacles) {
            obstacle.setX(obstacle.getX() - 5);
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).getX() < WIDTH - OBSTACLE_FREQUENCY) {
            addObstacle();
        }

        for (Obstacle obstacle : obstacles) {
            if (obstacle.getX() + OBSTACLE_WIDTH < 0) {
                obstacles.remove(obstacle);
                score++;
            }
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    private void addObstacle() {
        int topHeight = random.nextInt(HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP);
        obstacles.add(new Obstacle(WIDTH, topHeight));
    }

    private boolean checkCollisions() {
        if (birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT) {
            return true;
        }
        for (Obstacle obstacle : obstacles) {
            if (birdY < obstacle.getTopHeight() && birdY + BIRD_HEIGHT > 0 &&
                WIDTH / 4 < obstacle.getX() + OBSTACLE_WIDTH && WIDTH / 4 + BIRD_WIDTH > obstacle.getX()) {
                return true;
            }
            if (birdY + BIRD_HEIGHT > obstacle.getBottomHeight() &&
                birdY < HEIGHT &&
                WIDTH / 4 < obstacle.getX() + OBSTACLE_WIDTH && WIDTH / 4 + BIRD_WIDTH > obstacle.getX()) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        resetGame();
    }

    public void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test: Check if the bird resets correctly
        resetGame();
        if (birdY != HEIGHT / 2 || birdVelocity != 0 || score != 0 || !gameRunning) {
            System.err.println("Test failed: resetGame() did not reset the game state correctly.");
        } else {
            System.out.println("Test passed: resetGame() works correctly.");
        }
        // Add more tests as needed
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        flappyBird.runTests();
    }
}

class Obstacle {
    private int x;
    private int topHeight;
    private int bottomHeight;

    public Obstacle(int x, int topHeight) {
        this.x = x;
        this.topHeight = topHeight;
        this.bottomHeight = topHeight + FlappyBird.OBSTACLE_HEIGHT + FlappyBird.OBSTACLE_GAP;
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

    public int getBottomHeight() {
        return bottomHeight;
    }
}