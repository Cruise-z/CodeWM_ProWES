import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int DEFAULT_HEALTH = 2;
        private static final List<int[]> OBSTACLES = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 0, DEFAULT_HEALTH));
            tanks.add(new Tank(2, 5, 2, DEFAULT_HEALTH));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection((tank.getDirection() + 3) % 4);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection((tank.getDirection() + 1) % 4);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null && canMove(tank)) {
                int newX = tank.getX() + Direction.values()[tank.getDirection()].dx;
                int newY = tank.getY() + Direction.values()[tank.getDirection()].dy;
                tank.setPosition(newX, newY);
            }
        }

        private boolean canMove(Tank tank) {
            int newX = tank.getX() + Direction.values()[tank.getDirection()].dx;
            int newY = tank.getY() + Direction.values()[tank.getDirection()].dy;
            return isInBounds(newX, newY) && !isObstacle(newX, newY);
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                int newX = tank.getX() + Direction.values()[tank.getDirection()].dx;
                int newY = tank.getY() + Direction.values()[tank.getDirection()].dy;
                if (isInBounds(newX, newY) && !isObstacle(newX, newY)) {
                    projectiles.add(new Projectile(tank.getId(), newX, newY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int newX = projectile.getX() + Direction.values()[projectile.getDirection()].dx;
                int newY = projectile.getY() + Direction.values()[projectile.getDirection()].dy;
                if (!isInBounds(newX, newY) || isObstacle(newX, newY)) {
                    toRemove.add(projectile);
                } else {
                    projectile.setPosition(newX, newY);
                    for (Tank tank : tanks) {
                        if (projectile.getX() == tank.getX() && projectile.getY() == tank.getY()) {
                            tank.setHealth(tank.getHealth() - 1);
                            toRemove.add(projectile);
                            if (tank.getHealth() <= 0) {
                                tank.setAlive(false);
                                if (getAliveTanksCount() == 1) {
                                    winnerId = tanks.stream().filter(Tank::isAlive).findFirst().map(Tank::getId).orElse(-1);
                                }
                            }
                            break;
                        }
                    }
                }
            }
            projectiles.removeAll(toRemove);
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
            for (int[] obstacle : OBSTACLES) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private boolean isInBounds(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private int getAliveTanksCount() {
            return (int) tanks.stream().filter(Tank::isAlive).count();
        }

        public enum Direction {
            NORTH(0, -1),
            EAST(1, 0),
            SOUTH(0, 1),
            WEST(-1, 0);

            private final int dx;
            private final int dy;

            Direction(int dx, int dy) {
                this.dx = dx;
                this.dy = dy;
            }
        }

        public static class Tank {
            private final int id;
            private int x;
            private int y;
            private int direction;
            private int health;
            private boolean alive;

            public Tank(int id, int x, int y, int health) {
                this.id = id;
                this.x = x;
                this.y = y;
                this.health = health;
                this.direction = Direction.EAST.ordinal(); // Default direction is EAST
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

            public Main.Direction getDirection() {
                return Main.Direction.values()[direction];
            }

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return alive;
            }

            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }

            public void setDirection(int direction) {
                this.direction = direction;
            }

            public void setHealth(int health) {
                this.health = health;
            }

            public void setAlive(boolean alive) {
                this.alive = alive;
            }
        }

        public static class Projectile {
            private final int ownerId;
            private int x;
            private int y;
            private final int direction;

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

            public Main.Direction getDirection() {
                return Main.Direction.values()[direction];
            }

            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }
        }
    }
}