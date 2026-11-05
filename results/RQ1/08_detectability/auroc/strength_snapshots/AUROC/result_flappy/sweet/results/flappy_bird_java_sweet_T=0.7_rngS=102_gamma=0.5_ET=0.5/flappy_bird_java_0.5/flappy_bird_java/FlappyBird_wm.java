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
    private static final int BIRD_WIDTH = 34;
    private static final int BIRD_HEIGHT = 24;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;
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
        pipes.add(new Pipe(WIDTH));
        timer = new Timer(20, this);
        timer.start();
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
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(bird.getX(), bird.getY(), BIRD_WIDTH, BIRD_HEIGHT);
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
        g.drawString("Press Space to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        bird.update();
        movePipes();
        spawnPipes();
        checkCollisions();
    }

    private void movePipes() {
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        pipes.removeIf(pipe -> pipe.getX() + PIPE_WIDTH < 0);
    }

    private void spawnPipes() {
        Pipe lastPipe = pipes.get(pipes.size() - 1);
        if (lastPipe.getX() < WIDTH - PIPE_WIDTH * 2) {
            pipes.add(new Pipe(WIDTH));
        }
    }

    private void checkCollisions() {
        for (Pipe pipe : pipes) {
            if (bird.collides(pipe)) {
                gameRunning = false;
                timer.stop();
                return;
            }
        }
        if (bird.getY() <= 0 || bird.getY() + BIRD_HEIGHT >= HEIGHT) {
            gameRunning = false;
            timer.stop();
        }
    }

    private void restartGame() {
        initializeGame();
        repaint();
    }

    private void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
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

    private static class Bird {
        private int x;
        private int y;
        private int velocity;

        public Bird() {
            this.x = WIDTH / 4;
            this.y = HEIGHT / 2;
            this.velocity = 0;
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

        public boolean collides(Pipe pipe) {
            return x < pipe.getX() + PIPE_WIDTH &&
                   x + BIRD_WIDTH > pipe.getX() &&
                   (y < pipe.getTopHeight() || y + BIRD_HEIGHT > pipe.getBottomHeight());
        }
    }

    private static class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x) {
            this.x = x;
            int gapPosition = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 50;
            this.topHeight = gapPosition;
            this.bottomHeight = gapPosition + PIPE_GAP;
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