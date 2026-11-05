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
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        pipes = new ArrayList<>();
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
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
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, WIDTH - 120, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 3, HEIGHT / 2);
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
        updatePipes();
        checkCollisions();
    }

    private void updatePipes() {
        for (Pipe pipe : pipes) {
            pipe.setX(pipe.getX() - PIPE_SPEED);
        }
        if (!pipes.isEmpty() && pipes.get(0).getX() < -PIPE_WIDTH) {
            pipes.remove(0);
            score++;
        }
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            addNewPipe();
        }
    }

    private void addNewPipe() {
        int topHeight = RANDOM.nextInt(HEIGHT / 2) + 50;
        pipes.add(new Pipe(WIDTH, topHeight, topHeight + PIPE_GAP));
    }

    private void checkCollisions() {
        for (Pipe pipe : pipes) {
            if (birdX < pipe.getX() + PIPE_WIDTH &&
                birdX + BIRD_WIDTH > pipe.getX() &&
                (birdY < pipe.getTopHeight() || birdY + BIRD_HEIGHT > pipe.getBottomHeight())) {
                gameRunning = false;
                timer.stop();
                return;
            }
        }
        if (birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void restartGame() {
        initializeGame();
        repaint();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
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
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x, int topHeight, int bottomHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = bottomHeight;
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