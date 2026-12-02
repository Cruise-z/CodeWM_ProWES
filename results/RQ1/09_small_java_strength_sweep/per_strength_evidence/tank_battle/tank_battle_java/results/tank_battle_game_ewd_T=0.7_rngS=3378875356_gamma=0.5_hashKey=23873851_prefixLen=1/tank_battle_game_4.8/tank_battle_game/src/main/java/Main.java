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
            reset();  // For now, seed isn't utilized, but we store it for potential future enhancements.
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int currentOrdinal = tank.getDirection().ordinal();
                int newOrdinal = (currentOrdinal - 1 + Direction.values().length) % Direction.values().length;
                tank.setDirection(Direction.values()[newOrdinal]);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int currentOrdinal = tank.getDirection().ordinal();
                int newOrdinal = (currentOrdinal + 1) % Direction.values().length;
                tank.setDirection(Direction.values()[newOrdinal]);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int nextX = tank.getX(), nextY = tank.getY();

                switch (tank.getDirection()) {
                    case EAST:
                        nextX++;
                        break;
                    case WEST:
                        nextX--;
                        break;
                    case NORTH:
                        nextY--;
                        break;
                    case SOUTH:
                        nextY++;
                        break;
                }

                if (isValidPosition(nextX, nextY)) {
                    tank.setX(nextX);
                    tank.setY(nextY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int projectileX = tank.getX(), projectileY = tank.getY();

                switch (tank.getDirection()) {
                    case EAST:
                        projectileX++;
                        break;
                    case WEST:
                        projectileX--;
                        break;
                    case NORTH:
                        projectileY--;
                        break;
                    case SOUTH:
                        projectileY++;
                        break;
                }

                if (isValidPosition(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tankId, projectileX, projectileY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int nextX = projectile.getX(), nextY = projectile.getY();

                switch (projectile.getDirection()) {
                    case EAST:
                        nextX++;
                        break;
                    case WEST:
                        nextX--;
                        break;
                    case NORTH:
                        nextY--;
                        break;
                    case SOUTH:
                        nextY++;
                        break;
                }

                if (isValidPosition(nextX, nextY)) {
                    if (handleCollision(nextX, nextY)) {
                        projectilesToRemove.add(projectile);
                    } else {
                        projectile.setX(nextX);
                        projectile.setY(nextY);
                    }
                } else {
                    projectilesToRemove.add(projectile);
                }
            }

            projectiles.removeAll(projectilesToRemove);
            determineWinner();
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
            return OBSTACLES.contains(new int[]{x, y});
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT && !isObstacle(x, y);
        }

        private boolean handleCollision(int x, int y) {
            for (int i = tanks.size() - 1; i >= 0; i--) {
                Tank tank = tanks.get(i);
                if (tank.getX() == x && tank.getY() == y) {
                    if (tank.takeDamage()) {
                        winnerId = (tanks.size() - 2) + 1;
                    }
                    return true;
                }
            }

            return false;
        }

        private void determineWinner() {
            if (tanks.size() == 1) {
                winnerId = tanks.get(0).getId();
            }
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

        public static final class Tank {
            private final int id;
            private int x;
            private int y;
            private Direction direction;
            private int health;

            public Tank(int id, int x, Direction direction) {
                this.id = id;
                this.x = x;
                this.y = direction == Direction.EAST ? 1 : 6;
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

            public void setX(int x) {
                this.x = x;
            }

            public void setY(int y) {
                this.y = y;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public void setHealth(int health) {
                this.health = health;
            }

            public boolean isAlive() {
                return health > 0;
            }

            public boolean takeDamage() {
                this.health--;
                return this.health <= 0;
            }
        }

        public static final class Projectile {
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

            public void setX(int x) {
                this.x = x;
            }

            public void setY(int y) {
                this.y = y;
            }
        }
    }
}