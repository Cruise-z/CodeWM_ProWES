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
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_HEIGHT = 500;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 2;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_SPEED = 4;

    private Timer timer;
    private Random random;
    private int birdX;
    private int birdY;
    private int velocity;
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
                    velocity = FLAP_STRENGTH;
                }
            }
        });
        resetGame();
    }

    public void startGame() {
        timer.start();
        gameRunning = true;
    }

    public void updateGame() {
        birdY += velocity;
        velocity += GRAVITY;

        for (Pipe pipe : pipes) {
            pipe.move();
            if (pipe.getX() + PIPE_WIDTH < 0) {
                pipes.remove(pipe);
                score++;
            }
        }

        if (birdY + BIRD_HEIGHT > HEIGHT || birdY < 0 || checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - PIPE_WIDTH - PIPE_GAP) {
            addPipe();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (birdX < pipe.getX() + PIPE_WIDTH &&
                birdX + BIRD_WIDTH > pipe.getX() &&
                (birdY < pipe.getY() || birdY + BIRD_HEIGHT > pipe.getY() + PIPE_HEIGHT)) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        resetGame();
        startGame();
    }

    public void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test: Check if bird resets correctly
        resetGame();
        if (birdX != WIDTH / 2 || birdY != HEIGHT / 2 || velocity != 0 || !pipes.isEmpty() || score != 0 || !gameRunning) {
            System.out.println("Test failed: resetGame did not reset all values correctly.");
        } else {
            System.out.println("Test passed: resetGame reset all values correctly.");
        }
    }

    private void resetGame() {
        birdX = WIDTH / 2;
        birdY = HEIGHT / 2;
        velocity = 0;
        pipes = new ArrayList<>();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        random = new Random();
    }

    private void addPipe() {
        int pipeY = random.nextInt(HEIGHT - PIPE_HEIGHT - PIPE_GAP);
        pipes.add(new Pipe(WIDTH, pipeY));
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
        g.fillRect(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), pipe.getY(), PIPE_WIDTH, PIPE_HEIGHT);
            g.fillRect(pipe.getX(), pipe.getY() + PIPE_HEIGHT + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.getY() - PIPE_HEIGHT - PIPE_GAP);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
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
        private int x;
        private int y;

        public Pipe(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void move() {
            x -= PIPE_SPEED;
        }
    }
}