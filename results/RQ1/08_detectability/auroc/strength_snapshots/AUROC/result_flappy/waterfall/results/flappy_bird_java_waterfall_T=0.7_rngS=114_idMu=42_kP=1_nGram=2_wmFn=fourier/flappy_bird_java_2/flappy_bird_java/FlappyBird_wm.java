import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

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
    private static final int SPAWN_INTERVAL = 1500;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private ArrayList<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        pipes = new ArrayList<>();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += JUMP_STRENGTH;
                }
            }
        });
        setFocusable(true);
        timer = new Timer(20, this);
        timer.start();
        new java.util.Timer().scheduleAtFixedRate(new java.util.TimerTask() {
            @Override
            public void run() {
                if (gameRunning) {
                    pipes.add(new Pipe(WIDTH));
                }
            }
        }, 0, SPAWN_INTERVAL);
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
        g.fillRect(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        for (Pipe pipe : pipes) {
            g.setColor(Color.GREEN);
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getTopHeight() + PIPE_GAP, PIPE_WIDTH, HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 2 - 150, HEIGHT / 2);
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
            if (checkCollision(pipe)) {
                gameRunning = false;
            }
            if (pipe.getX() < 0) {
                pipes.remove(pipe);
                score++;
            }
        }
        if (birdY >= HEIGHT || birdY <= 0) {
            gameRunning = false;
        }
    }

    private boolean checkCollision(Pipe pipe) {
        return (WIDTH / 4 < pipe.getX() + PIPE_WIDTH && WIDTH / 4 + BIRD_WIDTH > pipe.getX()) &&
                ((birdY < pipe.getTopHeight() || birdY + BIRD_HEIGHT > pipe.getTopHeight() + PIPE_GAP));
    }

    public void restartGame() {
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        pipes.clear();
    }

    public void runTests() {
        // Simple self-test to ensure the game starts and ends correctly
        System.out.println("Running tests...");
        startGame();
        if (score != 0 || !gameRunning) {
            System.err.println("Test failed: Initial state incorrect");
        }
        restartGame();
        if (score != 0 || !gameRunning) {
            System.err.println("Test failed: Restart state incorrect");
        }
        System.out.println("Tests completed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.runTests();
    }

    private class Pipe {
        private int x;
        private int topHeight;

        public Pipe(int x) {
            this.x = x;
            this.topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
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
    }
}