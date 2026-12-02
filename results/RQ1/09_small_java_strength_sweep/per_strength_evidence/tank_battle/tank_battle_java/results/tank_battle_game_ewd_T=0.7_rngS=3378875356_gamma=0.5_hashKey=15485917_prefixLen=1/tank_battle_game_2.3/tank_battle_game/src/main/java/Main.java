import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final Set<String> OBSTACLES = Set.of("1,2", "3,3", "0,5");
        private static final int TANK1_ID = 1;
        private static final int TANK2_ID = 2;
        private static final int INITIAL_HEALTH = 2;
        private int winnerId = -1;
        private final List<Tank> tanks;
        private final List<Projectile> projectiles;

        public Arena() {
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            winnerId = -1;
            tanks.clear();
            projectiles.clear();
            tanks.add(new Tank(TANK1_ID, 1, 1, Direction.EAST));
            tanks.add(new Tank(TANK2_ID, 5, 1, Direction.WEST));
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            // In this example, we do not actually use the seed, as reproducibility is not required.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.WEST;
                    case WEST -> Direction.SOUTH;
                    case SOUTH -> Direction.EAST;
                    case EAST -> Direction.NORTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.EAST;
                    case EAST -> Direction.SOUTH;
                    case SOUTH -> Direction.WEST;
                    case WEST -> Direction.NORTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                int newX = tank.getX();
                int newY = tank.getY();
                switch (tank.getDirection()) {
                    case NORTH -> newY--;
                    case EAST -> newX++;
                    case SOUTH -> newY++;
                    case WEST -> newX--;
                }
                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    tank.setX(newX);
                    tank.setY(newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                int projectileX = tank.getX();
                int projectileY = tank.getY();
                switch (tank.getDirection()) {
                    case NORTH -> projectileY--;
                    case EAST -> projectileX++;
                    case SOUTH -> projectileY++;
                    case WEST -> projectileX--;
                }
                if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tank.getId(), projectileX, projectileY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                int newX = projectile.getX();
                int newY = projectile.getY();
                switch (projectile.getDirection()) {
                    case NORTH -> newY--;
                    case EAST -> newX++;
                    case SOUTH -> newY++;
                    case WEST -> newX--;
                }
                if (!isValidPosition(newX, newY) || isObstacle(newX, newY)) {
                    projectiles.remove(projectile);
                } else {
                    projectile.setX(newX);
                    projectile.setY(newY);
                    for (Tank tank : tanks) {
                        if (!tank.isAlive()) continue;
                        if (tank.getX() == projectile.getX() && tank.getY() == projectile.getY()) {
                            projectiles.remove(projectile);
                            tank.takeDamage();
                            if (!tank.isAlive()) {
                                if (tank.getId() == TANK1_ID) {
                                    winnerId = TANK2_ID;
                                } else {
                                    winnerId = TANK1_ID;
                                }
                            }
                            break;
                        }
                    }
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(x + "," + y);
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        public static class Tank {
            private final int id;
            private int x;
            private int y;
            private Direction direction;
            private int health;

            public Tank(int id, int x, int y, Direction direction) {
                this.id = id;
                this.x = x;
                this.y = y;
                this.direction = direction;
                this.health = INITIAL_HEALTH;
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
                return direction;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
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
                return direction;
            }
        }

        public static enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}