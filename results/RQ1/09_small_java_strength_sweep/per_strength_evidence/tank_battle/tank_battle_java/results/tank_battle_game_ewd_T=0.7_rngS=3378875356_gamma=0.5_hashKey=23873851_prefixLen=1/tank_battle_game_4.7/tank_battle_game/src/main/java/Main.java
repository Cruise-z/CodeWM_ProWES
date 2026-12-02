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
                int currentDirectionIndex = tank.direction.ordinal();
                int newDirectionIndex = (currentDirectionIndex + 3) % 4; // Rotate 270 degrees to left
                tank.direction = Direction.values()[newDirectionIndex];
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int currentDirectionIndex = tank.direction.ordinal();
                int newDirectionIndex = (currentDirectionIndex + 1) % 4; // Rotate 90 degrees to right
                tank.direction = Direction.values()[newDirectionIndex];
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int newX = tank.x + Direction.offsets[tank.direction.ordinal()][0];
                int newY = tank.y + Direction.offsets[tank.direction.ordinal()][1];

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    tank.setX(newX);
                    tank.setY(newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int projectileX = tank.x + Direction.offsets[tank.direction.ordinal()][0];
                int projectileY = tank.y + Direction.offsets[tank.direction.ordinal()][1];

                if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tank.id, projectileX, projectileY, tank.direction));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int nextX = projectile.x + Direction.offsets[projectile.direction.ordinal()][0];
                int nextY = projectile.y + Direction.offsets[projectile.direction.ordinal()][1];

                if (isValidPosition(nextX, nextY)) {
                    if (isObstacle(nextX, nextY)) {
                        continue;
                    }

                    // Check collision with tanks
                    if (handleCollision(nextX, nextY)) {
                        continue;
                    }

                    // Update projectile position if no collision and within bounds
                    projectile.setX(nextX);
                    projectile.setY(nextY);
                    newProjectiles.add(projectile);
                }
            }

            projectiles.clear();
            projectiles.addAll(newProjectiles);

            if (tanks.size() == 1) {
                winnerId = tanks.get(0).id;
            }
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

        public int getBoundWidth() {
            return WIDTH;
        }

        public int getBoundHeight() {
            return HEIGHT;
        }

        private boolean handleCollision(int x, int y) {
            for (int i = tanks.size() - 1; i >= 0; i--) {
                Tank tank = tanks.get(i);
                if (tank.getX() == x && tank.getY() == y) {
                    if (tank.takeDamage()) {
                        if (tanks.size() == 1) {
                            winnerId = tanks.get(0).id;
                        } else {
                            winnerId = -1;
                        }
                        tanks.remove(i);
                    }
                    return true;
                }
            }
            return false;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && y >= 0 && x < WIDTH && y < HEIGHT;
        }

        private Tank getTankById(int id) {
            return tanks.stream()
                          .filter(tank -> id == tank.getId())
                          .findFirst()
                          .orElse(null);
        }

        public enum Direction {
            NORTH(0, -1),
            EAST(1, 0),
            SOUTH(0, 1),
            WEST(-1, 0);

            public static final int[][] offsets = {
                {0, -1},  // North offset (x, y)
                {1, 0},   // East offset (x, y)
                {0, 1},   // South offset (x, y)
                {-1, 0}   // West offset (x, y)
            };
    
            public int x;
            public int y;
        
            Direction(int x, int y) {
                this.x = x;
                this.y = y;
            }
        }

        public static class Tank {
            public int id;
            public int x;
            public int y;
            public Direction direction;
            public int health;

            public Tank(int id, int x, Direction direction) {
                this(id, x, direction, INITIAL_HEALTH);
            }

            public Tank(int id, int x, Direction direction, int health) {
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

            public boolean takeDamage() {
                this.health--;
                return this.health <= 0;
            }
        }

        public static class Projectile {
            public int ownerId;
            public int x;
            public int y;
            public Direction direction;

            public Projectile(int ownerId, int x, Direction direction) {
                this(ownerId, x, direction, -1);
            }

            public Projectile(int ownerId, int x, Direction direction, int y) {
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

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public void setOwnerId(int ownerId) {
                this.ownerId = ownerId;
            }
        }
    }

}