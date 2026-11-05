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
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 2;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_SPEED = 4;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private Bird bird;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    bird.flap();
                }
            }
        });

        initializeGame();
    }

    private void initializeGame() {
        score = 0;
        gameRunning = true;
        bird = new Bird(WIDTH / 4, HEIGHT / 2);
        pipes = new ArrayList<>();
        pipes.add(new Pipe(WIDTH));
        timer = new Timer(20, this);
        timer.start();
    }

    public void startGame() {
        if (!gameRunning) {
            initializeGame();
        }
    }

    public void updateGame() {
        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
        }
        removeOffScreenPipes();
        generateNewPipes();
        if (checkCollisions()) {
            restartGame();
        }
    }

    private void removeOffScreenPipes() {
        pipes.removeIf(pipe -> pipe.getX() < -PIPE_WIDTH);
    }

    private void generateNewPipes() {
        Pipe lastPipe = pipes.get(pipes.size() - 1);
        if (lastPipe.getX() < WIDTH - PIPE_WIDTH - PIPE_GAP) {
            pipes.add(new Pipe(WIDTH));
        }
    }

    public void renderGame() {
        repaint();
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
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(bird.getX(), bird.getY(), BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN.darker());
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    public boolean checkCollisions() {
        if (bird.getY() + BIRD_HEIGHT >= HEIGHT - GROUND_HEIGHT || bird.getY() <= 0) {
            return true;
        }
        for (Pipe pipe : pipes) {
            if (bird.getX() + BIRD_WIDTH > pipe.getX() && bird.getX() < pipe.getX() + PIPE_WIDTH) {
                if (bird.getY() < pipe.getTopHeight() || bird.getY() + BIRD_HEIGHT > pipe.getBottomHeight()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void restartGame() {
        gameRunning = false;
        timer.stop();
        JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        startGame();
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests(); // Run tests after setting up the game window
    }

    private static class Bird {
        private int x;
        private int y;
        private int velocity;

        public Bird(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocity = 0;
        }

        public void flap() {
            velocity = FLAP_STRENGTH;
        }

        public void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }

    private static class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x) {
            this.x = x;
            int gapPosition = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP)) + 50;
            this.topHeight = gapPosition;
            this.bottomHeight = gapPosition + PIPE_GAP;
        }

        public void update() {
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
    }
}