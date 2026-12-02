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
                projectiles.add(new Projectile(tank.getId(), newX, newY, tank.getDirection()));
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int newX = projectile.getX();
                int newY = projectile.getY();

                switch (projectile.getDirection()) {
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
                    if (collidesWithTank(newX, newY)) {
                        int collidingTankId = getTankAt(newX, newY).getId();
                        takeDamage(collidingTankId);
                        if (!getTankById(collidingTankId).isAlive()) {
                            winnerId = (collidingTankId == 1) ? 2 : 1;
                        }
                    } else {
                        newProjectiles.add(new Projectile(projectile.getOwnerId(), newX, newY, projectile.getDirection()));
                    }
                }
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
            for (int[] obstacle : OBSTACLES) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private Tank getTankById(int tankId) {
            return (tankId == 1) ? tank1 : tank2;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private boolean collidesWithTank(int x, int y) {
            return (tank1.getX() == x && tank1.getY() == y) || (tank2.getX() == x && tank2.getY() == y);
        }

        private Tank getTankAt(int x, int y) {
            return (tank1.getX() == x && tank1.getY() == y) ? tank1 : tank2;
        }

        private void takeDamage(int tankId) {
            getTankById(tankId).takeDamage();
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private int direction; // 0 = EAST, 1 = SOUTH, 2 = WEST, 3 = NORTH
        private int health;

        public Tank(int id, int x, int direction, int health) {
            this.id = id;
            this.x = x;
            this.y = 0; // Starting y is fixed to 1 for both tanks
            this.direction = direction;
            this.health = health;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public Direction getDirection() {
            return Direction.values()[direction];
        }

        public int getHealth() {
            return health;
        }

        public boolean isAlive() {
            return health > 0;
        }

        public void turnLeft() {
            direction = (direction + 3) % 4;
        }

        public void turnRight() {
            direction = (direction + 1) % 4;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void takeDamage() {
            health--;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int x;
        private int y;
        private final int direction; // 0 = EAST, 1 = SOUTH, 2 = WEST, 3 = NORTH

        public Projectile(int ownerId, int x, int y, int direction) {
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

        public int getY() {
            return y;
        }

        public Direction getDirection() {
            return Direction.values()[direction];
        }
    }

    public enum Direction {
        EAST, SOUTH, WEST, NORTH
    }
}