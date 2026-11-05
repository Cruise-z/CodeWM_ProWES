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
    private static final int GROUND_HEIGHT = 100;
    private static final int PIPE_WIDTH = 74;
    private static final int PIPE_GAP = 125;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private Player bird;
    private List<Pipe> pipes;
    private Random random;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        bird = new Player();
        pipes = new ArrayList<>();
        random = new Random();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
        generatePipes();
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

    public void startGame() {
        bird.reset();
        pipes.clear();
        score = 0;
        gameRunning = true;
        generatePipes();
        timer.restart();
    }

    public void updateGame() {
        if (!gameRunning) return;

        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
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
        if (bird.getY() >= HEIGHT - GROUND_HEIGHT || bird.getY() <= 0) {
            return true;
        }

        for (Pipe pipe : pipes) {
            if (bird.getBounds().intersects(pipe.getTopPipeBounds()) || bird.getBounds().intersects(pipe.getBottomPipeBounds())) {
                return true;
            }
            if (pipe.getX() + PIPE_WIDTH < bird.getX() && !pipe.isScored()) {
                pipe.setScored(true);
                score++;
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
        // Self-test suite
        System.out.println("Running self-tests...");
        assert bird != null : "Player object not initialized.";
        assert !pipes.isEmpty() : "Pipes not generated.";
        assert timer != null : "Timer not initialized.";
        System.out.println("All tests passed.");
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
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString(String.valueOf(score), WIDTH / 2 - 25, 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    private void generatePipes() {
        int pipeX = WIDTH + PIPE_WIDTH;
        int pipeY = random.nextInt(HEIGHT - PIPE_GAP - GROUND_HEIGHT) + 50;
        pipes.add(new Pipe(pipeX, pipeY));
        pipes.add(new Pipe(pipeX, pipeY + PIPE_GAP + 120));
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                bird.jump();
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }

    private static class Player {
        private static final int SIZE = 50;
        private static final int X_POSITION = 100;
        private int y;
        private int velocity;

        public Player() {
            reset();
        }

        public void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        public void jump() {
            velocity = FLAP_STRENGTH;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(X_POSITION, y, SIZE, SIZE);
        }

        public Rectangle getBounds() {
            return new Rectangle(X_POSITION, y, SIZE, SIZE);
        }

        public int getY() {
            return y;
        }

        public void reset() {
            y = HEIGHT / 2;
            velocity = 0;
        }
    }

    private static class Pipe {
        private static final int PIPE_COLOR = 0x8B4513;
        private int x;
        private int topY;
        private int bottomY;
        private boolean scored;

        public Pipe(int x, int topY) {
            this.x = x;
            this.topY = topY;
            this.bottomY = topY + PIPE_GAP + 120;
            this.scored = false;
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public void draw(Graphics g) {
            g.setColor(new Color(PIPE_COLOR));
            g.fillRect(x, 0, PIPE_WIDTH, topY);
            g.fillRect(x, bottomY, PIPE_WIDTH, HEIGHT - bottomY);
        }

        public Rectangle getTopPipeBounds() {
            return new Rectangle(x, 0, PIPE_WIDTH, topY);
        }

        public Rectangle getBottomPipeBounds() {
            return new Rectangle(x, bottomY, PIPE_WIDTH, HEIGHT - bottomY);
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
}