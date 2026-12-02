import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Construct a fresh Arena and return immediately
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private static final int INITIAL_HEALTH = 2;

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
            // Using seed for potential future expansion if randomization is needed
            tanks = new ArrayList<>();
            for (int i = 1; i <= 2; i++) {
                Direction dir = (i == 1) ? Direction.EAST : Direction.WEST;
                tanks.add(new Tank(i, (i == 1) ? 1 : 5, 1, dir, INITIAL_HEALTH));
            }
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankInternal(tankId);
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

        public void turnRight(int tankId) {
            Tank tank = getTankInternal(tankId);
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

        public void moveForward(int tankId) {
            Tank tank = getTankInternal(tankId);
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

            if (isInBounds(newX, newY) && !isObstacle(newX, newY)) {
                tank.x = newX;
                tank.y = newY;
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankInternal(tankId);
            int x = tank.x;
            int y = tank.y;

            switch (tank.direction) {
                case NORTH:
                    y--;
                    break;
                case EAST:
                    x++;
                    break;
                case SOUTH:
                    y++;
                    break;
                case WEST:
                    x--;
                    break;
            }

            if (isInBounds(x, y) && !isObstacle(x, y)) {
                projectiles.add(new Projectile(tank.id, x, y, tank.direction));
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>(projectiles);

            for (Projectile projectile : projects){
                int newX = projectile.x;
                int newY = projectile.y;

                switch (projectile.direction) {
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

                if (!isInBounds(newX, newY) || isObstacle(newX, newY)) {
                    toRemove.add(projectile);
                    continue;
                }

                projectil.setX(newX);
                projectile.setY(newY);

                for (Tank tank : tanks) {
                    if (tank.id != projectile.ownerId && tank.isAlive() && tank.x == newX && tank.y == newY) {
                        tank.setHealth(tank.health - 1);
                        toRemove.add(projectile);
                        if (!tank.isAlive()) {
                            winnerId = (tank.id == 1) ? 2 : 1;
                        }
                        break;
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
                if (tank.id == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Invalid tank Id");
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

        private Tank getTankInternal(int tankId) {
            for (Tank tank : tanks) {
                if (tank.id == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Invalid tank Id");
        }


        public static class Tank {
            public final int id;
            private int x;
            private int y;
            private Direction direction;
            private int health;

            public Tank(int id, int x, int y, Direction direction, int health) {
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

            private void setX(int x) {
                this.x = x;
            }

            private void setY(int y) {
                this.y = y;
            }

            private void setHealth(int health) {
                this.health = health;
            }
        }

        public static class Projectile {
            public final int ownerId;
            private int x;
            private int y;
            public final Direction direction;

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

            private void setX(int x) {
                this.x = x;
            }

            private void setY(int y) {
                this.y = y;
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}