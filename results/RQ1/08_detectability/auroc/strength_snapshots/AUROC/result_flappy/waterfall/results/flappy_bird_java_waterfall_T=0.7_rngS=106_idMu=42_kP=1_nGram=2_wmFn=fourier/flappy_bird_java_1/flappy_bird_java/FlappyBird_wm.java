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

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Pipe> pipes;
    private Random random;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        pipes = new ArrayList<>();
        random = new Random();
        timer = new Timer(20, this);
        timer.start();
    }

    public void startGame() {
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        pipes.clear();
        timer.start();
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

        for (Pipe pipe : pipes) {
            pipe.move();

            if (pipe.getX() == WIDTH / 2 && !pipe.isScored()) {
                score++;
                pipe.setScored(true);
            }

            if (checkCollision(pipe)) {
                gameRunning = false;
                timer.stop();
            }
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            addPipe();
        }

        if (birdY > HEIGHT || birdY < 0) {
            gameRunning = false;
            timer.stop();
        }
    }

    private void renderGame(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        g.setColor(Color.ORANGE);
        g.fillOval((WIDTH - BIRD_WIDTH) / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT);

        for (Pipe pipe : pipes) {
            g.setColor(Color.GREEN);
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);

        if (!gameRunning) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        }
    }

    private boolean checkCollision(Pipe pipe) {
        Rectangle birdRect = new Rectangle((WIDTH - BIRD_WIDTH) / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT);
        Rectangle topPipeRect = new Rectangle(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
        Rectangle bottomPipeRect = new Rectangle(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());

        return birdRect.intersects(topPipeRect) || birdRect.intersects(bottomPipeRect);
    }

    private void restartGame() {
        startGame();
    }

    private void addPipe() {
        int topHeight = random.nextInt(HEIGHT - PIPE_GAP - 50) + 50;
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    public void runTests() {
        // Simple self-test to ensure the game components are initialized correctly
        assert birdY == HEIGHT / 2 : "Bird Y position should be initialized to the middle of the screen";
        assert score == 0 : "Score should be initialized to zero";
        assert gameRunning : "Game should be running initially";
        assert pipes.isEmpty() : "Pipes list should be empty initially";
        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        flappyBird.runTests();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                birdY += JUMP_STRENGTH;
            }
        }
    }

    private class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;
        private boolean scored;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = topHeight + PIPE_GAP;
            this.scored = false;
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

        public boolean isScored() {
            return scored;
        }

        public void setScored(boolean scored) {
            this.scored = scored;
        }
    }
}