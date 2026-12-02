import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Arena arena = new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final int[][] OBSTACLE_MAP = {{1, 2}, {3, 3}, {0, 5}};
        private static final int NUM_TANKS = 2;
        private static final int TANK_HEALTH = 2;
        private static final int PROJECTILE_DAMAGE = 1;

        private int winnerId;
        private Tank[] tanks;
        private List<Projectile> projectiles;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L); // Use fixed seed for default reset
        }

        public void resetWithSeed(long seed) {
            tanks = new Tank[NUM_TANKS];
            tanks[0] = new Tank(1, 1, 1, Direction.EAST, TANK_HEALTH);
            tanks[1] = new Tank(2, 5, 1, Direction.WEST, TANK_HEALTH);
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            tanks[tankId - 1].turn(Direction.LEFT);
        }

        public void turnRight(int tankId) {
            tanks[tankId - 1].turn(Direction.RIGHT);
        }

        public void moveForward(int tankId) {
            Tank tank = tanks[tankId - 1];
            int[] nextPosition = getNextPosition(tank);
            if (!isObstacle(nextPosition[0], nextPosition[1])) {
                tank.setPosition(nextPosition[0], nextPosition[1]);
            }
        }

        private int[] getNextPosition(Tank tank) {
            int[] nextPosition = new int[2];
            switch (tank.getDirection()) {
                case NORTH:
                    nextPosition[0] = tank.getX();
                    nextPosition[1] = tank.getY() - 1;
                    break;
                case EAST:
                    nextPosition[0] = tank.getX() + 1;
                    nextPosition[1] = tank.getY();
                    break;
                case SOUTH:
                    nextPosition[0] = tank.getX();
                    nextPosition[1] = tank.getY() + 1;
                    break;
                case WEST:
                    nextPosition[0] = tank.getX() - 1;
                    nextPosition[1] = tank.getY();
                    break;
            }
            return nextPosition;
        }

        public void fire(int tankId) {
            int[] nextPosition = getNextProjectilePosition(tankId);
            if (nextPosition != null) {
                projectile.add(new Projectile(tankId, nextPosition[0], nextPosition[1], tanks[tankId - 1].getDirection()));
            }
        }

        private int[] getNextProjectilePosition(int tankId) {
            int[] nextPosition = getNextPosition(tanks[tankId - 1]);
            if (isValidPosition(nextPosition[0], nextPosition[1]) && !isObstacle(nextPosition[0], nextPosition[1])) {
                return nextPosition;
            }
            return null;
        }

        public void tick() {
            List<Projectile> removedProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int[] nextPosition = getNextProjectilePosition(projectile.getOwnerId());
                if (nextPosition != null) {
                    if (isValidPosition(nextPosition[0], nextPosition[1])) {
                        boolean collision = false;
                        for (Tank tank : tanks) {
                            if (tank.getX() == nextPosition[0] && tank.getY() == nextPosition[1] && projectile.canHit(tank.getId())) {
                                tank.takeDamage(PROJECTILE_DAMAGE);
                                collision = true;
                                removedProjectiles.add(projectile);
                                if (!tank.isAlive()) {
                                    setWinner(tank.getId() == 1 ? 2 : 1);
                                    break;
                                }
                            }
                        }
                        if (!collision && !isObstacle(nextPosition[0], nextPosition[1])) {
                            projectile.move(nextPosition[0], nextPosition[1]);
                            continue;
                        }
                    }
                }
                removedProjectiles.add(projectile);
            }
            projectiles.removeAll(removedProjectiles);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(List.of(tanks));
        }

        public Tank getTank(int tankId) {
            return tanks[tankId - 1];
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLE_MAP) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private void setWinner(int winnerId) {
            this.winnerId = winnerId;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }
    }

    public static class Tank {
        private final int id;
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

        public void turn(Tank.Direction turnDir) {
            switch (turnDir) {
                case LEFT:
                    if (direction == Direction.NORTH) {
                        direction = Direction.WEST;
                    } else {
                        direction = Direction.values()[direction.ordinal() - 1];
                    }
                    break;
                case RIGHT:
                    if (direction == Direction.WEST) {
                        direction = Direction.NORTH;
                    } else {
                        direction = Direction.values()[direction.ordinal() + 1];
                    }
                    break;
            }
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void takeDamage(int amount) {
            health -= amount;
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

        public void move(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public boolean canHit(int tankId) {
            return ownerId != tankId;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST;

        public enum TankTurn {
            LEFT, RIGHT
        }
    }
}