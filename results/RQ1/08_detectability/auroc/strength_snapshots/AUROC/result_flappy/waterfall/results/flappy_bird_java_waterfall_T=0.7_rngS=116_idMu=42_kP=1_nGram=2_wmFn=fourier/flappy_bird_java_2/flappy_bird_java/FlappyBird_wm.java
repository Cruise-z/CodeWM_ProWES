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
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;
    private static final Random RANDOM = new Random();

    private int score;
    private boolean gameRunning;
    private Timer timer;
    private int birdY;
    private List<Pipe> pipes;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        game.startGame();
    }

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        pipes = new ArrayList<>();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += JUMP_STRENGTH;
                }
            }
        });
        setFocusable(true);
    }

    public void startGame() {
        score = 0;
        birdY = HEIGHT / 2;
        pipes.clear();
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        birdY += GRAVITY;

        for (Pipe pipe : pipes) {
            pipe.x -= PIPE_SPEED;
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - 200) {
            int gapPosition = RANDOM.nextInt(HEIGHT - PIPE_GAP);
            pipes.add(new Pipe(WIDTH, gapPosition));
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
        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            return true;
        }

        for (Pipe pipe : pipes) {
            if (birdY < pipe.gapPosition || birdY + BIRD_HEIGHT > pipe.gapPosition + PIPE_GAP) {
                if (pipe.x < BIRD_WIDTH && pipe.x + PIPE_WIDTH > 0) {
                    return true;
                }
            } else {
                if (pipe.x < 0 && pipe.x + PIPE_WIDTH > 0) {
                    score++;
                }
            }
        }
        return false;
    }

    public void restartGame() {
        if (!gameRunning) {
            startGame();
        }
    }

    public void runTests() {
        // Self-test suite can be implemented here if necessary
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(50, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.gapPosition);
            g.fillRect(pipe.x, pipe.gapPosition + PIPE_GAP, PIPE_WIDTH, HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }

    private static class Pipe {
        int x;
        int gapPosition;

        Pipe(int x, int gapPosition) {
            this.x = x;
            this.gapPosition = gapPosition;
        }
    }
}