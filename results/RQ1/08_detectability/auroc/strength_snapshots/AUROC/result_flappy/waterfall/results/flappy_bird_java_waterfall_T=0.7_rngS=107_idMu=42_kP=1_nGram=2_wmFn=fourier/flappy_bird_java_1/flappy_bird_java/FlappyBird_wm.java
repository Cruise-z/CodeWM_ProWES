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
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_SPEED = 5;
    private static final int PIPE_SPAWN_INTERVAL = 100;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Pipe> pipes;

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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        game.startGame();
        game.runTests();
    }

    public void startGame() {
        gameRunning = true;
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        birdY += GRAVITY;

        for (Pipe pipe : pipes) {
            pipe.move();
        }

        if (pipes.get(pipes.size() - 1).getX() < WIDTH - PIPE_SPAWN_INTERVAL) {
            spawnPipe();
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
            if (pipe.collidesWith(birdY)) {
                return true;
            }
        }
        return birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT;
    }

    public void restartGame() {
        resetGame();
        startGame();
    }

    public void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test: Check if the bird resets correctly
        resetGame();
        if (score != 0 || birdY != HEIGHT / 2 || !pipes.isEmpty()) {
            System.err.println("Test failed: resetGame() did not reset the game state properly.");
        } else {
            System.out.println("Test passed: resetGame() correctly reset the game state.");
        }
        // Add more tests as necessary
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
        for (Pipe pipe : pipes) {
            g.setColor(Color.GREEN);
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void resetGame() {
        score = 0;
        birdY = HEIGHT / 2;
        pipes = new ArrayList<>();
        spawnPipe();
        timer = new Timer(20, this);
    }

    private void spawnPipe() {
        int topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    private class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = topHeight + PIPE_GAP;
        }

        public void move() {
            x -= PIPE_SPEED;
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public int getBottomHeight() {
            return bottomHeight;
        }

        public boolean collidesWith(int birdY) {
            return x <= WIDTH / 4 + BIRD_WIDTH && x + PIPE_WIDTH >= WIDTH / 4 &&
                    (birdY <= topHeight || birdY + BIRD_HEIGHT >= bottomHeight);
        }
    }
}