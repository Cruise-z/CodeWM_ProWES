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
            this.winnerId = -1;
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
            reset();  // For now, seed does not influence default reset state.
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction currentDirection = tank.getDirection();
                Direction newDirection = switch (currentDirection) {
                    case NORTH -> Direction.WEST;
                    case EAST -> Direction.NORTH;
                    case SOUTH -> Direction.EAST;
                    case WEST -> Direction.SOUTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction currentDirection = tank.getDirection();
                Direction newDirection = switch (currentDirection) {
                    case NORTH -> Direction.EAST;
                    case EAST -> Direction.SOUTH;
                    case SOUTH -> Direction.WEST;
                    case WEST -> Direction.NORTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int[] nextPosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (isValidPosition(nextPosition)) {
                    tank.setX(nextPosition[0]);
                    tank.setY(nextPosition[1]);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int[] projectileStart = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (isValidPosition(projectileStart)) {
                    Projectiles projectile = new Projectile(tankId, projectileStart[0], projectileStart[1], tank.getDirection());
                    projectiles.add(projectile);
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int[] newPosition = getNextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (isValidPosition(newPosition)) {
                    int projectileOwnerId = projectile.getOwnerId();
                    int projectileX = projectile.getX();
                    int projectileY = projectile.getY();

                    // Check collision with obstacles or boundaries
                    if (isObstacle(projectileX, projectileY)) {
                        projectilesToRemove.add(projectile);
                        continue;
                    }

                    // Check collision with tanks
                    for (Tank tank : tanks) {
                        if (projectileX == tank.getX() && projectileY == tank.getY() && tank.getId() != projectileOwnerId) {
                            projectilesToRemove.add(projectile);
                            tank.takeDamage();
                            if (tank.isDestroyed()) {
                                winnerId = projectileOwnerId == 1 ? 2 : 1;
                            }
                        }
                    }

                    // Update projectile position if no collision
                    if (!projectilesToRemove.contains(projectile)) {
                        projectile.setX(newPosition[0]);
                        projectile.setY(newPosition[1]);
                    }
                } else {
                    // Out of bounds; remove projectile
                    projectilesToRemove.add(projectile);
                }
            }

            projectiles.removeAll(projectilesToRemove);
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

        private boolean isValidPosition(int[] position) {
            int x = position[0];
            int y = position[1];
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT && !isObstacle(x, y);
        }

        private int[] getNextPosition(int startX, int startY, Direction direction) {
            switch (direction) {
                case NORTH -> { return new int[]{startX, startY - 1}; }
                case EAST -> { return new int[]{startX + 1, startY}; }
                case SOUTH -> { return new int[]{startX, startY + 1}; }
                case WEST -> { return new int[]{startX - 1, startY}; }
            }
            throw new IllegalArgumentException("Invalid direction");
        }

        private Tank getTankById(int id) {
            return tanks.stream()
                           .filter(tank -> tank.getId() == id)
                           .findFirst()
                           .orElse(null);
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
                this.y = id == 1 ? 1 : 5;  // Initial Y position depends on tank id.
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
                this.health--;
            }

            public boolean isAlive() {
                return health > 0;
            }

            public boolean isDestroyed() {
                return health <= 0;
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
    }

}