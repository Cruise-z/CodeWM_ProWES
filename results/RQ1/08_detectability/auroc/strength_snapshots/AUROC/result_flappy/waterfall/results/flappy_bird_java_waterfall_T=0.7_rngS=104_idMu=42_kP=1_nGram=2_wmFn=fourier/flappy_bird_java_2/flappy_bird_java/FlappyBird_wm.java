package com.flappybird;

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
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 30;
    private static final int GAP_SIZE = 150;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int OBSTACLE_INTERVAL = 150;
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
                    birdY += JUMP_STRENGTH;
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
        g.fillRect(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawObstacles(Graphics g) {
        for (Obstacle obstacle : obstacles) {
            g.setColor(Color.GREEN);
            g.fillRect(obstacle.getX(), 0, OBSTACLE_WIDTH, obstacle.getTopHeight());
            g.fillRect(obstacle.getX(), obstacle.getBottomHeight(), OBSTACLE_WIDTH, HEIGHT - obstacle.getBottomHeight());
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
            checkCollisions();
        }
        repaint();
    }

    private void updateGame() {
        birdY += GRAVITY;

        for (Obstacle obstacle : obstacles) {
            obstacle.setX(obstacle.getX() - OBSTACLE_SPEED);
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).getX() <= WIDTH - OBSTACLE_INTERVAL) {
            int topHeight = random.nextInt(HEIGHT - GAP_SIZE - 50) + 50;
            obstacles.add(new Obstacle(WIDTH, topHeight));
        }

        obstacles.removeIf(obstacle -> obstacle.getX() < -OBSTACLE_WIDTH);
    }

    private void checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT ||
                (obstacle.getX() < WIDTH / 4 + BIRD_WIDTH && obstacle.getX() + OBSTACLE_WIDTH > WIDTH / 4 &&
                 (birdY < obstacle.getTopHeight() || birdY + BIRD_HEIGHT > obstacle.getBottomHeight()))) {
                gameRunning = false;
                timer.stop();
            }
        }
    }

    public void restartGame() {
        obstacles.clear();
        initGame();
    }

    public void runTests() {
        // Simple self-test: Check if the bird can jump
        birdY = HEIGHT / 2;
        birdY += JUMP_STRENGTH;
        System.out.println("Test Jump: " + (birdY < HEIGHT / 2));

        // Simple self-test: Check if the bird falls
        birdY += GRAVITY;
        System.out.println("Test Gravity: " + (birdY > HEIGHT / 2));

        // Simple self-test: Check if the game restarts correctly
        restartGame();
        System.out.println("Test Restart: " + (score == 0 && gameRunning));
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        flappyBird.runTests();
    }

    private static class Obstacle {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Obstacle(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = topHeight + GAP_SIZE;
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
}