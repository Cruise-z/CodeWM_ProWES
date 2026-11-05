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
    private static final int GAP = 150;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_SPEED = 3;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private Bird bird;
    private List<Pipe> pipes;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);

        game.startGame();
    }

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

        timer = new Timer(20, this);
        bird = new Bird();
        pipes = new ArrayList<>();
        score = 0;
        gameRunning = true;
    }

    public void startGame() {
        timer.start();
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
            restartGame();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (bird.getBounds().intersects(pipe.getTopPipeBounds()) || bird.getBounds().intersects(pipe.getBottomPipeBounds())) {
                return true;
            }
        }
        if (bird.getY() <= 0 || bird.getY() >= HEIGHT - BIRD_SIZE) {
            return true;
        }
        return false;
    }

    public void restartGame() {
        bird.reset();
        pipes.clear();
        score = 0;
        gameRunning = true;
        timer.start();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        bird.draw(g);
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }
        drawScore(g);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void generatePipes() {
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            int height = (int) (Math.random() * (HEIGHT - GAP - 100)) + 50;
            pipes.add(new Pipe(WIDTH, height));
        }
    }

    private void removeOffScreenPipes() {
        pipes.removeIf(pipe -> pipe.getX() < -PIPE_WIDTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }

    private class Bird {
        private int x;
        private int y;
        private int velocity;
        private static final int GRAVITY = 1;

        public Bird() {
            reset();
        }

        public void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        public void flap() {
            velocity = -15;
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, BIRD_SIZE, BIRD_SIZE);
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, BIRD_SIZE, BIRD_SIZE);
        }

        public void reset() {
            x = WIDTH / 4;
            y = HEIGHT / 2;
            velocity = 0;
        }
    }

    private class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = HEIGHT - (topHeight + GAP);
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, topHeight + GAP, PIPE_WIDTH, bottomHeight);
        }

        public Rectangle getTopPipeBounds() {
            return new Rectangle(x, 0, PIPE_WIDTH, topHeight);
        }

        public Rectangle getBottomPipeBounds() {
            return new Rectangle(x, topHeight + GAP, PIPE_WIDTH, bottomHeight);
        }
    }
}