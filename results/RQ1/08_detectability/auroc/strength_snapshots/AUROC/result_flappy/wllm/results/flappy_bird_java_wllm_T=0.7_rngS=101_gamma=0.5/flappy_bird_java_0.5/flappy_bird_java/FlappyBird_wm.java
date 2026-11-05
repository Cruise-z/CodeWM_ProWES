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
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_SPEED = 3;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdX, birdY;
    private int birdVelocityY;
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
                    birdVelocityY = JUMP_STRENGTH;
                }
            }
        });
        resetGame();
    }

    public void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        startGame();
        runTests();
    }

    public void startGame() {
        resetGame();
        timer.start();
    }

    public void updateGame() {
        birdVelocityY += GRAVITY;
        birdY += birdVelocityY;

        for (Pipe pipe : pipes) {
            pipe.move();
            if (pipe.getX() + PIPE_WIDTH < 0) {
                pipes.remove(pipe);
                score++;
            }
        }

        if (birdY + BIRD_HEIGHT > HEIGHT - GROUND_HEIGHT || birdY < 0 || checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }

        repaint();
    }

    public void renderGame(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);

        g.setColor(Color.GRAY);
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);

        if (!gameRunning) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        }
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (birdX + BIRD_WIDTH > pipe.getX() && birdX < pipe.getX() + PIPE_WIDTH) {
                if (birdY < pipe.getTopHeight() || birdY + BIRD_HEIGHT > pipe.getBottomY()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void restartGame() {
        resetGame();
        timer.start();
    }

    public void runTests() {
        // Simple test to ensure the bird starts at the correct position
        assert birdX == WIDTH / 2 - BIRD_WIDTH / 2;
        assert birdY == HEIGHT / 2 - BIRD_HEIGHT / 2;

        // Test jump functionality
        birdVelocityY = JUMP_STRENGTH;
        updateGame();
        assert birdY == HEIGHT / 2 - BIRD_HEIGHT / 2 + birdVelocityY;

        // Test gravity
        updateGame();
        assert birdY == HEIGHT / 2 - BIRD_HEIGHT / 2 + birdVelocityY + GRAVITY;

        System.out.println("All tests passed.");
    }

    private void resetGame() {
        score = 0;
        gameRunning = true;
        birdX = WIDTH / 2 - BIRD_WIDTH / 2;
        birdY = HEIGHT / 2 - BIRD_HEIGHT / 2;
        birdVelocityY = 0;
        pipes = new ArrayList<>();
        random = new Random();
        timer = new Timer(20, this);
        generatePipes();
    }

    private void generatePipes() {
        int pipeX = WIDTH;
        while (pipeX < WIDTH * 2) {
            int topHeight = random.nextInt(HEIGHT - GROUND_HEIGHT - PIPE_GAP) + 50;
            pipes.add(new Pipe(pipeX, topHeight));
            pipeX += PIPE_WIDTH * 3;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private static class Pipe {
        private int x;
        private int topHeight;
        private int bottomY;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomY = topHeight + PIPE_GAP;
        }

        public void move() {
            x -= PIPE_SPEED;
        }

        public void draw(Graphics g) {
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, bottomY, PIPE_WIDTH, HEIGHT - bottomY - GROUND_HEIGHT);
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public int getBottomY() {
            return bottomY;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FlappyBird().main(args));
    }
}