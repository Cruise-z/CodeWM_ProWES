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
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int GAP_SIZE = 150;
    private static final int OBSTACLE_WIDTH = 75;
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
        addKeyListener(new MyKeyAdapter());
        birdY = HEIGHT / 2;
        obstacles = new ArrayList<>();
        random = new Random();
        timer = new Timer(20, this);
        startGame();
    }

    public void startGame() {
        score = 0;
        birdY = HEIGHT / 2;
        obstacles.clear();
        gameRunning = true;
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        birdY += GRAVITY;

        for (Obstacle obstacle : obstacles) {
            obstacle.x -= OBSTACLE_SPEED;
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).x < WIDTH - OBSTACLE_INTERVAL) {
            int height = random.nextInt(HEIGHT - GAP_SIZE - 50) + 25;
            obstacles.add(new Obstacle(WIDTH, height));
        }

        for (Obstacle obstacle : obstacles) {
            if (obstacle.x + OBSTACLE_WIDTH < 0) {
                obstacles.remove(obstacle);
                score++;
            }
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdY < obstacle.height || birdY + BIRD_HEIGHT > obstacle.height + GAP_SIZE ||
                birdY + BIRD_HEIGHT > HEIGHT || birdY < 0) {
                Rectangle birdRect = new Rectangle(0, birdY, BIRD_WIDTH, BIRD_HEIGHT);
                Rectangle obstacleTopRect = new Rectangle(obstacle.x, 0, OBSTACLE_WIDTH, obstacle.height);
                Rectangle obstacleBottomRect = new Rectangle(obstacle.x, obstacle.height + GAP_SIZE, OBSTACLE_WIDTH, HEIGHT);

                if (birdRect.intersects(obstacleTopRect) || birdRect.intersects(obstacleBottomRect)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void restartGame() {
        if (!gameRunning) {
            startGame();
        }
    }

    public void runTests() {
        // Self-test suite can be added here if necessary
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawObstacles(g);
        drawScore(g);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(0, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.x, 0, OBSTACLE_WIDTH, obstacle.height);
            g.fillRect(obstacle.x, obstacle.height + GAP_SIZE, OBSTACLE_WIDTH, HEIGHT);
        }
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

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                birdY += JUMP_STRENGTH;
            }
        }
    }

    private class Obstacle {
        int x;
        int height;

        public Obstacle(int x, int height) {
            this.x = x;
            this.height = height;
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}