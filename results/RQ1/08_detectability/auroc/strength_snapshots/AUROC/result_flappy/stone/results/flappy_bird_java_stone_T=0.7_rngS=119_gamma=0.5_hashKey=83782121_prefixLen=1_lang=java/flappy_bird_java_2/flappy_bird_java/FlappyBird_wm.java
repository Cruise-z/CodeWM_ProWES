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
    private static final int BIRD_SIZE = 50;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = 15;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdX;
    private int birdY;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = false;
        pipes = new ArrayList<>();
        timer = new Timer(20, this);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();
    }

    public void startGame() {
        if (!gameRunning) {
            gameRunning = true;
            birdY = HEIGHT / 2;
            score = 0;
            pipes.clear();
            timer.start();
        }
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
        movePipes();
        spawnPipes();
        if (checkCollisions()) {
            restartGame();
        }
    }

    private void movePipes() {
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        pipes.removeIf(pipe -> pipe.getX() + PIPE_WIDTH < 0);
    }

    private void spawnPipes() {
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            int pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
            pipes.add(new Pipe(WIDTH, pipeHeight));
        }
    }

    private boolean checkCollisions() {
        if (birdY <= 0 || birdY + BIRD_SIZE >= HEIGHT) {
            return true;
        }
        for (Pipe pipe : pipes) {
            if (birdX + BIRD_SIZE > pipe.getX() && birdX < pipe.getX() + PIPE_WIDTH) {
                if (birdY < pipe.getHeight() || birdY + BIRD_SIZE > pipe.getHeight() + PIPE_GAP) {
                    return true;
                }
            }
        }
        return false;
    }

    private void restartGame() {
        gameRunning = false;
        timer.stop();
        JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score, "Flappy Bird", JOptionPane.YES_NO_OPTION);
        startGame();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getHeight());
            g.fillRect(pipe.getX(), pipe.getHeight() + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.getHeight() - PIPE_GAP);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, WIDTH - 150, 50);
    }

    public void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test: Check if bird starts at correct position
        assert birdX == WIDTH / 4 : "Bird does not start at correct X position";
        assert birdY == HEIGHT / 2 : "Bird does not start at correct Y position";
        System.out.println("All tests passed.");
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                birdY -= FLAP_STRENGTH;
            }
        }
    }

    private class Pipe {
        private int x;
        private int height;

        public Pipe(int x, int height) {
            this.x = x;
            this.height = height;
        }

        public void move() {
            x -= PIPE_SPEED;
        }

        public int getX() {
            return x;
        }

        public int getHeight() {
            return height;
        }
    }
}