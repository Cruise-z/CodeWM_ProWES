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
        private static final int[][] OBSTACLE_MAP = {
            {1, 2},
            {3, 3},
            {0, 5}
        };
        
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
            projectiles = new ArrayList<>();
            winnerId = -1;
            tanks.add(new Tank(1, 1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, 2));
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                switch (tank.direction) {
                    case NORTH:
                        tank.direction = Direction.WEST;
                        break;
                    case WEST:
                        tank.direction = Direction.SOUTH;
                        break;
                    case SOUTH:
                        tank.direction = Direction.EAST;
                        break;
                    case EAST:
                        tank.direction = Direction.NORTH;
                        break;
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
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
            Tank tank = getTank(tankId);
            if (tank != null && !isObstacle(tank.nextPosition())) {
                int[] nextPos = tank.nextPosition();
                if (nextPos[0] >= 0 && nextPos[0] < ARENA_WIDTH && nextPos[1] >= 0 && nextPos[1] < ARENA_HEIGHT) {
                    tank.x = nextPos[0];
                    tank.y = nextPos[1];
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                int[] nextPos = getNextProjectilePosition(tank);
                if (nextPos[0] >= 0 && nextPos[0] < ARENA_WIDTH && nextPos[1] >= 0 && nextPos[1] < ARENA_HEIGHT && !isObstacle(nextPos)) {
                    projectiles.add(new Projectile(tank.id, nextPos[0], nextPos[1], tank.direction));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int[] nextPos = getNextProjectilePosition(projectile);
                if (nextPos[0] >= 0 && nextPos[0] < ARENA_WIDTH && nextPos[1] >= 0 && nextPos[1] < ARENA_HEIGHT && !isObstacle(nextPos)) {
                    boolean collided = false;
                    for (Tank tank : tanks) {
                        if (nextPos[0] == tank.x && nextPos[1] == tank.y) {
                            collided = true;
                            tank.health -= 1;
                            if (tank.health <= 0) {
                                tanks.remove(tank);
                                if (tanks.size() == 1) {
                                    winnerId = tanks.get(0).id;
                                }
                            }
                            break;
                        }
                    }
                    if (!collided) {
                        newProjectiles.add(new Projectile(projectile.ownerId, nextPos[0], nextPos[1], projectile.direction));
                    }
                }
            }
            projectiles = newProjectiles;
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
            return null;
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

        private int[] getNextProjectilePosition(Tank tank) {
            int[] pos = new int[2];
            switch (tank.direction) {
                case NORTH:
                    pos[0] = tank.x;
                    pos[1] = tank.y - 1;
                    break;
                case EAST:
                    pos[0] = tank.x + 1;
                    pos[1] = tank.y;
                    break;
                case SOUTH:
                    pos[0] = tank.x;
                    pos[1] = tank.y + 1;
                    break;
                case WEST:
                    pos[0] = tank.x - 1;
                    pos[1] = tank.y;
                    break;
            }
            return pos;
        }

        private int[] getNextProjectilePosition(Projectile projectile) {
            int[] pos = new int[2];
            switch (projectile.direction) {
                case NORTH:
                    pos[0] = projectile.x;
                    pos[1] = projectile.y - 1;
                    break;
                case EAST:
                    pos[0] = projectile.x + 1;
                    pos[1] = projectile.y;
                    break;
                case SOUTH:
                    pos[0] = projectile.x;
                    pos[1] = projectile.y + 1;
                    break;
                case WEST:
                    pos[0] = projectile.x - 1;
                    pos[1] = projectile.y;
                    break;
            }
            return pos;
        }
    }

    public static class Tank {
        public int id;
        public int x;
        public int y;
        public Direction direction;
        public int health;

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

        public int[] nextPosition() {
            int[] nextPos = new int[2];
            switch (direction) {
                case NORTH:
                    nextPos[0] = x;
                    nextPos[1] = y - 1;
                    break;
                case EAST:
                    nextPos[0] = x + 1;
                    nextPos[1] = y;
                    break;
                case SOUTH:
                    nextPos[0] = x;
                    nextPos[1] = y + 1;
                    break;
                case WEST:
                    nextPos[0] = x - 1;
                    nextPos[1] = y;
                    break;
            }
            return nextPos;
        }
    }

    public static class Projectile {
        public int ownerId;
        public int x;
        public int y;
        public Direction direction;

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
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}