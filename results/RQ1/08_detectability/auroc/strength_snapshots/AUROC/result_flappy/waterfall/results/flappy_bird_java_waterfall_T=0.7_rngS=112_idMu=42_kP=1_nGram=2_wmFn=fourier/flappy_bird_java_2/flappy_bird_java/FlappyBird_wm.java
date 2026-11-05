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
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_FREQUENCY = 100;

    private Timer timer;
    private int birdY;
    private int velocity;
    private int score;
    private boolean gameRunning;
    private List<Rectangle> obstacles;
    private Random random;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        velocity = 0;
        score = 0;
        gameRunning = true;
        obstacles = new ArrayList<>();
        random = new Random();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    velocity = JUMP_STRENGTH;
                }
            }
        });
        setFocusable(true);
        startGame();
    }

    public void startGame() {
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        // Update bird position
        birdY += velocity;
        velocity += GRAVITY;

        // Update obstacles
        for (int i = 0; i < obstacles.size(); i++) {
            Rectangle obstacle = obstacles.get(i);
            obstacle.x -= 5;
            if (obstacle.x + OBSTACLE_WIDTH < 0) {
                obstacles.remove(obstacle);
                i--;
                score++;
            }
        }

        // Add new obstacle
        if (new Random().nextInt(OBSTACLE_FREQUENCY) == 0) {
            int height = random.nextInt(HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP);
            obstacles.add(new Rectangle(WIDTH, height, OBSTACLE_WIDTH, OBSTACLE_HEIGHT));
            obstacles.add(new Rectangle(WIDTH, height + OBSTACLE_HEIGHT + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT));
        }

        // Check for collisions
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
        for (Rectangle obstacle : obstacles) {
            if (obstacle.intersects(new Rectangle(50, birdY, BIRD_WIDTH, BIRD_HEIGHT))) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        birdY = HEIGHT / 2;
        velocity = 0;
        score = 0;
        gameRunning = true;
        obstacles.clear();
        startGame();
    }

    public void runTests() {
        // Placeholder for test cases
        System.out.println("Running tests...");
        // Add test cases here
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw background
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillRect(50, birdY, BIRD_WIDTH, BIRD_HEIGHT);

        // Draw obstacles
        g.setColor(Color.GREEN);
        for (Rectangle obstacle : obstacles) {
            g.fillRect(obstacle.x, obstacle.y, obstacle.width, obstacle.height);
        }

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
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
}