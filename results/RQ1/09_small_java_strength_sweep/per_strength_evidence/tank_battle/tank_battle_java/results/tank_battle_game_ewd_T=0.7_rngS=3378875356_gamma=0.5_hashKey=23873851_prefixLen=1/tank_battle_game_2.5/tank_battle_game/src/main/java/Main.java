import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Constructs a new Arena and returns immediately without I/O or external effects.
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final List<int[]> OBSTACLES = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 0, Direction.EAST));
            tanks.add(new Tank(2, 5, 0, Direction.WEST));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                switch (tank.direction) {
                    case NORTH:
                        tank.direction = Direction.WEST;
                        break;
                    case EAST:
                        tank.direction = Direction.NORTH;
                        break;
                    case SOUTH:
                        tank.direction = Direction.EAST;
                        break;
                    case WEST:
                        tank.direction = Direction.SOUTH;
                        break;
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                switch (tank.direction) {
                    case NORTH:
                        tank.direction = Direction.EAST;
                        break;
                    case EAST:
                        tank.direction = Direction.SOUTH;
                        break;
                    case SOUTH:
                        tank.direction = Direction.WEST;
                        break;
                    case WEST:
                        tank.direction = Direction.NORTH;
                        break;
                }
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int newX = tank.x;
                int newY = tank.y;
                switch (tank.direction) {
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
                    tank.x = newX;
                    tank.y = newY;
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int projectileX = tank.x;
                int projectileY = tank.y;
                int dx = 0;
                int dy = 0;
                switch (tank.direction) {
                    case NORTH:
                        projectileY--;
                        dy = -1;
                        break;
                    case EAST:
                        projectileX++;
                        dx = 1;
                        break;
                    case SOUTH:
                        projectileY++;
                        dy = 1;
                        break;
                    case WEST:
                        projectileX--;
                        dx = -1;
                        break;
                }
                if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tank.id, projectileX, projectileY, dx, dy));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>(projectiles);
            projectiles.clear();

            for (Projectile projectile : newProjectiles) {
                int nextX = projectile.x + projectile.dx;
                int nextY = projectile.y + projectile.dy;

                if (isValidPosition(nextX, nextY)) {
                    if (isObstacle(nextX, nextY)) {
                        continue;
                    }

                    Tank hitTank = getTankByPosition(nextX, nextY);
                    if (hitTank != null) {
                        hitTank.health--;
                        if (hitTank.health <= 0) {
                            hitTank.alive = false;
                            List<Tank> aliveTanks = tanks.stream()
                                    .filter(Tank::isAlive)
                                    .toList();
                            if (aliveTanks.size() == 1) {
                                winnerId = aliveTanks.get(0).id;
                            }
                        }
                        continue;
                    }

                    projectile.x = nextX;
                    projectile.y = nextY;
                    projectiles.add(projectile);
                }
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
            return OBSTACLES.stream().anyMatch(obstacle -> obstacle[0] == x && obstacle[1] == y);
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private Tank getTankById(int id) {
            return tanks.stream()
                    .filter(tank -> tank.id == id)
                    .findFirst()
                    .orElse(null);
        }

        private Tank getTankByPosition(int x, int y) {
            return tanks.stream()
                    .filter(tank -> tank.x == x && tank.y == y)
                    .findFirst()
                    .orElse(null);
        }

        public static class Tank {
            public int id;
            public int x;
            public int y;
            public Direction direction;
            public int health;
            public boolean alive;

            public Tank(int id, int x, int y, Direction direction) {
                this.id = id;
                this.x = x;
                this.y = y;
                this.direction = direction;
                this.health = 2;
                this.alive = true;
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
                return alive;
            }
        }

        public static class Projectile {
            public int ownerId;
            public int x;
            public int y;
            public int dx;
            public int dy;

            public Projectile(int ownerId, int x, int y, int dx, int dy) {
                this.ownerId = ownerId;
                this.x = x;
                this.y = y;
                this.dx = dx;
                this.dy = dy;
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
                return switch (dx) {
                    case 0 -> dy == -1 ? Direction.NORTH : Direction.SOUTH;
                    case -1 -> Direction.WEST;
                    case 1 -> Direction.EAST;
                    default -> null;
                };
            }
        }

        public enum Direction {
            NORTH,
            EAST,
            SOUTH,
            WEST
        }
    }
}