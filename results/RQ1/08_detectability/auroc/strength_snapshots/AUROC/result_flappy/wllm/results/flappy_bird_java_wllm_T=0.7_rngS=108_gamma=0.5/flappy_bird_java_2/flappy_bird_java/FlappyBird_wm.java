import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class FlappyBird {
    private int score;
    private boolean gameRunning;
    private JFrame frame;
    private JPanel panel;
    private Timer timer;
    private Bird bird;
    private List<Pipe> pipes;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new);
    }

    public FlappyBird() {
        initializeGame();
        startGame();
    }

    private void initializeGame() {
        score = 0;
        gameRunning = true;
        frame = new JFrame("Flappy Bird");
        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                renderGame(g);
            }
        };
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.add(panel);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    bird.flap();
                }
            }
        });
        frame.setVisible(true);

        bird = new Bird();
        pipes = new ArrayList<>();
        timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                if (checkCollisions()) {
                    gameRunning = false;
                    timer.stop();
                }
                panel.repaint();
            }
        });
    }

    public void startGame() {
        pipes.clear();
        score = 0;
        gameRunning = true;
        bird.resetPosition();
        timer.start();
    }

    public void updateGame() {
        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
        }
        removePassedPipes();
        addNewPipes();
        checkScore();
    }

    public void renderGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        bird.render(g2d);
        for (Pipe pipe : pipes) {
            pipe.render(g2d);
        }
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 10, 30);
        if (!gameRunning) {
            g2d.setFont(new Font("Arial", Font.BOLD, 48));
            g2d.drawString("Game Over", 300, 300);
        }
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (bird.intersects(pipe)) {
                return true;
            }
        }
        return bird.getY() <= 0 || bird.getY() + bird.getHeight() >= frame.getHeight();
    }

    public void restartGame() {
        if (!gameRunning) {
            startGame();
        }
    }

    public void runTests() {
        // Simple test to ensure the bird flaps correctly
        bird.flap();
        assert bird.getVelocity() < 0 : "Bird should flap upwards";

        // Simple test to ensure pipes move
        Pipe testPipe = new Pipe(500);
        testPipe.update();
        assert testPipe.getX() < 500 : "Pipe should move left";
    }

    private void addNewPipes() {
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < frame.getWidth() - 200) {
            pipes.add(new Pipe(frame.getWidth()));
        }
    }

    private void removePassedPipes() {
        pipes.removeIf(pipe -> pipe.getX() + pipe.getWidth() < 0);
    }

    private void checkScore() {
        for (Pipe pipe : pipes) {
            if (pipe.getX() + pipe.getWidth() / 2 < bird.getX() && !pipe.isCounted()) {
                score++;
                pipe.setCounted(true);
            }
        }
    }

    private static class Bird {
        private static final int WIDTH = 40;
        private static final int HEIGHT = 40;
        private static final int GRAVITY = 1;
        private static final int FLAP_STRENGTH = -15;

        private int x;
        private int y;
        private int velocity;

        public Bird() {
            resetPosition();
        }

        public void resetPosition() {
            x = 100;
            y = frame.getHeight() / 2;
            velocity = 0;
        }

        public void flap() {
            velocity = FLAP_STRENGTH;
        }

        public void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        public void render(Graphics2D g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, WIDTH, HEIGHT);
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getHeight() {
            return HEIGHT;
        }

        public boolean intersects(Pipe pipe) {
            return new Rectangle(x, y, WIDTH, HEIGHT).intersects(pipe.getBounds());
        }
    }

    private static class Pipe {
        private static final int WIDTH = 50;
        private static final int GAP = 150;
        private static final int MIN_HEIGHT = 50;
        private static final int MAX_HEIGHT = 400;
        private static final int SPEED = 5;

        private int x;
        private int height;
        private boolean counted;

        public Pipe(int x) {
            this.x = x;
            this.height = (int) (Math.random() * (MAX_HEIGHT - MIN_HEIGHT)) + MIN_HEIGHT;
            this.counted = false;
        }

        public void update() {
            x -= SPEED;
        }

        public void render(Graphics2D g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, WIDTH, height);
            g.fillRect(x, height + GAP, WIDTH, frame.getHeight() - height - GAP);
        }

        public int getX() {
            return x;
        }

        public int getWidth() {
            return WIDTH;
        }

        public boolean isCounted() {
            return counted;
        }

        public void setCounted(boolean counted) {
            this.counted = counted;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, 0, WIDTH, height);
        }
    }
}