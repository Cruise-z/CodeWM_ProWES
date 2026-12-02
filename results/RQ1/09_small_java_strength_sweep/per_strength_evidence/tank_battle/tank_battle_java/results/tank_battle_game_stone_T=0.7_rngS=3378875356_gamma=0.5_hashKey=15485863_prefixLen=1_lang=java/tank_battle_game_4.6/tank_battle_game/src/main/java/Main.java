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
        private static final List<int[]> OBSTACLE_LIST = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});

        private Tank tank1;
        private Tank tank2;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tank1 = new Tank(1, 1, Direction.EAST, 2);
            tank2 = new Tank(2, 5, Direction.WEST, 2);
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            reset(); // Seed is stored or used for future randomness if needed
        }

        public void turnLeft(int tankId) {
            getTankById(tankId).turn(Direction.LEFT);
        }

        public void turnRight(int tankId) {
            getTankById(tankId).turn(Direction.RIGHT);
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            int newX = tank.getX();
            int newY = tank.getY();

            switch (tank.getDirection()) {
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
                tank.setPosition(newX, newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            int posX = tank.getX();
            int posY = tank.getY();

            switch (tank.getDirection()) {
                case NORTH:
                    posY--;
                    break;
                case EAST:
                    posX++;
                    break;
                case SOUTH:
                    posY++;
                    break;
                case WEST:
                    posX--;
                    break;
            }

            if (isValidPosition(posX, posY) && !isObstacle(posX, posY)) {
                projectiles.add(new Projectile(tank.getId(), posX, posY, tank.getDirection()));
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>(projectiles);

            for (Projectile projectile : projectiles) {
                int posX = projectile.getX();
                int posY = projectile.getY();

                switch (projectile.getDirection()) {
                    case NORTH:
                        posY--;
                        break;
                    case EAST:
                        posX++;
                        break;
                    case SOUTH:
                        posY++;
                        break;
                    case WEST:
                        posX--;
                        break;
                }

                if (!isValidPosition(posX, posY) || isObstacle(posX, posY)) {
                    newProjectiles.remove(projectile);
                } else {
                    projectile.setPosition(posX, posY);
                }

                Tank hitTank = checkTankHit(projectile);
                if (hitTank != null) {
                    newProjectiles.remove(projectile);
                    if (hitTank.getHealth() > 0) {
                        hitTank.setHealth(hitTank.getHealth() - 1);
                        if (hitTank.getHealth() <= 0) {
                            if (hitTank.getId() == tank1.getId()) {
                                winnerId = tank2.getId();
                            } else {
                                winnerId = tank1.getId();
                            }
                            newProjectiles.clear();
                            break;
                        }
                    }
                }
            }

            projectiles = newProjectiles;
        }

        private Tank checkTankHit(Projectile projectile) {
            if (projectile.getX() == tank1.getX() && projectile.getY() == tank1.getY() && tank1.getHealth() > 0) {
                return tank1;
            }
            if (projectile.getX() == tank2.getX() && projectile.getY() == tank2.getY() && tank2.getHealth() > 0) {
                return tank2;
            }
            return null;
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(List.of(tank1, tank2));
        }

        public Tank getTank(int tankId) {
            return getTankById(tankId);
        }

        private Tank getTankById(int tankId) {
            if (tankId == tank1.getId()) {
                return tank1;
            } else if (tankId == tank2.getId()) {
                return tank2;
            }
            throw new IllegalArgumentException("Tank ID not found");
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLE_LIST.stream()
                                .anyMatch(obstacle -> obstacle[0] == x && obstacle[1] == y);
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

        public void turn(Tank.Direction turnDir) {
            switch (turnDir) {
                case RIGHT:
                    if (direction == Direction.NORTH) {
                        direction = Direction.EAST;
                    } else if (direction == Direction.EAST) {
                        direction = Direction.SOUTH;
                    } else if (direction == Direction.SOUTH) {
                        direction = Direction.WEST;
                    } else if (direction == Direction.WEST) {
                        direction = Direction.NORTH;
                    }
                    break;
                case LEFT:
                    if (direction == Direction.NORTH) {
                        direction = Direction.WEST;
                    } else if (direction == Direction.EAST) {
                        direction = Direction.NORTH;
                    } else if (direction == Direction.SOUTH) {
                        direction = Direction.EAST;
                    } else if (direction == Direction.WEST) {
                        direction = Direction.SOUTH;
                    }
                    break;
            }
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void setHealth(int health) {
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

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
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
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST,
        RIGHT,
        LEFT;
    }
}