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
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;
    private static final int PIPE_SPEED = 5;
    private static final int PIPE_INTERVAL = 120;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int score;
    private boolean gameRunning;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += FLAP_STRENGTH;
                }
            }
        });

        initGame();
    }

    private void initGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        pipes = new ArrayList<>();
        timer = new Timer(PIPE_INTERVAL, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, 10, 40);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        } else {
            timer.stop();
        }
    }

    private void updateGame() {
        birdY += GRAVITY;
        for (Pipe pipe : pipes) {
            pipe.move();
            if (checkCollision(pipe)) {
                gameRunning = false;
            }
            if (pipe.getX() < -PIPE_WIDTH) {
                pipes.remove(pipe);
                score++;
            }
        }
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - PIPE_INTERVAL) {
            pipes.add(new Pipe(WIDTH));
        }
    }

    private boolean checkCollision(Pipe pipe) {
        return birdX + BIRD_SIZE > pipe.getX() &&
               birdX < pipe.getX() + PIPE_WIDTH &&
               (birdY < pipe.getTopHeight() || birdY + BIRD_SIZE > pipe.getBottomHeight());
    }

    public void startGame() {
        initGame();
        repaint();
    }

    public void updateGame() {
        // Update game state
    }

    public void renderGame() {
        // Render game state
    }

    public boolean checkCollisions() {
        // Check for collisions
        return !gameRunning;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Run self-test suite
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run self-test suite
    }

    private static class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x) {
            this.x = x;
            this.topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
            this.bottomHeight = topHeight + PIPE_GAP;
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
    }
}