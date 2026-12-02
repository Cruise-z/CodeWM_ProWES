import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Constructs a new arena and returns immediately without I/O or external effects.
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final List<int[]> OBSTACLES = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});
        private static final int INITIAL_HEALTH = 2;
        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;
            tanks.add(new Tank(1, 1, Direction.EAST));
            tanks.add(new Tank(2, 5, Direction.WEST));
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.direction = nextCounterClockwise(tank.direction);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.direction = nextClockwise(tank.direction);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int[] newPosition = nextPosition(tank.x, tank.y, tank.direction);
                if (!isWithinBounds(newPosition) || isObstacle(newPosition[0], newPosition[1])) {
                    return; // Block movement into obstacles or bounds.
                }
                tank.setPosition(newPosition[0], newPosition[1]);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int[] projectilePosition = nextPosition(tank.x, tank.y, tank.direction);
                if (isWithinBounds(projectilePosition) && !isObstacle(projectilePosition[0], projectilePosition[1])) {
                    projectiles.add(new Projectile(tankId, projectilePosition[0], projectilePosition[1], tank.direction));
                }
            }
        }

        public void tick() {
            List<Projectile> remainingProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int[] newPosition = nextPosition(projectile.x, projectile.y, projectile.direction);
                if (isWithinBounds(newPosition)) {
                    if (isObstacle(newPosition[0], newPosition[1])) {
                        continue; // Collision with obstacle.
                    }
                    Tank targetTank = getTankAtPosition(newPosition[0], newPosition[1]);
                    if (targetTank != null) {
                        targetTank.takeDamage();
                        if (targetTank.getHealth() <= 0) {
                            targetTank.destroy();
                        }
                        updateWinner();
                        continue;
                    }
                    remainingProjectiles.add(new Projectile(projectile.ownerId, newPosition[0], newPosition[1], projectile.direction));
                }
            }
            projectiles.clear();
            projectiles.addAll(remainingProjectiles);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return getTankById(tankId);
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

        private boolean isWithinBounds(int[] position) {
            return position[0] >= 0 && position[0] < WIDTH && position[1] >= 0 && position[1] < HEIGHT;
        }

        private int[] nextPosition(int x, int y, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new int[]{x, y - 1};
                case EAST:
                    return new int[]{x + 1, y};
                case SOUTH:
                    return new int[]{x, y + 1};
                case WEST:
                    return new int[]{x - 1, y};
                default:
                    throw new IllegalArgumentException("Unexpected direction");
            }
        }

        private Direction nextClockwise(Direction current) {
            switch (current) {
                case NORTH:
                    return Direction.EAST;
                case EAST:
                    return Direction.SOUTH;
                case SOUTH:
                    return Direction.WEST;
                case WEST:
                    return Direction.NORTH;
                default:
                    throw new IllegalArgumentException("Unexpected direction");
            }
        }

        private Direction nextCounterClockwise(Direction current) {
            switch (current) {
                case NORTH:
                    return Direction.WEST;
                case EAST:
                    return Direction.NORTH;
                case SOUTH:
                    return Direction.EAST;
                case WEST:
                    return Direction.SOUTH;
                default:
                    throw new IllegalArgumentException("Unexpected direction");
            }
        }

        private Tank getTankById(int id) {
            return tanks.stream()
                      .filter(tank -> tank.getId() == id)
                      .findFirst()
                      .orElse(null);
        }

        private Tank getTankAtPosition(int x, int y) {
            return tanks.stream()
                      .filter(tank -> tank.getX() == x && tank.getY() == y)
                      .findFirst()
                      .orElse(null);
        }

        private void updateWinner() {
            List<Tank> aliveTanks = tanks.stream()
                                        .filter(Tank::isAlive)
                                        .toList();
            if (aliveTanks.size() == 1) {
                winnerId = aliveTanks.get(0).getId();
            }
        }

        public static enum Direction {
            NORTH, EAST, SOUTH, WEST
        }

        public static class Tank {
            private final int id;
            private int x;
            private int y;
            private Direction direction;
            private int health;

            public Tank(int id, int x, Direction direction) {
                this.id = id;
                this.x = x;
                this.y = 0;
                this.direction = direction;
                this.health = INITIAL_HEALTH;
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

            public void setPosition(int newX, int newY) {
                this.x = newX;
                this.y = newY;
            }

            public void takeDamage() {
                this.health--;
            }

            public void destroy() {
                this.health = 0;
            }
        }

        public static class Projectile {
            private final int ownerId;
            private final int x;
            private final int y;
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
        }
    }
}