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
    private static final int BIRD_SIZE = 50;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int birdVelocity;
    private List<Pipe> pipes;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipes = new ArrayList<>();
        score = 0;
        gameRunning = false;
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
        game.runTests();
    }

    public void startGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipes.clear();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Pipe pipe : pipes) {
            pipe.x -= PIPE_SPEED;
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - PIPE_WIDTH * 2) {
            addNewPipe();
        }

        removePassedPipes();

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        // Intentionally empty, rendering is handled by paintComponent
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.topHeight);
            g.fillRect(pipe.x, pipe.bottomHeight, PIPE_WIDTH, HEIGHT - pipe.bottomHeight);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, 50, 50);
    }

    private void addNewPipe() {
        Random random = new Random();
        int topHeight = random.nextInt(HEIGHT - PIPE_GAP - 50) + 50;
        int bottomHeight = topHeight + PIPE_GAP;
        pipes.add(new Pipe(WIDTH, topHeight, bottomHeight));
    }

    private void removePassedPipes() {
        List<Pipe> pipesToRemove = new ArrayList<>();
        for (Pipe pipe : pipes) {
            if (pipe.x + PIPE_WIDTH < 0) {
                pipesToRemove.add(pipe);
                score++;
            }
        }
        pipes.removeAll(pipesToRemove);
    }

    public boolean checkCollisions() {
        if (birdY <= 0 || birdY + BIRD_SIZE >= HEIGHT) {
            return true;
        }

        for (Pipe pipe : pipes) {
            if (birdX < pipe.x + PIPE_WIDTH && birdX + BIRD_SIZE > pipe.x &&
                (birdY < pipe.topHeight || birdY + BIRD_SIZE > pipe.bottomHeight)) {
                return true;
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
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Example test: Check if the bird starts at the correct position
        assert birdX == WIDTH / 4 && birdY == HEIGHT / 2 : "Bird does not start at the correct position";
        System.out.println("All tests passed.");
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                if (gameRunning) {
                    birdVelocity = FLAP_STRENGTH;
                } else {
                    restartGame();
                }
            }
        }
    }

    private static class Pipe {
        int x;
        int topHeight;
        int bottomHeight;

        Pipe(int x, int topHeight, int bottomHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = bottomHeight;
        }
    }
}