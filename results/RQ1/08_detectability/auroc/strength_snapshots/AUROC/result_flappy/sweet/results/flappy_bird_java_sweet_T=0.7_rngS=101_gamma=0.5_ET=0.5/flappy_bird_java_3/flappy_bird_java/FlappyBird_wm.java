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
    private static final int OBSTACLE_SPEED = 4;
    private static final int GRAVITY = 2;
    private static final int FLAP_STRENGTH = -15;

    private int score;
    private boolean gameRunning;
    private Timer timer;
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
        resetGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.startGame();
    }

    public void startGame() {
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        birdY += GRAVITY;
        for (Obstacle obstacle : obstacles) {
            obstacle.move();
        }
        removePassedObstacles();
        addNewObstacle();
        if (checkCollisions()) {
            restartGame();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (obstacle.intersects(birdY)) {
                return true;
            }
        }
        return birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0;
    }

    public void restartGame() {
        timer.stop();
        score = 0;
        resetGame();
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game can be started and stopped
        startGame();
        timer.stop();
        System.out.println("Test passed: Game can be started and stopped.");
    }

    private void resetGame() {
        birdY = HEIGHT / 2;
        obstacles = new ArrayList<>();
        random = new Random();
        score = 0;
    }

    private void addNewObstacle() {
        Obstacle lastObstacle = obstacles.isEmpty() ? null : obstacles.get(obstacles.size() - 1);
        if (lastObstacle == null || lastObstacle.getX() < WIDTH - OBSTACLE_WIDTH * 2) {
            int gapPosition = random.nextInt(HEIGHT - OBSTACLE_GAP) + OBSTACLE_GAP / 2;
            obstacles.add(new Obstacle(WIDTH, gapPosition));
        }
    }

    private void removePassedObstacles() {
        obstacles.removeIf(obstacle -> obstacle.getX() < -OBSTACLE_WIDTH);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawObstacles(g);
        drawScore(g);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Obstacle obstacle : obstacles) {
            obstacle.draw(g);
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

    private static class Obstacle {
        private int x;
        private int gapPosition;

        public Obstacle(int x, int gapPosition) {
            this.x = x;
            this.gapPosition = gapPosition;
        }

        public void move() {
            x -= OBSTACLE_SPEED;
        }

        public int getX() {
            return x;
        }

        public boolean intersects(int birdY) {
            return x < WIDTH / 4 + BIRD_SIZE &&
                   (birdY < gapPosition - OBSTACLE_GAP / 2 || birdY > gapPosition + OBSTACLE_GAP / 2);
        }

        public void draw(Graphics g) {
            g.fillRect(x, 0, OBSTACLE_WIDTH, gapPosition - OBSTACLE_GAP / 2);
            g.fillRect(x, gapPosition + OBSTACLE_GAP / 2, OBSTACLE_WIDTH, HEIGHT);
        }
    }
}