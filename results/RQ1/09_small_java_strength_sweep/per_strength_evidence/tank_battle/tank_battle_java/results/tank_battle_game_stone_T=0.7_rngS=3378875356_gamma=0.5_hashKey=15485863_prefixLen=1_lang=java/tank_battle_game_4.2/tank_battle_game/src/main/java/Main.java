import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final List<int[]> OBSTACLES = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});

        private Tank tank1;
        private Tank tank2;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L); // Use a default seed for reset
        }

        public void resetWithSeed(long seed) {
            tank1 = new Tank(1, 1, 0, 2); // id, x, direction (EAST), health
            tank2 = new Tank(2, 5, 2, 2); // id, x, direction (WEST), health
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            getTankById(tankId).turnLeft();
        }

        public void turnRight(int tankId) {
            getTankById(tankId).turnRight();
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            int newX = tank.getX();
            int newY = tank.getY();

            switch (tank.getDirection()) {
                case 0: // EAST
                    newX += 1;
                    break;
                case 1: // SOUTH
                    newY += 1;
                    break;
                case 2: // WEST
                    newX -= 1;
                    break;
                case 3: // NORTH
                    newY -= 1;
                    break;
            }

            if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                tank.setX(newX);
                tank.setY(newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            int projectId = projectiles.size(); // Simple id assignment
            int newX = tank.getX();
            int newY = tank.getY();

            switch (tank.getDirection()) {
                case 0: // EAST
                    newX += 1;
                    break;
                case 1: // SOUTH
                    newY += 1;
                    break;
                case 2: // WEST
                    newX -= 1;
                    break;
                case 3: // NORTH
                    newY -= 1;
                    break;
            }

            if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                projectiles.add(new Projectile(projectId, tankId, newX, newY, tank.getDirection()));
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int newX = projectile.getX();
                int newY = projectile.getY();

                switch (projectile.getDirection()) {
                    case 0: // EAST
                        newX += 1;
                        break;
                    case 1: // SOUTH
                        newY += 1;
                        break;
                    case 2: // WEST
                        newX -= 1;
                        break;
                    case 3: // NORTH
                        newY -= 1;
                        break;
                }

                if (!isValidPosition(newX, newY) || isObstacle(newX, newY)) {
                    continue; // Remove projectile if it hits an obstacle or goes out of bounds
                }

                Tank targetTank = getTankAtPosition(newX, newY);
                if (targetTank != null) {
                    targetTank.takeDamage(1);
                    if (!targetTank.isAlive()) {
                        winnerId = (targetTank.getId() == 1) ? 2 : 1;
                    }
                    continue; // Remove projectile if it hits a tank
                }

                projectile.setX(newX);
                projectile.setY(newY);
                newProjectiles.add(projectile);
            }
            projectiles = newProjectiles;
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(List.of(tank1, tank2));
        }

        public Tank getTank(int tankId) {
            return getTankById(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.stream().anyMatch(obstacle -> obstacle[0] == x && obstacle[1] == y);
        }

        private Tank getTankById(int tankId) {
            return (tankId == 1) ? tank1 : tank2;
        }

        private Tank getTankAtPosition(int x, int y) {
            if (tank1.getX() == x && tank1.getY() == y) {
                return tank1;
            }
            if (tank2.getX() == x && tank2.getY() == y) {
                return tank2;
            }
            return null;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private int direction; // 0: EAST, 1: SOUTH, 2: WEST, 3: NORTH
        private int health;

        public Tank(int id, int x, int direction, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return x;
        }

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
        }

        public Direction getDirection() {
            return Direction.values()[direction];
        }

        public void turnLeft() {
            direction = (direction + 3) % 4; // Rotate 90 degrees counterclockwise
        }

        public void turnRight() {
            direction = (direction + 1) % 4; // Rotate 90 degrees clockwise
        }

        public int getHealth() {
            return health;
        }

        public void takeDamage(int damage) {
            health -= damage;
        }

        public boolean isAlive() {
            return health > 0;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int x;
        private int y;
        private int direction; // 0: EAST, 1: SOUTH, 2: WEST, 3: NORTH

        public Projectile(int id, int ownerId, int x, int y, int direction) {
            this.ownerId = ownerId;
            this.x = x;
            this.y = y;
            this.direction = direction;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return x;
        }

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
        }

        public Direction getDirection() {
            return Direction.values()[direction];
        }
    }

    public enum Direction {
        EAST, SOUTH, WEST, NORTH
    }
}