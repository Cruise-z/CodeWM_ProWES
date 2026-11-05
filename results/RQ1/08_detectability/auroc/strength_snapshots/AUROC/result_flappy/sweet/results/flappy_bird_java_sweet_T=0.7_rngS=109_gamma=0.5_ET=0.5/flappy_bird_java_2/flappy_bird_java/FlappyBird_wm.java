import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class FlappyBird {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;

    private int score;
    private boolean gameRunning;
    private int birdY;
    private int birdVelocity;
    private List<Pipe> pipes;

    private JFrame frame;
    private Timer timer;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new);
    }

    public FlappyBird() {
        initializeGame();
        startGame();
    }

    private void initializeGame() {
        score = 0;
        gameRunning = false;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipes = new ArrayList<>();

        frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = JUMP_STRENGTH;
                } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                    restartGame();
                }
            }
        });
        frame.getContentPane().add(new GamePanel());
        frame.setVisible(true);

        timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                if (checkCollisions()) {
                    gameRunning = false;
                    timer.stop();
                }
            }
        });
    }

    public void startGame() {
        gameRunning = true;
        pipes.clear();
        pipes.add(new Pipe(WIDTH));
        timer.start();
    }

    public void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Pipe pipe : pipes) {
            pipe.update();
        }

        Pipe firstPipe = pipes.get(0);
        if (firstPipe.getX() < -PIPE_WIDTH) {
            pipes.remove(firstPipe);
            pipes.add(new Pipe(WIDTH));
            score++;
        }
    }

    public void renderGame() {
        frame.repaint();
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (pipe.collidesWith(birdY)) {
                return true;
            }
        }
        return birdY <= 0 || birdY >= HEIGHT - BIRD_SIZE;
    }

    public void restartGame() {
        initializeGame();
        startGame();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            drawBackground(g);
            drawBird(g);
            drawPipes(g);
            drawScore(g);
        }

        private void drawBackground(Graphics g) {
            g.setColor(Color.CYAN);
            g.fillRect(0, 0, WIDTH, HEIGHT);
        }

        private void drawBird(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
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
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Score: " + score, 10, 30);
        }
    }

    private static class Pipe {
        private static final int MIN_HEIGHT = 50;
        private static final int MAX_HEIGHT = 300;
        private static final int SPEED = 5;

        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x) {
            this.x = x;
            this.topHeight = (int) (Math.random() * (MAX_HEIGHT - MIN_HEIGHT)) + MIN_HEIGHT;
            this.bottomHeight = topHeight + PIPE_GAP;
        }

        public void update() {
            x -= SPEED;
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

        public boolean collidesWith(int birdY) {
            return x < WIDTH / 4 + BIRD_SIZE && x + PIPE_WIDTH > WIDTH / 4 &&
                    (birdY < topHeight || birdY + BIRD_SIZE > bottomHeight);
        }
    }
}