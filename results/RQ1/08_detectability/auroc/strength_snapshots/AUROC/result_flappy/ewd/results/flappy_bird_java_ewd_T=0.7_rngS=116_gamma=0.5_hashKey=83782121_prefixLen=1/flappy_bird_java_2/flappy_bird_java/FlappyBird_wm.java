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
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_SPEED = 5;
    private static final Random RANDOM = new Random();

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdX, birdY, birdVelocity;
    private List<Pipe> pipes;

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
        score = 0;
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipes = new ArrayList<>();
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 2 - 120, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT) {
            gameRunning = false;
            return;
        }

        for (Pipe pipe : pipes) {
            pipe.setX(pipe.getX() - PIPE_SPEED);
            if (pipe.getX() + PIPE_WIDTH < 0) {
                pipes.remove(pipe);
                score++;
                continue;
            }

            if (checkCollision(pipe)) {
                gameRunning = false;
                return;
            }
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - PIPE_WIDTH * 3) {
            addNewPipe();
        }
    }

    private boolean checkCollision(Pipe pipe) {
        int pipeTopHeight = pipe.getTopHeight();
        int pipeBottomHeight = pipe.getBottomHeight();
        int pipeX = pipe.getX();

        return (birdX < pipeX + PIPE_WIDTH && birdX + BIRD_WIDTH > pipeX &&
                (birdY < pipeTopHeight || birdY + BIRD_HEIGHT > pipeBottomHeight));
    }

    private void addNewPipe() {
        int topHeight = RANDOM.nextInt(HEIGHT - PIPE_GAP - 100) + 50;
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    private void restartGame() {
        initializeGame();
        repaint();
    }

    private void runTests() {
        // Implement test cases here
        System.out.println("Running tests...");
        // Example test: Check if the bird starts at the correct position
        initializeGame();
        assert birdX == WIDTH / 4 : "Bird X position incorrect on game start";
        assert birdY == HEIGHT / 2 : "Bird Y position incorrect on game start";
        System.out.println("All tests passed.");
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

    private static class Pipe {
        private int x;
        private final int topHeight;
        private final int bottomHeight;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = topHeight + PIPE_GAP;
        }

        public int getX() {
            return x;
        }

        public void setX(int x) {
            this.x = x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public int getBottomHeight() {
            return bottomHeight;
        }
    }
}