
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Entry point constructs a new Arena and returns without side effects
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final List<int[]> OBSTACLES = List.of(
                new int[]{1, 2},
                new int[]{3, 3},
                new int[]{0, 5}
        );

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
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;

            tanks.add(new Tank(1, 1, 0, 2, this));  // Tank 1: id=1, position (1,1), direction EAST, health=2
            tanks.add(new Tank(2, 5, 2, 2, this));  // Tank 2: id=2, position (5,1), direction WEST, health=2
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;
            tank.setDirection((Direction) ((Direction[]) Direction.values())[(tank.getDirection().ordinal() + 3) % 4]);
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;
            tank.setDirection((Direction) ((Direction[]) Direction.values())[(tank.getDirection().ordinal() + 1) % 4]);
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null || !canMove(tank.getX(), tank.getY(), tank.getDirection())) return;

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

        private boolean canMove(int x, int y, Direction direction) {
            switch (direction) {
                case NORTH:
                    return y > 0 && !isObstacle(x, y - 1);
                case EAST:
                    return x < ARENA_WIDTH - 1 && !isObstacle(x + 1, y);
                case SOUTH:
                    return y < ARENA_HEIGHT - 1 && !isObstacle(x, y + 1);
                case WEST:
                    return x > 0 && !isObstacle(x - 1, y);
                default:
                    return false;
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;

            int x = tank.getX();
            int y = tank.getY();
            Direction dir = tank.getDirection();

            switch (dir) {
                case NORTH:
                    if (y > 0 && !isObstacle(x, y - 1)) {
                        projectiles.add(new Projectile(tankId, x, y - 1, dir));
                    }
                    break;
                case EAST:
                    if (x < ARENA_WIDTH - 1 && !isObstacle(x + 1, y)) {
                        projectiles.add(new Projectile(tankId, x + 1, y, dir));
                    }
                    break;
                case SOUTH:
                    if (y < ARENA_HEIGHT - 1 && !isObstacle(x, y + 1)) {
                        projectiles.add(new Projectile(tankId, x, y + 1, dir));
                    }
                    break;
                case WEST:
                    if (x > 0 && !isObstacle(x - 1, y)) {
                        projectiles.add(new Projectile(tankId, x - 1, y, dir));
                    }
                    break;
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int nextX = projectile.getX();
                int nextY = projectile.getY();
                Direction dir = projectile.getDirection();

                switch (dir) {
                    case NORTH:
                        nextY--;
                        break;
                    case EAST:
                        nextX++;
                        break;
                    case SOUTH:
                        nextY++;
                        break;
                    case WEST:
                        nextX--;
                        break;
                }

                if (!isValidPosition(nextX, nextY) || isObstacle(nextX, nextY)) {
                    toRemove.add(projectile);
                } else {
                    projectile.setX(nextX);
                    projectile.setY(nextY);
                }

                if (isValidPosition(nextX, nextY)) {
                    for (Tank tank : tanks) {
                        if (tank.getX() == nextX && tank.getY() == nextY) {
                            tank.takeDamage(1);
                            toRemove.add(projectile);
                            break;
                        }
                    }
                }

                if (toRemove.contains(projectile)) {
                    checkWinner();
                }
            }

            projectiles.removeAll(toRemove);
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLES) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private void checkWinner() {
            List<Tank> aliveTanks = new ArrayList<>(tanks);
            aliveTanks.removeIf(tank -> !tank.isAlive());

            if (aliveTanks.size() == 1) {
                winnerId = aliveTanks.get(0).getId();
            }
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
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;
        private final Arena arena;

        public Tank(int id, int x, int y, int health, Arena arena) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = Direction.EAST; // Default direction
            this.health = health;
            this.arena = arena;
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

        public void takeDamage(int damage) {
            health -= damage;
            if (health < 0) {
                health = 0;
            }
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
}