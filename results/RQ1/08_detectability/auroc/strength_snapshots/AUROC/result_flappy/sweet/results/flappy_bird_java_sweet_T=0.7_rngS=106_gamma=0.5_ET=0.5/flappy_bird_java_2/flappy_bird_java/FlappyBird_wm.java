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
    private static final int GROUND_HEIGHT = 100;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;
    private static final int PIPE_SPEED = 4;

    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private List<Pipe> pipes;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = FLAP_STRENGTH;
                }
            }
        });
        initializeGame();
    }

    private void initializeGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipes = new ArrayList<>();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void startGame() {
        initializeGame();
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

        removeOffScreenPipes();
        generatePipes();
        checkCollisions();
    }

    private void removeOffScreenPipes() {
        pipes.removeIf(pipe -> pipe.x + PIPE_WIDTH < 0);
    }

    private void generatePipes() {
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - 200) {
            Random random = new Random();
            int pipeHeight = random.nextInt(HEIGHT - GROUND_HEIGHT - PIPE_GAP) + PIPE_GAP;
            pipes.add(new Pipe(WIDTH, pipeHeight));
        }
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawGround(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.height - PIPE_GAP / 2);
            g.fillRect(pipe.x, pipe.height + PIPE_GAP / 2, PIPE_WIDTH, HEIGHT - pipe.height - PIPE_GAP / 2);
        }
    }

    private void drawGround(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 120, HEIGHT / 2);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Press SPACE to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 40);
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY + BIRD_SIZE > HEIGHT - GROUND_HEIGHT) {
            gameRunning = false;
            return true;
        }

        for (Pipe pipe : pipes) {
            if (birdY < pipe.height - PIPE_GAP / 2 || birdY + BIRD_SIZE > pipe.height + PIPE_GAP / 2) {
                if (pipe.x < WIDTH / 4 + BIRD_SIZE && pipe.x + PIPE_WIDTH > WIDTH / 4) {
                    gameRunning = false;
                    return true;
                }
            }
        }

        for (Pipe pipe : pipes) {
            if (pipe.x + PIPE_WIDTH < WIDTH / 4 && !pipe.scored) {
                score++;
                pipe.scored = true;
            }
        }

        return false;
    }

    public void restartGame() {
        if (!gameRunning && timer.isRunning()) {
            initializeGame();
            repaint();
        }
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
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
        game.runTests();
    }

    private static class Pipe {
        int x;
        int height;
        boolean scored;

        Pipe(int x, int height) {
            this.x = x;
            this.height = height;
            this.scored = false;
        }
    }
}