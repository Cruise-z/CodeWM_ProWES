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
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdX, birdY, birdVelocity;
    private List<Pipe> pipes;
    private Random random;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        score = 0;
        gameRunning = true;
        pipes = new ArrayList<>();
        random = new Random();
        timer = new Timer(20, this);
        timer.start();
        generatePipes();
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
            g.fillRect(pipe.getX(), pipe.getTopHeight(), PIPE_WIDTH, HEIGHT - pipe.getTopHeight());
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getBottomHeight());
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 3, HEIGHT / 2);
    }

    private void generatePipes() {
        int topHeight = random.nextInt(HEIGHT - PIPE_GAP);
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    private void movePipes() {
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        if (pipes.get(0).getX() + PIPE_WIDTH < 0) {
            pipes.remove(0);
            generatePipes();
            score++;
        }
    }

    private void updateBird() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;
    }

    private void jump() {
        birdVelocity = JUMP_STRENGTH;
    }

    private boolean checkCollisions() {
        if (birdY < 0 || birdY + BIRD_SIZE > HEIGHT) {
            return true;
        }
        for (Pipe pipe : pipes) {
            if (birdX + BIRD_SIZE > pipe.getX() && birdX < pipe.getX() + PIPE_WIDTH) {
                if (birdY < pipe.getTopHeight() || birdY + BIRD_SIZE > pipe.getBottomHeight()) {
                    return true;
                }
            }
        }
        return false;
    }

    private void restartGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        score = 0;
        gameRunning = true;
        pipes.clear();
        generatePipes();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateBird();
            movePipes();
            if (checkCollisions()) {
                gameRunning = false;
            }
        }
        repaint();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                if (gameRunning) {
                    jump();
                } else {
                    restartGame();
                }
            }
        }
    }

    private class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests();
    }

    public void startGame() {
        if (!gameRunning) {
            restartGame();
        }
    }

    public void updateGame() {
        if (gameRunning) {
            updateBird();
            movePipes();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        return checkCollisions();
    }

    public void restartGame() {
        restartGame();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }
}