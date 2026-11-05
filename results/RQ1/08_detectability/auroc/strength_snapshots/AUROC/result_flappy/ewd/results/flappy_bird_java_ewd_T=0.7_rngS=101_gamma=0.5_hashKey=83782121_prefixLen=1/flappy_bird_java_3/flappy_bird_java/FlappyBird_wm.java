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

public class FlappyBird {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private JFrame frame;
    private Timer timer;
    private Bird bird;
    private List<Pipe> pipes;
    private Random random;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.addKeyListener(new ControlAdapter());
        frame.setLayout(null);

        bird = new Bird();
        pipes = new ArrayList<>();
        random = new Random();
        score = 0;
        gameRunning = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new).startGame();
    }

    public void startGame() {
        frame.setVisible(true);
        timer = new Timer(20, new GameLoopListener());
        timer.start();
    }

    public void updateGame() {
        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
        }
        removePassedPipes();
        addNewPipes();
        if (checkCollisions()) {
            restartGame();
        }
    }

    public void renderGame() {
        frame.repaint();
        frame.getGraphics().clearRect(0, 0, WIDTH, HEIGHT);
        bird.render(frame.getGraphics());
        for (Pipe pipe : pipes) {
            pipe.render(frame.getGraphics());
        }
        frame.getGraphics().setColor(Color.BLACK);
        frame.getGraphics().setFont(new Font("Arial", Font.BOLD, 24));
        frame.getGraphics().drawString("Score: " + score, 10, 30);
    }

    public boolean checkCollisions() {
        if (bird.getY() < 0 || bird.getY() + bird.getHeight() > HEIGHT) {
            return true;
        }
        for (Pipe pipe : pipes) {
            if (bird.getBounds().intersects(pipe.getBoundsTop()) || bird.getBounds().intersects(pipe.getBoundsBottom())) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        bird.reset();
        pipes.clear();
        score = 0;
        gameRunning = true;
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    private void addNewPipes() {
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - PIPE_WIDTH) {
            int pipeHeight = random.nextInt(HEIGHT - PIPE_GAP - 100) + 50;
            pipes.add(new Pipe(WIDTH, pipeHeight));
        }
    }

    private void removePassedPipes() {
        if (!pipes.isEmpty() && pipes.get(0).getX() + PIPE_WIDTH < 0) {
            pipes.remove(0);
            score++;
        }
    }

    private class GameLoopListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (gameRunning) {
                updateGame();
                renderGame();
            } else {
                timer.stop();
                runTests();
            }
        }
    }

    private class ControlAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                bird.flap();
            }
        }
    }

    private static class Bird {
        private static final int WIDTH = 30;
        private static final int HEIGHT = 20;
        private static final int X_POSITION = 100;

        private int y;
        private int velocity;

        public Bird() {
            reset();
        }

        public void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        public void flap() {
            velocity = FLAP_STRENGTH;
        }

        public void reset() {
            y = HEIGHT / 2;
            velocity = 0;
        }

        public void render(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillRect(X_POSITION, y, WIDTH, HEIGHT);
        }

        public int getX() {
            return X_POSITION;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return WIDTH;
        }

        public int getHeight() {
            return HEIGHT;
        }

        public Rectangle getBounds() {
            return new Rectangle(X_POSITION, y, WIDTH, HEIGHT);
        }
    }

    private static class Pipe {
        private static final int MIN_HEIGHT = 50;
        private static final int MAX_HEIGHT = HEIGHT - MIN_HEIGHT - PIPE_GAP;

        private int x;
        private int height;

        public Pipe(int x, int height) {
            this.x = x;
            this.height = height;
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public void render(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, PIPE_WIDTH, height);
            g.fillRect(x, height + PIPE_GAP, PIPE_WIDTH, HEIGHT);
        }

        public int getX() {
            return x;
        }

        public int getHeight() {
            return height;
        }

        public Rectangle getBoundsTop() {
            return new Rectangle(x, 0, PIPE_WIDTH, height);
        }

        public Rectangle getBoundsBottom() {
            return new Rectangle(x, height + PIPE_GAP, PIPE_WIDTH, HEIGHT);
        }
    }
}