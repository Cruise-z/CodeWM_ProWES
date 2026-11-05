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
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private Bird bird;
    private List<Pipe> pipes;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        bird = new Bird();
        pipes = new ArrayList<>();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void startGame() {
        bird = new Bird();
        pipes.clear();
        score = 0;
        gameRunning = true;
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }
        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
        }
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            addNewPipe();
        }
        removePassedPipes();
        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (bird.getBounds().intersects(pipe.getUpperPipeBounds()) || bird.getBounds().intersects(pipe.getLowerPipeBounds())) {
                return true;
            }
        }
        if (bird.getY() >= HEIGHT - GROUND_HEIGHT || bird.getY() <= 0) {
            return true;
        }
        return false;
    }

    public void restartGame() {
        if (!gameRunning) {
            startGame();
            timer.restart();
        }
    }

    public void runTests() {
        // Implement test cases here
        System.out.println("Running tests...");
        // Example test: Check if bird jumps correctly
        bird.jump();
        if (bird.getYVelocity() == JUMP_STRENGTH) {
            System.out.println("Jump test passed.");
        } else {
            System.out.println("Jump test failed.");
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        bird.draw(g);
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }
        drawGround(g);
        drawScore(g);
    }

    private void drawGround(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    private void addNewPipe() {
        int pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 50;
        Pipe pipe = new Pipe(WIDTH, pipeHeight);
        pipes.add(pipe);
    }

    private void removePassedPipes() {
        if (!pipes.isEmpty() && pipes.get(0).getX() < -PIPE_WIDTH) {
            pipes.remove(0);
            score++;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                bird.jump();
            } else if (e.getKeyCode() == KeyEvent.VK_R) {
                restartGame();
            }
        }
    }

    private class Bird {
        private static final int BIRD_SIZE = 30;
        private int x;
        private int y;
        private int yVelocity;

        public Bird() {
            x = 100;
            y = HEIGHT / 2;
            yVelocity = 0;
        }

        public void update() {
            y += yVelocity;
            yVelocity += GRAVITY;
        }

        public void jump() {
            yVelocity = JUMP_STRENGTH;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, BIRD_SIZE, BIRD_SIZE);
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BIRD_SIZE, BIRD_SIZE);
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getYVelocity() {
            return yVelocity;
        }
    }

    private class Pipe {
        private int x;
        private int upperPipeHeight;
        private int lowerPipeHeight;

        public Pipe(int x, int upperPipeHeight) {
            this.x = x;
            this.upperPipeHeight = upperPipeHeight;
            this.lowerPipeHeight = HEIGHT - GROUND_HEIGHT - upperPipeHeight - PIPE_GAP;
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            // Draw upper pipe
            g.fillRect(x, 0, PIPE_WIDTH, upperPipeHeight);
            // Draw lower pipe
            g.fillRect(x, upperPipeHeight + PIPE_GAP, PIPE_WIDTH, lowerPipeHeight);
        }

        public int getX() {
            return x;
        }

        public Rectangle getUpperPipeBounds() {
            return new Rectangle(x, 0, PIPE_WIDTH, upperPipeHeight);
        }

        public Rectangle getLowerPipeBounds() {
            return new Rectangle(x, upperPipeHeight + PIPE_GAP, PIPE_WIDTH, lowerPipeHeight);
        }
    }
}