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
    private static final int FPS = 60;

    private Timer timer;
    private Random random;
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
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });

        resetGame();
        timer = new Timer(1000 / FPS, this);
        timer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests();
    }

    public void startGame() {
        gameRunning = true;
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Pipe pipe : pipes) {
            pipe.update();
        }

        if (checkCollisions()) {
            gameRunning = false;
        }

        repaint();
    }

    public void renderGame(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - 150, WIDTH, 150); // Ground

        g.setColor(Color.YELLOW);
        g.fillRect(0, 0, WIDTH, HEIGHT - 150); // Sky

        g.setColor(Color.RED);
        for (Pipe pipe : pipes) {
            pipe.render(g);
        }

        g.setColor(Color.ORANGE);
        g.fillRect(WIDTH / 2 - BIRD_WIDTH / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT); // Bird

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (pipe.collidesWith(birdY)) {
                return true;
            }
        }

        return birdY <= 0 || birdY >= HEIGHT - 150 - BIRD_HEIGHT;
    }

    public void restartGame() {
        resetGame();
        gameRunning = true;
    }

    public void runTests() {
        // Simple test to ensure the game starts and updates correctly
        startGame();
        updateGame();
        System.out.println("Test passed: Game started and updated without errors.");
    }

    private void resetGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipes = new ArrayList<>();
        pipes.add(new Pipe(WIDTH));
        pipes.add(new Pipe(WIDTH + WIDTH / 2));
        score = 0;
        gameRunning = false;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
    }

    private class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x) {
            this.x = x;
            random = new Random();
            topHeight = random.nextInt(HEIGHT - 200);
            bottomHeight = topHeight + PIPE_GAP;
        }

        public void update() {
            x -= PIPE_SPEED;
            if (x + PIPE_WIDTH < 0) {
                x = WIDTH;
                topHeight = random.nextInt(HEIGHT - 200);
                bottomHeight = topHeight + PIPE_GAP;
                score++;
            }
        }

        public void render(Graphics g) {
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, bottomHeight, PIPE_WIDTH, HEIGHT - bottomHeight);
        }

        public boolean collidesWith(int birdY) {
            return (x < WIDTH / 2 + BIRD_WIDTH / 2 && x + PIPE_WIDTH > WIDTH / 2 - BIRD_WIDTH / 2) &&
                   (birdY < topHeight || birdY + BIRD_HEIGHT > bottomHeight);
        }
    }
}