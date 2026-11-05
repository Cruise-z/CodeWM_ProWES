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
    private static final int GROUND_HEIGHT = 100;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private Bird bird;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        bird = new Bird();
        pipes = new ArrayList<>();
        gameRunning = true;
        score = 0;
        timer = new Timer(20, this);
        timer.start();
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

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
        }
        repaint();
    }

    private void updateGame() {
        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
        }
        removePassedPipes();
        generatePipes();
        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    private void generatePipes() {
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 300) {
            int height = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP - 50)) + 50;
            pipes.add(new Pipe(WIDTH, height));
        }
    }

    private void removePassedPipes() {
        pipes.removeIf(pipe -> pipe.getX() + PIPE_WIDTH < 0);
    }

    private boolean checkCollisions() {
        if (bird.getY() >= HEIGHT - GROUND_HEIGHT || bird.getY() <= 0) {
            return true;
        }
        for (Pipe pipe : pipes) {
            if (bird.getBounds().intersects(pipe.getTopPipeBounds()) || bird.getBounds().intersects(pipe.getBottomPipeBounds())) {
                return true;
            }
            if (pipe.getX() == bird.getX() && !pipe.isScored()) {
                score++;
                pipe.setScored(true);
            }
        }
        return false;
    }

    private void restartGame() {
        bird.reset();
        pipes.clear();
        score = 0;
        gameRunning = true;
        timer.restart();
    }

    private void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    private class MyKeyAdapter extends KeyAdapter {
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
        private static final int SIZE = 30;
        private int x;
        private int y;
        private int velocity;

        public Bird() {
            reset();
        }

        public void update() {
            y += velocity;
            velocity += GRAVITY;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, SIZE, SIZE);
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, SIZE, SIZE);
        }

        public void flap() {
            velocity = FLAP_STRENGTH;
        }

        public void reset() {
            x = 100;
            y = HEIGHT / 2;
            velocity = 0;
        }
    }

    private class Pipe {
        private int x;
        private int topHeight;
        private boolean scored;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.scored = false;
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, topHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - GROUND_HEIGHT - topHeight - PIPE_GAP);
        }

        public Rectangle getTopPipeBounds() {
            return new Rectangle(x, 0, PIPE_WIDTH, topHeight);
        }

        public Rectangle getBottomPipeBounds() {
            return new Rectangle(x, topHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - GROUND_HEIGHT - topHeight - PIPE_GAP);
        }

        public int getX() {
            return x;
        }

        public boolean isScored() {
            return scored;
        }

        public void setScored(boolean scored) {
            this.scored = scored;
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
        game.runTests();
    }
}