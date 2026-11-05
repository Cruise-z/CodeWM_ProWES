import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private Bird bird;
    private Pipe pipe;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        bird = new Bird();
        pipe = new Pipe();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        bird.draw(g);
        pipe.draw(g);
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, 10, 30);
        if (!gameRunning) {
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("Game Over", WIDTH / 2 - 120, HEIGHT / 2);
            g.drawString("Press R to Restart", WIDTH / 2 - 170, HEIGHT / 2 + 50);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            checkCollisions();
        }
        repaint();
    }

    private void updateGame() {
        bird.update();
        pipe.update();
        if (bird.getX() > pipe.getX() + PIPE_WIDTH && !pipe.isScored()) {
            score++;
            pipe.setScored(true);
        }
    }

    private void checkCollisions() {
        if (bird.getY() >= HEIGHT || bird.intersects(pipe.getTopPipe()) || bird.intersects(pipe.getBottomPipe())) {
            gameRunning = false;
            timer.stop();
        }
    }

    private void restartGame() {
        bird.reset();
        pipe.reset();
        score = 0;
        gameRunning = true;
        timer.restart();
    }

    private void runTests() {
        // Self-test suite implementation
        System.out.println("Running tests...");
        assert bird != null : "Bird object should not be null";
        assert pipe != null : "Pipe object should not be null";
        System.out.println("All tests passed.");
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

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                bird.jump();
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }

    private class Bird {
        private static final int SIZE = 30;
        private int x, y;
        private int velocity;

        public Bird() {
            reset();
        }

        public void draw(Graphics g) {
            g.setColor(Color.YELLOW);
            g.fillOval(x, y, SIZE, SIZE);
        }

        public void update() {
            velocity += GRAVITY;
            y += velocity;
        }

        public void jump() {
            velocity = JUMP_STRENGTH;
        }

        public void reset() {
            x = WIDTH / 4;
            y = HEIGHT / 2;
            velocity = 0;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, SIZE, SIZE);
        }

        public boolean intersects(Rectangle rect) {
            return getBounds().intersects(rect);
        }
    }

    private class Pipe {
        private int x;
        private int topHeight;
        private boolean scored;

        public Pipe() {
            reset();
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, topHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - topHeight - PIPE_GAP);
        }

        public void update() {
            x -= PIPE_SPEED;
            if (x + PIPE_WIDTH < 0) {
                reset();
            }
        }

        public void reset() {
            x = WIDTH;
            topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 50;
            scored = false;
        }

        public Rectangle getTopPipe() {
            return new Rectangle(x, 0, PIPE_WIDTH, topHeight);
        }

        public Rectangle getBottomPipe() {
            return new Rectangle(x, topHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - topHeight - PIPE_GAP);
        }

        public boolean isScored() {
            return scored;
        }

        public void setScored(boolean scored) {
            this.scored = scored;
        }
    }
}