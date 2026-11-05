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
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int GAP = 150;
    private static final int PIPE_WIDTH = 70;
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdY;
    private int velocityY;
    private List<Pipe> pipes;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        birdY = HEIGHT / 2;
        velocityY = 0;
        pipes = new ArrayList<>();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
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
        g.fillRect(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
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
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 3, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdY += velocityY;
        velocityY += GRAVITY;

        for (Pipe pipe : pipes) {
            pipe.move();
            if (pipe.getX() == WIDTH / 2 && birdY > 0 && birdY < HEIGHT) {
                score++;
            }
            if (checkCollision(pipe)) {
                gameRunning = false;
                timer.stop();
            }
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            addPipe();
        }

        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            gameRunning = false;
            timer.stop();
        }
    }

    private void addPipe() {
        int topHeight = (int) (Math.random() * (HEIGHT - GAP - 100)) + 50;
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    private boolean checkCollision(Pipe pipe) {
        return birdY < pipe.getTopHeight() && birdY + BIRD_HEIGHT > 0 && WIDTH / 4 < pipe.getX() && WIDTH / 4 < pipe.getX() + PIPE_WIDTH ||
               birdY + BIRD_HEIGHT > pipe.getBottomHeight() && birdY < HEIGHT && WIDTH / 4 < pipe.getX() && WIDTH / 4 < pipe.getX() + PIPE_WIDTH;
    }

    private void restartGame() {
        birdY = HEIGHT / 2;
        velocityY = 0;
        pipes.clear();
        score = 0;
        gameRunning = true;
        timer.start();
    }

    private void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test: Check initial state
        assert birdY == HEIGHT / 2 : "Initial bird Y position is incorrect";
        assert velocityY == 0 : "Initial velocity Y is incorrect";
        assert pipes.isEmpty() : "Pipes list should be empty at start";
        assert score == 0 : "Initial score should be zero";
        assert gameRunning : "Game should be running initially";
        System.out.println("All tests passed!");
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

    private class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = topHeight + GAP;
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

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                velocityY = JUMP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }
}