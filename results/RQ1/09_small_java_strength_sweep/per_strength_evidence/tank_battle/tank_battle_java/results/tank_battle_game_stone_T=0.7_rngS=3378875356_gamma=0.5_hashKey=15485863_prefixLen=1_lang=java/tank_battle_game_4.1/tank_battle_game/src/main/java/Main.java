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
                    newX++;
                    break;
                case 1: // SOUTH
                    newY++;
                    break;
                case 2: // WEST
                    newX--;
                    break;
                case 3: // NORTH
                    newY--;
                    break;
            }

            if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                tank.setPosition(newX, newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            int posX = tank.getX();
            int posY = tank.getY();

            switch (tank.getDirection()) {
                case 0: // EAST
                    posX++;
                    break;
                case 1: // SOUTH
                    posY++;
                    break;
                case 2: // WEST
                    posX--;
                    break;
                case 3: // NORTH
                    posY--;
                    break;
            }

            if (isValidPosition(posX, posY) && !isObstacle(posX, posY)) {
                projectiles.add(new Projectile(tank.getId(), posX, posY, tank.getDirection()));
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int posX = projectile.getX();
                int posY = projectile.getY();

                switch (projectile.getDirection()) {
                    case 0: // EAST
                        posX++;
                        break;
                    case 1: // SOUTH
                        posY++;
                        break;
                    case 2: // WEST
                        posX--;
                        break;
                    case 3: // NORTH
                        posY--;
                        break;
                }

                if (isValidPosition(posX, posY) && !isObstacle(posX, posY)) {
                    if (collidesWithTank(projectile, posX, posY)) {
                        handleCollision(projectile.getOwnerId());
                        continue;
                    }
                    projectile.setPosition(posX, posY);
                    newProjectiles.add(projectile);
                }
                // Projectile is out of bounds or hit an obstacle, so do nothing
            }
            projectiles = newProjectiles;
        }

        private boolean collidesWithTank(Projectile projectile, int posX, int posY) {
            for (Tank tank : new Tank[]{tank1, tank2}) {
                if (tank.getPosition()[0] == posX && tank.getPosition()[1] == posY) {
                    return true;
                }
            }
            return false;
        }

        private void handleCollision(int ownerId) {
            for (Tank tank : new Tank[]{tank1, tank2}) {
                if (tank.getId() != ownerId) {
                    tank.takeDamage();
                    if (!tank.isAlive()) {
                        winnerId = ownerId;
                    }
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(List.of(tank1, tank2));
        }

        public Tank getTank(int tankId) {
            return getTankById(tankId);
        }

        private Tank getTankById(int tankId) {
            if (tank1.getId() == tankId) {
                return tank1;
            } else if (tank2.getId() == tankId) {
                return tank2;
            } else {
                throw new IllegalArgumentException("Tank ID not found");
            }
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.stream().anyMatch(obstacle -> obstacle[0] == x && obstacle[1] == y);
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }
    }

    public static class Tank {
        private final int id;
        private int[] position;
        private int direction;
        private int health;

        public Tank(int id, int x, int direction, int health) {
            this.id = id;
            this.position = new int[]{x, y};
            this.direction = direction;
            this.health = health;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return position[0];
        }

        public int getY() {
            return position[1];
        }

        public int[] getPosition() {
            return position;
        }

        public void setPosition(int x, int y) {
            this.position[0] = x;
            this.position[1] = y;
        }

        public Direction getDirection() {
            return Direction.values()[direction];
        }

        public void turnLeft() {
            direction = (direction + 3) % 4; // Rotate counter-clockwise
        }

        public void turnRight() {
            direction = (direction + 1) % 4; // Rotate clockwise
        }

        public int getHealth() {
            return health;
        }

        public void takeDamage() {
            health--;
        }

        public boolean isAlive() {
            return health > 0;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int[] position;
        private final int direction;

        public Projectile(int ownerId, int x, int y, int direction) {
            this.ownerId = ownerId;
            this.position = new int[]{x, y};
            this.direction = direction;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return position[0];
        }

        public int getY() {
            return position[1];
        }

        public int[] getPosition() {
            return position;
        }

        public void setPosition(int x, int y) {
            this.position[0] = x;
            this.position[1] = y;
        }

        public Direction getDirection() {
            return Direction.values()[direction];
        }
    }

    public enum Direction {
        EAST, SOUTH, WEST, NORTH
    }
}