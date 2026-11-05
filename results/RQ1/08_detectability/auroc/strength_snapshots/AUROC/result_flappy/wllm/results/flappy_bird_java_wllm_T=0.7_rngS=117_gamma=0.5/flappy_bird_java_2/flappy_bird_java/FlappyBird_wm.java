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
        pipes = new ArrayList<>();
        bird = new Bird();

        frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 600);
        frame.setResizable(false);

        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                renderGame(g);
            }
        };

        frame.add(panel);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    bird.flap();
                }
            }
        });

        timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                panel.repaint();
                if (checkCollisions()) {
                    timer.stop();
                    gameRunning = false;
                    restartGame();
                }
            }
        });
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
        // Add new pipes
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < 300) {
            pipes.add(new Pipe());
        }
        // Remove off-screen pipes
        pipes.removeIf(pipe -> pipe.getX() < -50);
        // Update score
        for (Pipe pipe : pipes) {
            if (pipe.getX() == bird.getX()) {
                score++;
            }
        }
    }

    public void renderGame(Graphics g) {
        // Draw background
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, 400, 600);
        // Draw ground
        g.setColor(Color.GREEN);
        g.fillRect(0, 500, 400, 100);
        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillOval(bird.getX(), bird.getY(), 20, 20);
        // Draw pipes
        for (Pipe pipe : pipes) {
            g.setColor(Color.GREEN);
            g.fillRect(pipe.getX(), 0, 50, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), 50, 600 - pipe.getBottomHeight());
        }
        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    public boolean checkCollisions() {
        // Check collision with ground or ceiling
        if (bird.getY() <= 0 || bird.getY() >= 480) {
            return true;
        }
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            if (bird.getX() < pipe.getX() + 50 && bird.getX() + 20 > pipe.getX() &&
                (bird.getY() < pipe.getTopHeight() || bird.getY() + 20 > pipe.getBottomHeight())) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        score = 0;
        gameRunning = true;
        pipes.clear();
        bird.reset();
        timer.start();
    }

    public void runTests() {
        // Simple test to ensure bird updates correctly
        bird.setY(100);
        bird.flap();
        assert bird.getY() == 90 : "Bird did not flap correctly";

        // Simple test to ensure pipe updates correctly
        Pipe pipe = new Pipe();
        pipe.update();
        assert pipe.getX() == 295 : "Pipe did not move correctly";

        System.out.println("All tests passed.");
    }

    private static class Bird {
        private int x;
        private int y;
        private int velocity;

        public Bird() {
            x = 100;
            y = 250;
            velocity = 0;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
        }

        public void flap() {
            velocity = -15;
        }

        public void update() {
            velocity += 2;
            y += velocity;
        }

        public void reset() {
            x = 100;
            y = 250;
            velocity = 0;
        }
    }

    private static class Pipe {
        private static final int WIDTH = 50;
        private static final int GAP_SIZE = 120;
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe() {
            x = 400;
            topHeight = (int) (Math.random() * 200) + 50;
            bottomHeight = topHeight + GAP_SIZE;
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

        public void update() {
            x -= 5;
        }
    }
}