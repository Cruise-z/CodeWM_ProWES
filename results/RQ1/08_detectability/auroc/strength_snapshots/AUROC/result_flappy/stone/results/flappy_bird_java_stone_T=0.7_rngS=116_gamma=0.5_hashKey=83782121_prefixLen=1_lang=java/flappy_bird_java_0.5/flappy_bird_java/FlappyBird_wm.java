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
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_SPEED = 3;

    private Timer timer;
    private Random random;
    private int score;
    private boolean gameRunning;
    private int birdX;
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
                    birdY += FLAP_STRENGTH;
                }
            }
        });
        initializeGame();
    }

    private void initializeGame() {
        score = 0;
        gameRunning = true;
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        pipes = new ArrayList<>();
        random = new Random();
        timer = new Timer(20, this);
        timer.start();
        generatePipes();
    }

    private void generatePipes() {
        int pipeY = random.nextInt(HEIGHT - PIPE_HEIGHT - PIPE_GAP) + PIPE_HEIGHT + PIPE_GAP;
        pipes.add(new Pipe(WIDTH, pipeY));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getY() - PIPE_HEIGHT);
            g.fillRect(pipe.getX(), pipe.getY() + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.getY() - PIPE_GAP);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdY += GRAVITY;
        movePipes();
        checkCollisions();
        removeOffscreenPipes();
        updateScore();
    }

    private void movePipes() {
        for (Pipe pipe : pipes) {
            pipe.setX(pipe.getX() - PIPE_SPEED);
        }
    }

    private void checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            gameRunning = false;
            timer.stop();
            return;
        }
        for (Pipe pipe : pipes) {
            if (birdX < pipe.getX() + PIPE_WIDTH &&
                birdX + BIRD_WIDTH > pipe.getX() &&
                (birdY < pipe.getY() - PIPE_HEIGHT || birdY + BIRD_HEIGHT > pipe.getY() + PIPE_GAP)) {
                gameRunning = false;
                timer.stop();
                return;
            }
        }
    }

    private void removeOffscreenPipes() {
        pipes.removeIf(pipe -> pipe.getX() < -PIPE_WIDTH);
    }

    private void updateScore() {
        for (Pipe pipe : pipes) {
            if (pipe.getX() == birdX - PIPE_WIDTH) {
                score++;
            }
        }
    }

    private void restartGame() {
        pipes.clear();
        initializeGame();
    }

    private void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    public void startGame() {
        JFrame frame = new JFrame("Flappy Bird Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlappyBird game = new FlappyBird();
            game.startGame();
            game.runTests();
        });
    }

    private static class Pipe {
        private int x;
        private final int y;

        public Pipe(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }
    }
}