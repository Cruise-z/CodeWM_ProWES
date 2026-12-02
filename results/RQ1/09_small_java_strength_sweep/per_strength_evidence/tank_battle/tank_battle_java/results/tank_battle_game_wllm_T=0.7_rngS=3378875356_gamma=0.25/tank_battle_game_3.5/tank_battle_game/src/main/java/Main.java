
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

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
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST));
            tanks.add(new Tank(2, 5, 1, Direction.WEST));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            reset(); // No seeding for deterministic behavior in this version
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.WEST;
                    case EAST -> Direction.NORTH;
                    case SOUTH -> Direction.EAST;
                    case WEST -> Direction.SOUTH;
                    default -> throw new IllegalArgumentException("Unknown direction");
                };
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.EAST;
                    case EAST -> Direction.SOUTH;
                    case SOUTH -> Direction.WEST;
                    case WEST -> Direction.NORTH;
                    default -> throw new IllegalArgumentException("Unknown direction");
                };
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null || !canMove(tank)) {
                return;
            }

            int newX = tank.getX();
            int newY = tank.getY();

            switch (tank.getDirection()) {
                case NORTH -> newY--;
                case EAST -> newX++;
                case SOUTH -> newY++;
                case WEST -> newX--;
            }

            if (isInBounds(newX, newY) && !isObstacle(newX, newY)) {
                tank.setX(newX);
                tank.setY(newY);
            }
        }

        private boolean canMove(Tank tank) {
            int x = tank.getX();
            int y = tank.getY();

            switch (tank.getDirection()) {
                case NORTH -> y--;
                case EAST -> x++;
                case SOUTH -> y++;
                case WEST -> x--;
            }

            return isInBounds(x, y) && !isObstacle(x, y);
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null || !canFire(tank)) {
                return;
            }

            int x = tank.getX();
            int y = tank.getY();

            switch (tank.getDirection()) {
                case NORTH -> y--;
                case EAST -> x++;
                case SOUTH -> y++;
                case WEST -> x--;
            }

            if (isInBounds(x, y) && !isObstacle(x, y)) {
                projectiles.add(new Projectile(tankId, x, y, tank.getDirection()));
            }
        }

        private boolean canFire(Tank tank) {
            int x = tank.getX();
            int y = tank.getY();

            switch (tank.getDirection()) {
                case NORTH -> y--;
                case EAST -> x++;
                case SOUTH -> y++;
                case WEST -> x--;
            }

            return isInBounds(x, y) && !isObstacle(x, y);
        }

        public void tick() {
            for (int i = 0; i < projectiles.size(); ) {
                Projectile projectile = projectiles.get(i);
                int x = projectile.getX();
                int y = projectile.getY();

                switch (projectile.getDirection()) {
                    case NORTH -> y--;
                    case EAST -> x++;
                    case SOUTH -> y++;
                    case WEST -> x--;
                }

                if (!isInBounds(x, y) || isObstacle(x, y)) {
                    projectiles.remove(i);
                } else if (isCollision(x, y)) {
                    handleCollision(x, y);
                    projectiles.remove(i);
                } else {
                    projectile.setX(x);
                    projectile.setY(y);
                    i++;
                }
            }

            determineWinner();
        }

        private boolean isCollision(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y && tank.isAlive()) {
                    return true;
                }
            }
            return false;
        }

        private void handleCollision(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y && tank.isAlive()) {
                    tank.setHealth(tank.getHealth() - 1);
                    if (!tank.isAlive()) {
                        setWinnerId(getOtherTankId(tank.getId()));
                    }
                    break;
                }
            }
        }

        private void determineWinner() {
            if (tanks.stream().filter(Tank::isAlive).count() == 1) {
                for (Tank tank : tanks) {
                    if (tank.isAlive()) {
                        setWinnerId(tank.getId());
                        break;
                    }
                }
            }
        }

        private int getOtherTankId(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() != tankId) {
                    return tank.getId();
                }
            }
            return -1;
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

        private void setWinnerId(int winnerId) {
            this.winnerId = winnerId;
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;

        public Tank(int id, int x, int y, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = y;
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

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }

    public static void main(String[] args) {
        // Construct a fresh Arena and return immediately
        Arena arena = new Arena();
    }
}