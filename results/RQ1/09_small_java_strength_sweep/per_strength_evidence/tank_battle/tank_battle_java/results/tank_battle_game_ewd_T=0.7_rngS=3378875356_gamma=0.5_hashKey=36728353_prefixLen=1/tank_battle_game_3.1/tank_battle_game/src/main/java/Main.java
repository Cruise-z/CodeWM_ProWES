import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        new Arena(); // Constructs a fresh Arena instance
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private Integer winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, 2));
            projectiles = new ArrayList<>();
            winnerId = null;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                switch (tank.direction) {
                    case NORTH: tank.setDirection(Direction.WEST); break;
                    case EAST:  tank.setDirection(Direction.NORTH); break;
                    case SOUTH: tank.setDirection(Direction.EAST); break;
                    case WEST:  tank.setDirection(Direction.SOUTH); break;
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                switch (tank.direction) {
                    case NORTH: tank.setDirection(Direction.EAST); break;
                    case EAST:  tank.setDirection(Direction.SOUTH); break;
                    case SOUTH: tank.setDirection(Direction.WEST); break;
                    case WEST:  tank.setDirection(Direction.NORTH); break;
                }
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int newX = tank.getX();
                int newY = tank.getY();
                switch (tank.direction) {
                    case NORTH: newY--; break;
                    case EAST:  newX++; break;
                    case SOUTH: newY++; break;
                    case WEST:  newX--; break;
                }
                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    tank.setX(newX);
                    tank.setY(newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int projectileX = tank.getX();
                int projectileY = tank.getY();
                switch (tank.direction) {
                    case NORTH: projectileY--; break;
                    case EAST:  projectileX++; break;
                    case SOUTH: projectileY++; break;
                    case WEST:  projectileX--; break;
                }
                if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tank.getId(), projectileX, projectileY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>(projectiles);
            for (int i = 0; i < newProjectiles.size(); i++) {
                Projectile projectile = newProjectiles.get(i);
                int newX = projectile.getX();
                int newY = projectile.getY();
                switch (projectile.direction) {
                    case NORTH: newY--; break;
                    case EAST:  newX++; break;
                    case SOUTH: newY++; break;
                    case WEST:  newX--; break;
                }
                if (!isValidPosition(newX, newY) || isObstacle(newX, newY)) {
                    newProjectiles.remove(projectile);
                    continue;
                }
                for (Tank tank : tanks) {
                    if (tank.getId() != projectile.getOwnerId() && tank.getX() == newX && tank.getY() == newY) {
                        newProjectiles.remove(projectile);
                        tank.takeDamage();
                        if (!tank.isAlive()) {
                            setWinner(tank.getId());
                        }
                        continue;
                    }
                }
                projectile.setX(newX);
                projectile.setY(newY);
            }
            projectiles.clear();
            projectiles.addAll(newProjectiles);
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
            throw new IllegalArgumentException("Tank ID not found");
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            if (winnerId != null) {
                for (Tank tank : tanks) {
                    if (tank.getId() == winnerId) {
                        return winnerId;
                    }
                }
            }
            return -1;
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

        private void setWinner(int destroyedTankId) {
            for (Tank tank : tanks) {
                if (tank.getId() != destroyedTankId) {
                    winnerId = tank.getId();
                    return;
                }
            }
        }
    }

    public static enum Direction { NORTH, EAST, SOUTH, WEST }

    public static class Tank {
        private final int id;
        private final Direction initialDirection;
        private final int initialHealth;
        private int x, y;
        private Direction direction;
        private int health;

        public Tank(int id, int x, int y, Direction direction, int health) {
            this.id = id;
            this.initialX = x;
            this.initialY = y;
            this.initialDirection = direction;
            this.initialHealth = health;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
        }

        public int getId() { return id; }
        public int getX() { return x; }
        public int getY() { return y; }
        public Direction getDirection() { return direction; }
        public int getHealth() { return health; }
        public boolean isAlive() { return health > 0; }

        public void setX(int newX) { this.x = newX; }
        public void setY(int newY) { this.y = newY; }
        public void setDirection(Direction newDirection) { this.direction = newDirection; }

        public void takeDamage() { this.health--; }

        private final int initialX;
        private final int initialY;
    }

    public static class Projectile {
        private final int ownerId;
        private final Direction initialDirection;
        private int x, y;
        private Direction direction;

        public Projectile(int ownerId, int x, int y, Direction direction) {
            this.ownerId = ownerId;
            this.initialX = x;
            this.initialY = y;
            this.initialDirection = direction;
            this.x = x;
            this.y = y;
            this.direction = direction;
        }

        public int getOwnerId() { return ownerId; }
        public int getX() { return x; }
        public int getY() { return y; }
        public Direction getDirection() { return direction; }

        public void setX(int newX) { this.x = newX; }
        public void setY(int newY) { this.y = newY; }

        private final int initialX;
        private final int initialY;
    }
}