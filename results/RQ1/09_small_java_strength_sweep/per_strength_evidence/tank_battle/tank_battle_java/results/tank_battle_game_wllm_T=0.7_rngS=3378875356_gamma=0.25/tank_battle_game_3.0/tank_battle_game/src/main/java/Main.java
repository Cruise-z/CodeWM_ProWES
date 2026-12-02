
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a fresh Arena and immediately exit main
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private static final int INITIAL_HEALTH = 2;

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            this.tanks = new ArrayList<>(2);
            this.projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;

            tanks.add(new Tank(1, 1, 1, Direction.EAST, INITIAL_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, INITIAL_HEALTH));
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
            if (tank == null || isObstacle(tank.getX() + tank.getDirection().getDeltaX(), tank.getY() + tank.getDirection().getDeltaY())) {
                return;
            }

            switch (tank.getDirection()) {
                case NORTH:
                    if (tank.getY() > 0) tank.setY(tank.getY() - 1);
                    break;
                case EAST:
                    if (tank.getX() < WIDTH - 1) tank.setX(tank.getX() + 1);
                    break;
                case SOUTH:
                    if (tank.getY() < HEIGHT - 1) tank.setY(tank.getY() + 1);
                    break;
                case WEST:
                    if (tank.getX() > 0) tank.setX(tank.getX() - 1);
                    break;
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) return;

            int x = tank.getX() + tank.getDirection().getDeltaX();
            int y = tank.getY() + tank.getDirection().getDeltaY();
            if (!isInBounds(x, y) || isObstacle(x, y)) return;

            projectiles.add(new Projectile(tank.getId(), x, y, tank.getDirection()));
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                int newX = projectile.getX() + projectile.getDirection().getDeltaX();
                int newY = projectile.getY() + projectile.getDirection().getDeltaY();

                if (!isInBounds(newX, newY) || isObstacle(newX, newY)) {
                    projectiles.remove(projectile);
                    continue;
                }

                for (Tank tank : tanks) {
                    if (tank.getX() == newX && tank.getY() == newY && tank.isAlive()) {
                        tank.setHealth(tank.getHealth() - 1);
                        if (tank.getHealth() <= 0) tank.setAlive(false);
                        winnerId = (tank.getId() == 1) ? 2 : 1;
                    }
                }

                projectile.setX(newX);
                projectile.setY(newY);
            }

            if (tanks.stream().filter(Tank::isAlive).count() == 1) {
                winnerId = tanks.stream().filter(Tank::isAlive).findFirst().get().getId();
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanks));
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
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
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

        public enum Direction {
            NORTH(-1, 0),
            EAST(0, 1),
            SOUTH(1, 0),
            WEST(0, -1);

            private final int deltaX;
            private final int deltaY;

            Direction(int deltaX, int deltaY) {
                this.deltaX = deltaX;
                this.deltaY = deltaY;
            }

            public int getDeltaX() {
                return deltaX;
            }

            public int getDeltaY() {
                return deltaY;
            }
        }
    }
}