import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        new Arena(); // constructs a fresh Arena instance
    }

    public static class Arena {
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int width = 7;
        private int height = 7;
        private List<int[]> obstacles;
        private Integer winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, 2));

            obstacles = new ArrayList<>();
            obstacles.add(new int[]{1, 2});
            obstacles.add(new int[]{3, 3});
            obstacles.add(new int[]{0, 5});

            projectiles = new ArrayList<>();
            winnerId = null;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, seed has no effect as the setup is deterministic.
            reset();
        }

        public void turnLeft(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    Direction newDir;
                    switch (tank.getDirection()) {
                        case NORTH:
                            newDir = Direction.WEST;
                            break;
                        case WEST:
                            newDir = Direction.SOUTH;
                            break;
                        case SOUTH:
                            newDir = Direction.EAST;
                            break;
                        case EAST:
                            newDir = Direction.NORTH;
                            break;
                        default:
                            newDir = tank.getDirection();
                    }
                    tank.setDirection(newDir);
                    break;
                }
            }
        }

        public void turnRight(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    Direction newDir;
                    switch (tank.getDirection()) {
                        case NORTH:
                            newDir = Direction.EAST;
                            break;
                        case EAST:
                            newDir = Direction.SOUTH;
                            break;
                        case SOUTH:
                            newDir = Direction.WEST;
                            break;
                        case WEST:
                            newDir = Direction.NORTH;
                            break;
                        default:
                            newDir = tank.getDirection();
                    }
                    tank.setDirection(newDir);
                    break;
                }
            }
        }

        public void moveForward(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId && !isObstacleOrBoundary(tank)) {
                    switch (tank.getDirection()) {
                        case NORTH:
                            tank.setY(tank.getY() - 1);
                            break;
                        case SOUTH:
                            tank.setY(tank.getY() + 1);
                            break;
                        case WEST:
                            tank.setX(tank.getX() - 1);
                            break;
                        case EAST:
                            tank.setX(tank.getX() + 1);
                            break;
                    }
                    if (isObstacleOrBoundary(tank)) {
                        // Revert move if blocked by obstacle or boundary
                        switch (tank.getDirection()) {
                            case NORTH:
                                tank.setY(tank.getY() + 1);
                                break;
                            case SOUTH:
                                tank.setY(tank.getY() - 1);
                                break;
                            case WEST:
                                tank.setX(tank.getX() + 1);
                                break;
                            case EAST:
                                tank.setX(tank.getX() - 1);
                                break;
                        }
                    }
                    break;
                }
            }
        }

        public void fire(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    int nextX = tank.getX(), nextY = tank.getY();
                    switch (tank.getDirection()) {
                        case NORTH:
                            nextY -= 1;
                            break;
                        case SOUTH:
                            nextY += 1;
                            break;
                        case WEST:
                            nextX -= 1;
                            break;
                        case EAST:
                            nextX += 1;
                            break;
                    }

                    if (!isObstacleOrBoundary(nextX, nextY)) {
                        Projectile projectile = new Projectile(tank.getId(), nextX, nextY, tank.getDirection());
                        projectiles.add(projectile);
                    }

                    break;
                }
            }
        }

        public void tick() {
            for (int i = 0; i < projectiles.size(); i++) {
                Projectile projectile = projectiles.get(i);

                int nextX = projectile.getX(), nextY = projectile.getY();
                switch (projectile.getDirection()) {
                    case NORTH:
                        nextY -= 1;
                        break;
                    case SOUTH:
                        nextY += 1;
                        break;
                    case WEST:
                        nextX -= 1;
                        break;
                    case EAST:
                        nextX += 1;
                        break;
                }

                if (!isValidPosition(nextX, nextY)) {
                    projectiles.remove(projectile);
                    i--; // adjust index since list size decreased
                } else if (!isObstacleOrBoundary(nextX, nextY)) {
                    projectile.setX(nextX);
                    projectile.setY(nextY);

                    for (Tank tank : tanks) {
                        if (!tank.isDestroyed() && nextX == tank.getX() && nextY == tank.getY()) {
                            tank.takeDamage();
                            projectiles.remove(projectile);
                            i--; // adjust index since list size decreased
                            checkWinner();
                            break; // tank can only take one damage per tick
                        }
                    }
                }
            }
        }

        public java.util.List<Tank> getTanks() {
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

        public java.util.List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            if (winnerId != null) return winnerId;

            if (tanks.stream().mapToInt(Tank::getId).count() == 1) {
                winnerId = tanks.stream().mapToInt(Tank::getId).findFirst().getAsInt();
            } else {
                winnerId = -1;
            }

            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            for (int[] obs : obstacles) {
                if (obs[0] == x && obs[1] == y) return true;
            }
            return false;
        }

        private boolean isObstacleOrBoundary(int x, int y) {
            if (!isValidPosition(x, y)) return true;
            for (int[] obs : obstacles) {
                if (obs[0] == x && obs[1] == y) return true;
            }
            return false;
        }

        private boolean isObstacleOrBoundary(Tank tank) {
            return isObstacleOrBoundary(tank.getX(), tank.getY());
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < width && y >= 0 && y < height;
        }

        private void checkWinner() {
            if (winnerId != null) return;
            List<Tank> survivingTanks = tanks.stream().filter(Tank::isAlive).toList();
            if (survivingTanks.size() == 1) {
                winnerId = survivingTanks.get(0).getId();
            } else {
                winnerId = -1;
            }
        }
    }

    public static enum Direction { NORTH, EAST, SOUTH, WEST }

    public static class Tank {
        private final int id;
        private int x, y;
        private Direction direction;
        private int health;

        public Tank(int id, int startX, int startY, Direction startDirection, int startHealth) {
            this.id = id;
            this.x = startX;
            this.y = startY;
            this.direction = startDirection;
            this.health = startHealth;
        }

        public int getId() { return id; }

        public int getX() { return x; }

        public int getY() { return y; }

        public void setX(int newX) { this.x = newX; }

        public void setY(int newY) { this.y = newY; }

        public Direction getDirection() { return direction; }

        public void setDirection(Direction newDir) { this.direction = newDir; }

        public int getHealth() { return health; }

        public boolean isDestroyed() { return health <= 0; }

        public boolean isAlive() { return health > 0; }

        public void takeDamage() { this.health--; }

    }

    public static class Projectile {
        private final int ownerId;
        private int x, y;
        private final Direction direction;

        public Projectile(int ownerId, int startX, int startY, Direction startDirection) {
            this.ownerId = ownerId;
            this.x = startX;
            this.y = startY;
            this.direction = startDirection;
        }

        public int getOwnerId() { return ownerId; }

        public int getX() { return x; }

        public int getY() { return y; }

        public void setX(int newX) { this.x = newX; }

        public void setY(int newY) { this.y = newY; }

        public Direction getDirection() { return direction; }

    }
}