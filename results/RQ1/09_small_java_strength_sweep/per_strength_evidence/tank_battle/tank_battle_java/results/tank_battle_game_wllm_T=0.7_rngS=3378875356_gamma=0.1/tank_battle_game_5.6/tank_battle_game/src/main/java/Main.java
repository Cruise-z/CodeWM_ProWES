
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Arena arena = new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int INITIAL_HEALTH = 2;
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;
        private long seed;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST, INITIAL_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, INITIAL_HEALTH));
            projectiles = new ArrayList<>();
            winnerId = -1;
            seed = 0;
        }

        public void resetWithSeed(long seed) {
            reset();
            this.seed = seed;
            // Note: Seed does not affect initial state in this scenario
        }

        public void turnLeft(int tankId) {
            for (Tank tank : tanks) {
                if (tank.id == tankId) {
                    switch (tank.direction) {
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
                    break;
                }
            }
        }

        public void turnRight(int tankId) {
            for (Tank tank : tanks) {
                if (tank.id == tankId) {
                    switch (tank.direction) {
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
                    break;
                }
            }
        }

        public void moveForward(int tankId) {
            for (Tank tank : tanks) {
                if (tank.id == tankId) {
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
                    if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                        tank.setx(newX);
                        tank.sety(newY);
                    }
                    break;
                }
            }
        }

        public void fire(int tankId) {
            for (Tank tank : tanks) {
                if (tank.id == tankId) {
                    int projectileX = tank.x;
                    int projectileY = tank.y;
                    switch (tank.direction) {
                        case NORTH:
                            projectileY--;
                            break;
                        case EAST:
                            projectileX++;
                            break;
                        case SOUTH:
                            projectileY++;
                            break;
                        case WEST:
                            projectileX--;
                            break;
                    }
                    if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
                        projectiles.add(new Projectile(tank.id, projectileX, projectileY, tank.direction));
                    }
                    break;
                }
            }
        }

        public void tick() {
            for (int i = 0; i < projectiles.size(); ) {
                Projectile projectile = projectiles.get(i);
                int newX = projectile.getX();
                int newY = projectile.getY();
                switch (projectile(direction) {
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

                // Remove projectiles at the edge or hitting obstacles
                if (!isValidPosition(newX, newY) || isObstacle(newX, newY)) {
                    projectiles.remove(i);
                    continue;
                }

                // Handle tank hitting the projectiles
                for (Tank tank : tanks) {
                    if (tank.id != projectile.getId() && tank.getX() == newX && tank.getY() == newY) {
                        takeDamage(tank, projectile.getId());
                        if (!tank.isAlive()) {
                            winnerId = (projectile.ownerId == 1) ? 2 : 1;
                        }
                        projectiles.remove(i);
                        continue;
                    }
                }

                // Update the projectiles
                projectile.setx(newX);
                projectile.sety(newY);
                i++;
            }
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
            return null; // Should never happen
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return (x == 1 && y == 2) || (x == 3 && y == 3) || (x == 0 && y == 5);
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private void takeDamage(Tank tank, int damageOwnerId) {
            tank.setHealth(tank.health - 1);
        }

        public static class Tank {
            private int id;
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

            public void setx(int x) {
                this.x = x;
            }

            public void sety(int y) {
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
            private int ownerId;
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

            public void setx(int x) {
                this.x = x;
            }

            public void sety(int y) {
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
}