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
    private static final int GROUND_HEIGHT = 50;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;
    private static final int PIPE_SPEED = 5;
    private static final int PIPE_SPAWN_INTERVAL = 100;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private Bird bird;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new ControlAdapter());
        resetGame();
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
    }

    public void startGame() {
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
        }

        removeOffScreenPipes();
        spawnPipes();

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        bird.draw(g);
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GREEN);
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
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (bird.collidesWith(pipe)) {
                return true;
            }
        }
        return bird.getY() + BIRD_SIZE > HEIGHT - GROUND_HEIGHT || bird.getY() < 0;
    }

    public void restartGame() {
        resetGame();
        startGame();
    }

    private void resetGame() {
        score = 0;
        bird = new Bird(WIDTH / 4, HEIGHT / 2);
        pipes = new ArrayList<>();
    }

    private void spawnPipes() {
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - PIPE_SPAWN_INTERVAL) {
            int pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP - 50)) + 50;
            pipes.add(new Pipe(WIDTH, pipeHeight));
        }
    }

    private void removeOffScreenPipes() {
        pipes.removeIf(pipe -> pipe.getX() + PIPE_WIDTH < 0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    public void runTests() {
        // Self-test suite implementation goes here
        System.out.println("Running tests...");
        // Example test: Check initial score
        assert score == 0 : "Initial score should be 0";
        // Add more tests as needed
        System.out.println("All tests passed.");
    }

    private class ControlAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                bird.flap();
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }

    private class Bird {
        private int x;
        private int y;
        private int velocity;

        public Bird(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocity = 0;
        }

        public void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, BIRD_SIZE, BIRD_SIZE);
        }

        public void flap() {
            velocity = FLAP_STRENGTH;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public boolean collidesWith(Pipe pipe) {
            return x < pipe.getX() + PIPE_WIDTH &&
                   x + BIRD_SIZE > pipe.getX() &&
                   (y < pipe.getTopHeight() || y + BIRD_SIZE > pipe.getBottomY());
        }
    }

    private class Pipe {
        private int x;
        private int topHeight;
        private int bottomY;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomY = topHeight + PIPE_GAP;
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN.darker());
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, bottomY, PIPE_WIDTH, HEIGHT - bottomY - GROUND_HEIGHT);
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public int getBottomY() {
            return bottomY;
        }
    }
}