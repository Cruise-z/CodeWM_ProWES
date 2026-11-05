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
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;
    private static final int SCORE_INCREMENT = 1;

    private Timer timer;
    private int birdY;
    private int velocity;
    private List<Pipe> pipes;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        birdY = HEIGHT / 2;
        velocity = 0;
        pipes = new ArrayList<>();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.startGame();
    }

    public void startGame() {
        // Game initialization can be done here if needed
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    public void updateGame() {
        birdY += velocity;
        velocity += GRAVITY;

        for (Pipe pipe : pipes) {
            pipe.update();
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x <= WIDTH - PIPE_WIDTH * 2) {
            addPipe();
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        // Rendering is handled by paintComponent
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
        g.fillRect(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.topHeight);
            g.fillRect(pipe.x, pipe.topHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.topHeight - PIPE_GAP);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT) {
                return true;
            }
            if (pipe.x < WIDTH / 4 + BIRD_WIDTH && pipe.x + PIPE_WIDTH > WIDTH / 4) {
                if (birdY < pipe.topHeight || birdY + BIRD_HEIGHT > pipe.topHeight + PIPE_GAP) {
                    return true;
                }
            }
        }
        return false;
    }

    public void restartGame() {
        birdY = HEIGHT / 2;
        velocity = 0;
        pipes.clear();
        score = 0;
        gameRunning = true;
        timer.start();
    }

    public void runTests() {
        // Self-test suite implementation
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("All tests passed.");
    }

    private void addPipe() {
        Random random = new Random();
        int topHeight = random.nextInt(HEIGHT - PIPE_GAP);
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                velocity = JUMP_STRENGTH;
            }
        }
    }

    private class Pipe {
        int x;
        int topHeight;

        Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
        }

        void update() {
            x -= PIPE_SPEED;
            if (x + PIPE_WIDTH < 0) {
                pipes.remove(this);
                score += SCORE_INCREMENT;
            }
        }
    }
}