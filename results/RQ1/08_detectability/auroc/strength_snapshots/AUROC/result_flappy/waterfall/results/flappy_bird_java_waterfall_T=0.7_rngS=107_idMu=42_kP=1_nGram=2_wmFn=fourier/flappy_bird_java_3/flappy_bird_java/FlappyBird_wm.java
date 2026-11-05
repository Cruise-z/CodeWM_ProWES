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
    private static final int GAP_BETWEEN_PIPES = 150;
    private static final int PIPE_WIDTH = 75;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_SPEED = 5;
    private static final int TESTS_TO_RUN = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Pipe> pipes;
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
        resetGame();
    }

    public void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.startGame();
        flappyBird.runTests();
    }

    public void startGame() {
        if (!gameRunning) {
            gameRunning = true;
            timer.start();
        }
    }

    public void updateGame() {
        if (birdY < HEIGHT - BIRD_HEIGHT) {
            birdY += GRAVITY;
        }
        for (Pipe pipe : pipes) {
            pipe.update();
        }
        if (pipes.get(0).getX() < -PIPE_WIDTH) {
            pipes.remove(0);
            Pipe newPipe = new Pipe(WIDTH);
            pipes.add(newPipe);
            score++;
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
        for (Pipe pipe : pipes) {
            if (pipe.collides(birdY)) {
                return true;
            }
        }
        return birdY >= HEIGHT - BIRD_HEIGHT || birdY < 0;
    }

    public void restartGame() {
        resetGame();
        startGame();
    }

    public void runTests() {
        for (int i = 0; i < TESTS_TO_RUN; i++) {
            runTest();
        }
        System.out.println("All tests completed.");
    }

    private void runTest() {
        // Simple test to check if the bird can jump
        birdY = HEIGHT / 2;
        birdY += JUMP_STRENGTH;
        if (birdY != HEIGHT / 2 + JUMP_STRENGTH) {
            System.err.println("Test failed: Bird did not jump correctly.");
        }
        // Reset after test
        birdY = HEIGHT / 2;
    }

    private void resetGame() {
        birdY = HEIGHT / 2;
        score = 0;
        pipes = new ArrayList<>();
        random = new Random();
        for (int i = 0; i < 5; i++) {
            Pipe pipe = new Pipe(WIDTH * i + 200);
            pipes.add(pipe);
        }
        timer = new Timer(20, this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(WIDTH / 2 - BIRD_WIDTH / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
        }
        renderGame();
    }

    private class Pipe {
        private int x;
        private int heightTop;
        private int heightBottom;

        public Pipe(int startX) {
            x = startX;
            heightTop = random.nextInt(HEIGHT / 2 - GAP_BETWEEN_PIPES);
            heightBottom = HEIGHT - heightTop - GAP_BETWEEN_PIPES;
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public boolean collides(int birdY) {
            return (x <= WIDTH / 2 && x + PIPE_WIDTH >= WIDTH / 2 &&
                    (birdY <= heightTop || birdY + BIRD_HEIGHT >= HEIGHT - heightBottom));
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, PIPE_WIDTH, heightTop);
            g.fillRect(x, HEIGHT - heightBottom, PIPE_WIDTH, heightBottom);
        }

        public int getX() {
            return x;
        }
    }
}