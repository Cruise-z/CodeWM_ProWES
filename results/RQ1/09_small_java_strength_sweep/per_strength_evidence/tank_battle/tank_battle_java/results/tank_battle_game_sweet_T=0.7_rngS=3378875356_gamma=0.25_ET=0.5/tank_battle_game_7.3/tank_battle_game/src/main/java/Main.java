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
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            for (int i = 0; i < 2; i++) {
                Direction dir = (i == 0) ? Direction.EAST : Direction.WEST;
                Point startPos = (i == 0) ? new Point(1, 1) : new Point(5, 1);
                tanks.add(new Tank(i + 1, startPos, dir, INITIAL_HEALTH));
            }
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Direction dir = tank.getDirection();
                switch (dir) {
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
            }
        }

        public void turnRight(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Direction dir = tank.getDirection();
                switch (dir) {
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
            }
        }

        public void moveForward(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Point dest = nextPosition(tank, tank.getDirection());
                if (!isBoundBlocked(dest)) {
                    tank.setPosition(dest);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Point dest = nextPosition(tank, tank.getDirection());
                if (!isBoundBlocked(dest)) {
                    projectiles.add(new Projectile(tank Id, dest, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point dest = nextPosition(projectile, projectile.getDirection());
                if (isBoundBlocked(dest)) {
                    toRemove.add(projectile);
                } else {
                    projectile.setPosition(dest);
                    for (Tank tank : tanks) {
                        if (tank.getX() == dest.X && tank.getY() == dest.y && tank.isAlive()) {
                            tank.setHealth(tank.getHealth() - 1);
                            toRemove.add(projectile);
                            if(!tank.isAlive()) {
                                if(winnerId == -1) {
                                    winnerId = (tank.getId() == 1) ? 2 : 1;
                                }
                            }
                            break;
                        }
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
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null; // This won't happen with correct usage due to contract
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

        private boolean isBoundBlocked(Point pos) {
            return pos.x < 0 || pos.x >= WIDTH || pos.y < 0 || pos.y >= HEIGHT || isObstacle(pos.x, pos.y);
        }

        private Point nextPosition(Entity entity, Direction dir) {
            switch (dir) {
                case NORTH:
                    return new Point(entity.getX(), entity.getY() - 1);
                case EAST:
                    return new Point(entity.getX() + 1, entity.getY());
                case SOUTH:
                    return new Point(entity.getX(), entity.getY() + 1);
                case WEST:
                    return new Point(entity.getX() - 1, entity.getY());
                default:
                    // This won't happen with correct usage due to contract
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private Tank findTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null; // This won't happen with correct usage due to contract
        }


        static class Point {
            int x;
            int y;

            Point(int x, int y) {
                this.x = x;
                this.y = y;
            }
        }

        static class Entity {
            Direction direction;
            Point position;
            int health;

            Entity(Direction direction, Point position, int health) {
                this.direction = direction;
                this.position = position;
                this.health = health;
            }

            Direction getDirection() {
                return direction;
            }

            void setDirection(Direction direction) {
                this.direction = direction;
            }

            int getX() {
                return position.x;
            }

            int getY() {
                return position.y;
            }

            void setPosition(Point position) {
                this.position = position;
            }

            int getHealth() {
                return health;
            }

            void setHealth(int health) {
                this.health = health;
            }

            boolean isAlive() {
                return health > 0;
            }
        }

        public static class Tank extends Entity {
            private static final int ID_OFFSET = 1;
            private static final int INITIAL_Y_POS = 1;
            private static final int INITIAL_EAST_X_POS = 1;
            private static final int INITIAL_WEST_X_POS = 5; 

            private static Point calculateInitialPosition(int index) {
                Direction dir = (index == 0) ? Direction.EAST : Direction.WEST;
                int x = (index == 0) ? INITIAL_EAST_X_POS : INITIAL_WEST_X_POS;
                Point startPos = new Point(x, INITIAL_Y_POS);
                return startPos;
            }

           Tank(int id, Point position, Direction direction, int health) {
                super(direction, position, health);
            }

            public int getId() {
                return getX() == INITIAL_EAST_X_POS ? ID_OFFSET : ID_OFFSET + 1;
            }
        }

        public static class Projectile extends Entity {
            private static final int PROJECTILE_DAMAGE = 1;

            Projectile(int ownerId, Point position, Direction direction) {
                super(direction, position, INITIAL_HEALTH);
            }

            public int getOwnerId() {
                return getX() == INITIAL_EAST_X_POS ? ID_OFFSET : ID_OFFSET + 1;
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