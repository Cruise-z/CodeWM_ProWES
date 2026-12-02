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
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private static final int INITIAL_TANK_HEALTH = 2;

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            // Currently seed is unused, but kept for future extension
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            winnerId = -1;

            tanks.add(new Tank(1, 1, 1, Direction.EAST, INITIAL_TANK_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, INITIAL_TANK_HEALTH));
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
                    case NORTH:
                        tank.setDirection(Direction.WEST);
                        break;
                    case EAST:
                        tank.setDirection(Direction.NORTH);
                        break;
                    case SOUTH:
                        tank.setDirection(Direction.EAST);
                        break;
                    case WEST:
                        tank.setDirection(Direction.SOUTH);
                        break;
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
                    case NORTH:
                        tank.setDirection(Direction.EAST);
                        break;
                    case EAST:
                        tank.setDirection(Direction.SOUTH);
                        break;
                    case SOUTH:
                        tank.setDirection(Direction.WEST);
                        break;
                    case WEST:
                        tank.setDirection(Direction.NORTH);
                        break;
                }
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null || !canMove(tank)) {
                return;
            }

            switch (tank.getDirection()) {
                case NORTH:
                    tank.setY(tank.getY() - 1);
                    break;
                case EAST:
                    tank.setX(tank.getX() + 1);
                    break;
                case SOUTH:
                    tank.setY(tank.getY() + 1);
                    break;
                case WEST:
                    tank.setX(tank.getX() - 1);
                    break;
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) {
                return;
            }

            int x = tank.getX();
            int y = tank.getY();
            Direction dir = tank.getDirection();

            switch (dir) {
                case NORTH:
                    y -= 1;
                    break;
                case EAST:
                    x += 1;
                    break;
                case SOUTH:
                    y += 1;
                    break;
                case WEST:
                    x -= 1;
                    break;
            }

            if (isValidPosition(x, y) && !isObstacle(x, y)) {
                projectiles.add(new Projectile(tankId, x, y, dir));
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int x = projectile.getX();
                int y = projectile.getY();
                Direction dir = projectile.getDirection();

                switch (dir) {
                    case NORTH:
                        y -= 1;
                        break;
                    case EAST:
                        x += 1;
                        break;
                    case SOUTH:
                        y += 1;
                        break;
                    case WEST:
                        x -= 1;
                        break;
                }

                if (!isValidPosition(x, y) || isObstacle(x, y)) {
                    toRemove.add(projectile);
                } else {
                    projectile.setX(x);
                    projectile.setY(y);

                    for (Tank tank : tanks) {
                        if (tank.getX() == x && tank.getY() == y && tank.isAlive()) {
                            tank.setHealth(tank.getHealth() - 1);
                            toRemove.add(projectile);
                            if (tank.getHealth() <= 0) {
                                tank.setAlive(false);
                            }
                            break;
                        }
                    }
                }
            }

            projectiles.removeAll(toRemove);

            if (tanks.stream().filter(Tank::isAlive).count() == 1) {
                winnerId = tanks.stream().filter(Tank::isAlive).findFirst().get().getId();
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
            for (int[] obstacle : OBSTACLES) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private boolean canMove(Tank tank) {
            int x = tank.getX();
            int y = tank.getY();
            Direction dir = tank.getDirection();

            switch (dir) {
                case NORTH:
                    y -= 1;
                    break;
                case EAST:
                    x += 1;
                    break;
                case SOUTH:
                    y += 1;
                    break;
                case WEST:
                    x -= 1;
                    break;
            }

            return isValidPosition(x, y) && !isObstacle(x, y);
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        public static class Tank {
            private final int id;
            private int x;
            private int y;
            private Direction direction;
            private int health;
            private boolean alive;

            public Tank(int id, int x, int y, Direction direction, int health) {
                this.id = id;
                this.x = x;
                this.y = y;
                this.direction = direction;
                this.health = health;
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

            public void setAlive(boolean alive) {
                this.alive = alive;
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

        public static enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}