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
        JFrame frame = new JFrame("Flappy Bird");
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
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += JUMP_STRENGTH;
                }
            }
        });
        initGame();
    }

    private void initGame() {
        score = 0;
        gameRunning = true;
        birdY = HEIGHT / 2;
        pipes = new ArrayList<>();
        timer = new Timer(20, this);
        timer.start();
    }

    public void startGame() {
        initGame();
        repaint();
    }

    public void updateGame() {
        birdY += GRAVITY;
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - PIPE_WIDTH * 2) {
            addPipe();
        }
        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
        repaint();
    }

    public void renderGame() {
        if (gameRunning) {
            Graphics g = getGraphics();
            g.setColor(Color.CYAN);
            g.fillRect(0, 0, WIDTH, HEIGHT);

            g.setColor(Color.YELLOW);
            g.fillRect(WIDTH / 2 - BIRD_WIDTH / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT);

            for (Pipe pipe : pipes) {
                g.setColor(Color.GREEN);
                g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.topHeight);
                g.fillRect(pipe.x, pipe.bottomHeight, PIPE_WIDTH, HEIGHT - pipe.bottomHeight);
            }

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Score: " + score, 10, 30);
        } else {
            Graphics g = getGraphics();
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Press SPACE to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 50);
        }
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            return true;
        }
        for (Pipe pipe : pipes) {
            if (pipe.x < WIDTH / 2 + BIRD_WIDTH / 2 && pipe.x + PIPE_WIDTH > WIDTH / 2 - BIRD_WIDTH / 2) {
                if (birdY < pipe.topHeight || birdY + BIRD_HEIGHT > pipe.bottomHeight) {
                    return true;
                }
                if (pipe.x + PIPE_WIDTH > WIDTH / 2 - BIRD_WIDTH / 2 && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
            }
        }
        return false;
    }

    public void restartGame() {
        initGame();
    }

    public void runTests() {
        // Placeholder for test cases
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
        }
    }

    private void addPipe() {
        int topHeight = RANDOM.nextInt(HEIGHT - PIPE_GAP);
        Pipe pipe = new Pipe(WIDTH, topHeight, topHeight + PIPE_GAP);
        pipes.add(pipe);
    }

    private static class Pipe {
        int x;
        int topHeight;
        int bottomHeight;
        boolean scored;

        Pipe(int x, int topHeight, int bottomHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = bottomHeight;
            this.scored = false;
        }

        void move() {
            x -= PIPE_SPEED;
        }
    }
}