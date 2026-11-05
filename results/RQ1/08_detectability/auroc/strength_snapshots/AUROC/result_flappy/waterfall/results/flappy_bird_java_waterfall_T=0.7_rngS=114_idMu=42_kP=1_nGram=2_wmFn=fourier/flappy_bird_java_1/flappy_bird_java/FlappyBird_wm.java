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
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += JUMP_STRENGTH;
                }
            }
        });
        initGame();
    }

    private void initGame() {
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        pipes = new ArrayList<>();
        pipes.add(new Pipe(WIDTH));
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
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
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
            if (pipe.getX() + PIPE_WIDTH < 0) {
                pipes.remove(pipe);
                pipes.add(new Pipe(WIDTH));
                score++;
            }
            if (checkCollision(pipe)) {
                gameRunning = false;
                timer.stop();
            }
        }
        if (birdY + BIRD_HEIGHT > HEIGHT || birdY < 0) {
            gameRunning = false;
            timer.stop();
        }
    }

    private boolean checkCollision(Pipe pipe) {
        return (birdY < pipe.getTopHeight() || birdY + BIRD_HEIGHT > pipe.getBottomHeight())
                && (WIDTH / 4 < pipe.getX() + PIPE_WIDTH && WIDTH / 4 + BIRD_WIDTH > pipe.getX());
    }

    public void restartGame() {
        initGame();
        repaint();
    }

    public void runTests() {
        // Simple self-test to ensure basic functionality
        System.out.println("Running tests...");
        FlappyBird testBird = new FlappyBird();
        testBird.updateGame();
        testBird.checkCollision(new Pipe(WIDTH / 2));
        System.out.println("Tests completed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.runTests();
    }
}

class Pipe {
    private int x;
    private int topHeight;
    private int bottomHeight;

    public Pipe(int x) {
        this.x = x;
        this.topHeight = (int) (Math.random() * (HEIGHT - GAP - 100)) + 50;
        this.bottomHeight = topHeight + GAP;
    }

    public void move() {
        x -= FlappyBird.PIPE_SPEED;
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