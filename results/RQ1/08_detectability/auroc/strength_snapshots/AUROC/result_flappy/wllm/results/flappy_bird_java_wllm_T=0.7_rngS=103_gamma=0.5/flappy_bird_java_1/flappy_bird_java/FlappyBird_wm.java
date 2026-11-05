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
    private static final int PIPE_SPEED = 3;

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
        bird = new Bird();
        pipes = new ArrayList<>();
        timer = new Timer(20, this);
        timer.start();
    }

    public void startGame() {
        initializeGame();
        repaint();
    }

    public void updateGame() {
        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
        }
        removeOffScreenPipes();
        generatePipes();
        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    private void removeOffScreenPipes() {
        pipes.removeIf(pipe -> pipe.getX() < -PIPE_WIDTH);
    }

    private void generatePipes() {
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - PIPE_WIDTH * 2) {
            int pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP - BIRD_SIZE)) + BIRD_SIZE;
            pipes.add(new Pipe(WIDTH, pipeHeight));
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
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(bird.getX(), bird.getY(), BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        for (Pipe pipe : pipes) {
            g.setColor(Color.GREEN);
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
        }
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
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Press SPACE to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 40);
    }

    public boolean checkCollisions() {
        if (bird.getY() <= 0 || bird.getY() + BIRD_SIZE >= HEIGHT - GROUND_HEIGHT) {
            return true;
        }
        for (Pipe pipe : pipes) {
            if (bird.intersects(pipe)) {
                return true;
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
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            score++;
        }
        renderGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests(); // Run tests when the game starts
    }

    private static class Bird {
        private static final int GRAVITY = 2;
        private static final int FLAP_STRENGTH = -20;

        private int x;
        private int y;
        private int velocity;

        public Bird() {
            x = WIDTH / 4;
            y = HEIGHT / 2;
            velocity = 0;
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

        public boolean intersects(Pipe pipe) {
            Rectangle birdRect = new Rectangle(x, y, BIRD_SIZE, BIRD_SIZE);
            Rectangle topPipeRect = new Rectangle(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            Rectangle bottomPipeRect = new Rectangle(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
            return birdRect.intersects(topPipeRect) || birdRect.intersects(bottomPipeRect);
        }
    }

    private static class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = topHeight + PIPE_GAP;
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