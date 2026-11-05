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

    public void startGame() {
        gameRunning = true;
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdY += GRAVITY;

        for (Obstacle obstacle : obstacles) {
            obstacle.update();
            if (obstacle.getX() < -OBSTACLE_WIDTH) {
                obstacles.remove(obstacle);
                score++;
            }
        }

        if (birdY >= HEIGHT - GROUND_HEIGHT || checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }

        if (random.nextInt(100) < 2 && obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).getX() < WIDTH - OBSTACLE_WIDTH * 2) {
            obstacles.add(new Obstacle(random.nextInt(HEIGHT - OBSTACLE_GAP)));
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdY < obstacle.getY() || birdY + BIRD_SIZE > obstacle.getY() + obstacle.getHeight()) {
                if (birdX() + BIRD_SIZE > obstacle.getX() && birdX() < obstacle.getX() + OBSTACLE_WIDTH) {
                    return true;
                }
            }
        }
        return false;
    }

    public void restartGame() {
        resetGame();
        startGame();
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
    }

    private void resetGame() {
        score = 0;
        birdY = HEIGHT / 2;
        obstacles = new ArrayList<>();
        gameRunning = false;
    }

    private int birdX() {
        return WIDTH / 4;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw ground
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillOval(birdX(), birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw obstacles
        for (Obstacle obstacle : obstacles) {
            g.setColor(Color.ORANGE);
            g.fillRect(obstacle.getX(), 0, OBSTACLE_WIDTH, obstacle.getY());
            g.fillRect(obstacle.getX(), obstacle.getY() + obstacle.getHeight(), OBSTACLE_WIDTH, HEIGHT);
        }

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);

        // Game over message
        if (!gameRunning) {
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 150, HEIGHT / 2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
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

    private static class Obstacle {
        private int x;
        private int y;
        private int height;

        public Obstacle(int y) {
            this.x = WIDTH;
            this.y = y;
            this.height = random.nextInt(HEIGHT - OBSTACLE_GAP) + OBSTACLE_GAP / 2;
        }

        public void update() {
            x -= OBSTACLE_SPEED;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getHeight() {
            return height;
        }
    }
}