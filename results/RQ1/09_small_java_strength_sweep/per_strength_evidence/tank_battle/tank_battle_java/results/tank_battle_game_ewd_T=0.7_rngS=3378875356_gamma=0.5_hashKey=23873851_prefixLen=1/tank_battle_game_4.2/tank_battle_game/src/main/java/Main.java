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
                Direction nextDirection = switch (currentDirection) {
                    case NORTH -> Direction.WEST;
                    case EAST -> Direction.NORTH;
                    case SOUTH -> Direction.EAST;
                    case WEST -> Direction.SOUTH;
                };
                tank.setDirection(nextDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction currentDirection = tank.getDirection();
                Direction nextDirection = switch (currentDirection) {
                    case NORTH -> Direction.EAST;
                    case EAST -> Direction.SOUTH;
                    case SOUTH -> Direction.WEST;
                    case WEST -> Direction.NORTH;
                };
                tank.setDirection(nextDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int[] newPos = getForwardPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (isValidPosition(newPos[0], newPos[1])) {
                    tank.setX(newPos[0]);
                    tank.setY(newPos[1]);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int[] projectileStart = getForwardPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (isValidPosition(projectileStart[0], projectileStart[1])) {
                    Projectiles projectile = new Projectile(tankId, projectileStart[0], projectileStart[1], tank.getDirection());
                    projectiles.add(projectile);
                }
            }
        }

        public void tick() {
            List<Projectile> activeProjectiles = new ArrayList<>(projectiles);
            projectiles.clear();

            for (Projectile projectile : activeProjectiles) {
                int[] newPos = getForwardPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (isValidPosition(newPos[0], newPos[1])) {
                    if (projectileCollidesWithTank(projectile.getOwnerId(), newPos[0], newPos[1])) {
                        handleProjectileCollisionWithTank(projectile.getOwnerId(), newPos[0], newPos[1]);
                        continue;
                    }
                    if (projectileCollidesWithObstacle(newPos[0], newPos[1])) {
                        continue;
                    }
                    projectile.setX(newPos[0]);
                    projectile.setY(newPos[1]);
                    projectiles.add(projectile);
                }
            }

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

        private Tank getTankById(int id) {
            return tanks.stream()
                          .filter(tank -> tank.getId() == id)
                          .findFirst()
                          .orElse(null);
        }

        private boolean projectileCollidesWithTank(int ownerId, int x, int y) {
            return tanks.stream()
                          .anyMatch(tank -> tank.getId() != ownerId && tank.isAlive() && tank.getX() == x && tank.getY() == y);
        }

        private boolean projectileCollidesWithObstacle(int x, int y) {
            return isObstacle(x, y);
        }

        private void handleProjectileCollisionWithTank(int ownerId, int x, int y) {
            tanks.forEach(tank -> {
                if (tank.isAlive() && tank.getId() != ownerId && tank.getX() == x && tank.getY() == y) {
                    int newHealth = tank.getHealth() - 1;
                    if (newHealth <= 0) {
                        tank.setHealth(0);
                        if (tanks.stream().anyMatch(Tank::isAlive)) {
                            winnerId = tanks.get(0).getId() == ownerId ? tanks.get(0).getId() : tanks.get(1).getId();
                        }
                    } else {
                        tank.setHealth(newHealth);
                    }
                }
            });
        }

        private void determineWinner() {
            List<Tank> aliveTanks = tanks.stream()
                                        .filter(Tank::isAlive)
                                        .toList();
            if (aliveTanks.size() == 1) {
                winnerId = aliveTanks.get(0).getId();
            }
        }

        private int[] getForwardPosition(int x, int y, Direction direction) {
            return switch (direction) {
                case NORTH -> new int[]{x, y - 1};
                case EAST -> new int[]{x + 1, y};
                case SOUTH -> new int[]{x, y + 1};
                case WEST -> new int[]{x - 1, y};
            };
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

            public void setHealth(int health) {
                this.health = health;
            }

            public boolean isAlive() {
                return health > 0;
            }
        }

        public static class Projectile {
            private final int ownerId;
            private int x;
            private int y;
            private Direction direction;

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

            public void setDirection(Direction direction) {
                this.direction = direction;
            }
        }
    }
}