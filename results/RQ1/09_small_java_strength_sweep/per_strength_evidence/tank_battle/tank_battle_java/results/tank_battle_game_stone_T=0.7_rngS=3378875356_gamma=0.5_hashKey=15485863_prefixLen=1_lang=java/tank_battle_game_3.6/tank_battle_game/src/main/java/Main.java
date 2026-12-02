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
            tank1 = new Tank(1, 1, Direction.EAST, 2);
            tank2 = new Tank(2, 5, Direction.WEST, 2);
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            reset(); // Seed is stored or used for future randomness if needed
        }

        public void turnLeft(int tankId) {
            getTankById(tankId).turn(Direction.LEFT);
        }

        public void turnRight(int tankId) {
            getTankById(tankId).turn(Direction.RIGHT);
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            int newX = tank.getX();
            int newY = tank.getY();

            switch (tank.getDirection()) {
                case NORTH:
                    newY--;
                    break;
                case EAST:
                    newX++;
                    break;
                case SOUTH:
                    newY++;
                    break;
                case WEST:
                    newX--;
                    break;
            }

            if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                tank.setPosition(newX, newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            int projectileX = tank.getX();
            int projectileY = tank.getY();

            switch (tank.getDirection()) {
                case NORTH:
                    projectileY--;
                    break;
                case EAST:
                    projectileX++;
                    break;
                case SOUTH:
                    projectileY++;
                    break;
                case WEST:
                    projectileX--;
                    break;
            }

            if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
                projectiles.add(new Projectile(tank.getId(), projectileX, projectileY, tank.getDirection()));
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>(projectiles);

            for (Projectile projectile : projectiles) {
                int newX = projectile.getX();
                int newY = projectile.getY();

                switch (projectile.getDirection()) {
                    case NORTH:
                        newY--;
                        break;
                    case EAST:
                        newX++;
                        break;
                    case SOUTH:
                        newY++;
                        break;
                    case WEST:
                        newX--;
                        break;
                }

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    if (collidesWithTank(newX, newY)) {
                        resolveTankHit(newX, newY);
                        newProjectiles.remove(projectile);
                        continue;
                    }
                    projectile.setPosition(newX, newY);
                } else {
                    newProjectiles.remove(projectile);
                }
            }

            projectiles = newProjectiles;
        }

        private boolean collidesWithTank(int x, int y) {
            return (x == tank1.getX() && y == tank1.getY() && tank1.isAlive()) ||
                   (x == tank2.getX() && y == tank2.getY() && tank2.isAlive());
        }

        private void resolveTankHit(int x, int y) {
            Tank tank = (x == tank1.getX() && y == tank1.getY() && tank1.isAlive()) ? tank1 : tank2;
            tank.takeDamage(1);
            if (!tank.isAlive()) {
                determineWinner();
            }
        }

        private void determineWinner() {
            if (!tank1.isAlive()) {
                winnerId = tank2.getId();
            } else if (!tank2.isAlive()) {
                winnerId = tank1.getId();
            }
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
            if (tankId == tank1.getId()) {
                return tank1;
            } else if (tankId == tank2.getId()) {
                return tank2;
            } else {
                throw new IllegalArgumentException("Invalid tank ID");
            }
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;

        public Tank(int id, int x, Direction direction, int health) {
            this.id = id;
            this.x = x;
            this.y = 0; // Initial y is set to 0, adjust as per actual setup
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
            return direction;
        }

        public int getHealth() {
            return health;
        }

        public boolean isAlive() {
            return health > 0;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void turn(Direction turnDir) {
            switch (turnDir) {
                case LEFT:
                    if (direction == Direction.NORTH) {
                        direction = Direction.WEST;
                    } else {
                        direction = Direction.values()[direction.ordinal() - 1];
                    }
                    break;
                case RIGHT:
                    if (direction == Direction.WEST) {
                        direction = Direction.NORTH;
                    } else {
                        direction = Direction.values()[direction.ordinal() + 1];
                    }
                    break;
            }
        }

        public void takeDamage(int damage) {
            health -= damage;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int x;
        private int y;
        private final Direction direction;

        public Projectile(int ownerId, int x, int y, Direction direction) {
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
            return direction;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST,
        LEFT,
        RIGHT;
    }
}