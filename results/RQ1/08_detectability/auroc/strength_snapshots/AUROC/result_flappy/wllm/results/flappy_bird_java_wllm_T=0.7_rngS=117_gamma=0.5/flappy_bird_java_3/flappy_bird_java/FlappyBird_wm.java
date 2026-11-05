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
    private final JFrame frame;
    private final JPanel panel;
    private final Timer timer;
    private final List<Pipe> pipes;
    private final Bird bird;

    public FlappyBird() {
        this.score = 0;
        this.gameRunning = true;
        this.frame = new JFrame("Flappy Bird");
        this.panel = new JPanel();
        this.bird = new Bird();
        this.pipes = new ArrayList<>();
        this.timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                if (checkCollisions()) {
                    timer.stop();
                    restartGame();
                }
            }
        });
        initializeGame();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new);
    }

    public void startGame() {
        frame.setVisible(true);
        timer.start();
    }

    public void updateGame() {
        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();
        }
        // Add new pipes periodically
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < 400) {
            pipes.add(new Pipe());
        }
        // Remove off-screen pipes
        pipes.removeIf(pipe -> pipe.x < -50);
    }

    public void renderGame() {
        frame.repaint();
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (bird.intersects(pipe.upperPipe) || bird.intersects(pipe.lowerPipe)) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        score = 0;
        pipes.clear();
        bird.reset();
        timer.start();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
    }

    private void initializeGame() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 600);
        frame.setResizable(false);
        frame.add(panel);

        panel.setPreferredSize(new Dimension(400, 600));
        panel.setBackground(Color.CYAN);
        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    bird.flap();
                }
            }
        });
        panel.setFocusable(true);

        frame.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                frame.requestFocusInWindow();
            }
        });

        frame.getContentPane().addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bird.flap();
            }
        });
    }

    private static class Bird {
        private int x;
        private int y;
        private int width;
        private int height;
        private int velocity;

        public Bird() {
            this.x = 100;
            this.y = 250;
            this.width = 20;
            this.height = 20;
            this.velocity = 0;
        }

        public void update() {
            velocity += 2; // Gravity effect
            y += velocity;
            if (y < 0) {
                y = 0; // Prevent bird from going above the screen
            }
        }

        public void flap() {
            velocity = -20; // Flap effect
        }

        public void reset() {
            x = 100;
            y = 250;
            velocity = 0;
        }

        public boolean intersects(Rectangle rect) {
            return rect.intersects(x, y, width, height);
        }
    }

    private static class Pipe {
        private int x;
        private int upperHeight;
        private int lowerHeight;
        private final int width;
        private final int gapSize;
        private final int screenHeight;

        private final Rectangle upperPipe;
        private final Rectangle lowerPipe;

        public Pipe() {
            this.x = 400;
            this.screenHeight = 600;
            this.width = 50;
            this.gapSize = 150;
            this.upperHeight = (int) (Math.random() * (screenHeight - gapSize - 100) + 50);
            this.lowerHeight = screenHeight - upperHeight - gapSize;
            this.upperPipe = new Rectangle(x, 0, width, upperHeight);
            this.lowerPipe = new Rectangle(x, upperHeight + gapSize, width, lowerHeight);
        }

        public void update() {
            x -= 5; // Move pipes left
            upperPipe.setLocation(x, 0);
            lowerPipe.setLocation(x, upperHeight + gapSize);
        }
    }
}