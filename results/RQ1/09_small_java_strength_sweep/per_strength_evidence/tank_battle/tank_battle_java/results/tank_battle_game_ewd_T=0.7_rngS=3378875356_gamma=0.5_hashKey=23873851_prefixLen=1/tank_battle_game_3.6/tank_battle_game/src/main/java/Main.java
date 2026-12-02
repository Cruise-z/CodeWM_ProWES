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
                int newX = tank.getX();
                int newY = tank.getY();
                Direction direction = tank.getDirection();

                switch (direction) {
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
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int x = tank.getX();
                int y = tank.getY();
                Direction direction = tank.getDirection();

                int projectileX = switch (direction) {
                    case NORTH -> x;
                    case EAST -> x + 1;
                    case SOUTH -> x;
                    case WEST -> x - 1;
                };
                int projectileY = switch (direction) {
                    case NORTH -> y - 1;
                    case EAST -> y;
                    case SOUTH -> y + 1;
                    case WEST -> y;
                };

                if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tankId, projectileX, projectileY, direction));
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int newX = projectile.getX();
                int newY = projectile.getY();

                Direction direction = projectile.getDirection();

                switch (direction) {
                    case NORTH -> newY--;
                    case EAST -> newX++;
                    case SOUTH -> newY++;
                    case WEST -> newX--;
                }

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    projectile.setX(newX);
                    projectile.setY(newY);
                } else {
                    projectilesToRemove.add(projectile);
                }

                for (Tank tank : tanks) {
                    if (projectile.getX() == tank.getX() && projectile.getY() == tank.getY()) {
                        tank.takeDamage(1);
                        if (tank.isAlive()) {
                            projectilesToRemove.add(projectile);
                            break;
                        } else {
                            int remainingTanks = (int) tanks.stream().filter(Tank::isAlive).count();
                            if (remainingTanks == 1) {
                                winnerId = tank.getId() == 1 ? 2 : 1;
                            }
                        }
                    }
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
            return OBSTACLES.contains(new int[]{x, y});
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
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

            public void takeDamage(int damage) {
                this.health = Math.max(0, this.health - damage);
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
    }
}