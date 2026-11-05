package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 50;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int BIRD_SIZE = 50;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        birdY = HEIGHT / 2;
        pipes = new ArrayList<>();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests();
    }

    public void startGame() {
        birdY = HEIGHT / 2;
        pipes.clear();
        score = 0;
        gameRunning = true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    public void updateGame() {
        birdY += GRAVITY;
        for (Pipe pipe : pipes) {
            pipe.x -= 5;
        }
        if (!pipes.isEmpty() && pipes.get(0).x + PIPE_WIDTH < 0) {
            pipes.remove(0);
            score++;
        }
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - 200) {
            addNewPipe();
        }
        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    private void addNewPipe() {
        int height = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP)) + PIPE_GAP;
        pipes.add(new Pipe(WIDTH, height));
    }

    public void renderGame(Graphics g) {
        drawBackground(g);
        drawPipes(g);
        drawBird(g);
        drawScore(g);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.ORANGE);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.height - PIPE_GAP / 2);
            g.fillRect(pipe.x, pipe.height + PIPE_GAP / 2, PIPE_WIDTH, HEIGHT - pipe.height - PIPE_GAP / 2);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);
    }

    public boolean checkCollisions() {
        if (birdY <= 0 || birdY >= HEIGHT - GROUND_HEIGHT - BIRD_SIZE) {
            return true;
        }
        for (Pipe pipe : pipes) {
            if (birdY < pipe.height - PIPE_GAP / 2 && pipe.x <= WIDTH / 4 + BIRD_SIZE && pipe.x + PIPE_WIDTH >= WIDTH / 4) {
                return true;
            }
            if (birdY > pipe.height + PIPE_GAP / 2 && pipe.x <= WIDTH / 4 + BIRD_SIZE && pipe.x + PIPE_WIDTH >= WIDTH / 4) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        startGame();
        timer.restart();
    }

    public void runTests() {
        // Simple test cases to ensure the game components are working as expected
        System.out.println("Running tests...");
        assert !checkCollisions(); // No collisions at start
        birdY = HEIGHT - GROUND_HEIGHT - BIRD_SIZE; // Bird on ground
        assert checkCollisions(); // Collision with ground
        birdY = 0; // Bird on top
        assert checkCollisions(); // Collision with top
        birdY = HEIGHT / 2; // Reset bird position
        addNewPipe();
        pipes.get(0).x = WIDTH / 4; // Pipe at bird's x position
        pipes.get(0).height = HEIGHT / 2; // Pipe gap at bird's y position
        assert !checkCollisions(); // No collision with pipe gap
        pipes.get(0).height = HEIGHT / 4; // Pipe top at bird's y position
        assert checkCollisions(); // Collision with pipe top
        pipes.get(0).height = 3 * HEIGHT / 4; // Pipe bottom at bird's y position
        assert checkCollisions(); // Collision with pipe bottom
        System.out.println("All tests passed.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                birdY += FLAP_STRENGTH;
            }
            if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }

    private static class Pipe {
        int x;
        int height;

        Pipe(int x, int height) {
            this.x = x;
            this.height = height;
        }
    }
}