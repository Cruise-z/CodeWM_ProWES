import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final Set<Point> OBSTACLES = Set.of(
            new Point(1, 2),
            new Point(3, 3),
            new Point(0, 5)
        );
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = List.of(
                new Tank(1, 1, 1, Direction.EAST),
                new Tank(2, 5, 1, Direction.WEST)
            );
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // Seed is unused for this fixed fixture; retain for future expansion
            reset();
        }

        public void turnLeft(int tankId) {
            findTank(tankId).turnLeft();
        }

        public void turnRight(int tankId) {
            findTank(tankId).turnRight();
        }

        public void moveForward(int tankId) {
            Tank tank = findTank(tankId);
            Point newPosition = calculateNewPosition(tank);
            if (!isWithinBounds(newPosition) || isObstacle(newPosition.x(), newPosition.y())) {
                return;
            }
            tank.setPosition(newPosition.x(), newPosition.y());
        }

        public void fire(int tankId) {
            Tank tank = findTank(tankId);
            Point projectilePosition = calculateNewPosition(tank);
            if (!isWithinBounds(projectilePosition) || isObstacle(projectilePosition.x(), projectilePosition.y())) {
                return;
            }
            projectiles.add(new Projectile(tank.getId(), projectilePosition.x(), projectilePosition.y(), tank.getDirection()));
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = calculateNewPosition(projectile);
                if (!isWithinBounds(newPosition) || isObstacle(newPosition.x(), newPosition.y())) {
                    toRemove.add(projectile);
                    continue;
                }
                Tank hitTank = findTankAt(newPosition);
                if (hitTank != null) {
                    hitTank.takeDamage();
                    if (!hitTank.isAlive()) {
                        toRemove.add(projectile);
                        winnerId = 3 - hitTank.getId(); // Winner is the opposite tank
                    }
                }
                projectile.setPosition(newPosition.x(), newPosition.y());
            }
            projectiles.removeAll(toRemove);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return findTank(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Point(x, y));
        }

        private Tank findTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Tank not found");
        }

        private Tank findTankAt(Point position) {
            for (Tank tank : tanks) {
                if (tank.getX() == position.x() && tank.getY() == position.y()) {
                    return tank;
                }
            }
            return null;
        }

        private Point calculateNewPosition(Moveable moveable) {
            Direction direction = moveable.getDirection();
            switch (direction) {
                case NORTH:
                    return new Point(moveable.getX(), moveable.getY() - 1);
                case EAST:
                    return new Point(moveable.getX() + 1, moveable.getY());
                case SOUTH:
                    return new Point(moveable.getX(), moveable.getY() + 1);
                case WEST:
                    return new Point(moveable.getX() - 1, moveable.getY());
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean isWithinBounds(Point position) {
            return position.x() >= 0 && position.x() < WIDTH && position.y() >= 0 && position.y() < HEIGHT;
        }

        private interface Moveable {
            int getX();
            int getY();
            Direction getDirection();
            void setPosition(int x, int y);
        }

        private static class Point {
            private final int x;
            private final int y;

            private Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            private int x() {
                return x;
            }

            private int y() {
                return y;
            }
        }

        public static class Tank implements Moveable {
            private int id;
            private int x;
            private int y;
            private Direction direction;
            private int health;

            private Tank(int id, int x, int y, Direction direction) {
                this.id = id;
                this.x = x;
                this.y = y;
                this.direction = direction;
                this.health = 2;
            }

            @Override
            public int getX() {
                return x;
            }

            @Override
            public int getY() {
                return y;
            }

            @Override
            public Direction getDirection() {
                return direction;
            }

            @Override
            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }

            public void turnLeft() {
                switch (direction) {
                    case NORTH:
                        direction = Direction.WEST;
                        break;
                    case EAST:
                        direction = Direction.NORTH;
                        break;
                    case SOUTH:
                        direction = Direction.EAST;
                        break;
                    case WEST:
                        direction = Direction.SOUTH;
                        break;
                }
            }

            public void turnRight() {
                switch (direction) {
                    case NORTH:
                        direction = Direction.EAST;
                        break;
                    case EAST:
                        direction = Direction.SOUTH;
                        break;
                    case SOUTH:
                        direction = Direction.WEST;
                        break;
                    case WEST:
                        direction = Direction.NORTH;
                        break;
                }
            }

            public void takeDamage() {
                health -= 1;
            }

            public int getId() {
                return id;
            }

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return health > 0;
            }
        }

        public static class Projectile implements Moveable {
            private int ownerId;
            private int x;
            private int y;
            private Direction direction;

            private Projectile(int ownerId, int x, int y, Direction direction) {
                this.ownerId = ownerId;
                this.x = x;
                this.y = y;
                this.direction = direction;
            }

            @Override
            public int getX() {
                return x;
            }

            @Override
            public int getY() {
                return y;
            }

            @Override
            public Direction getDirection() {
                return direction;
            }

            @Override
            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }

            public int getOwnerId() {
                return ownerId;
            }
        }

        public static enum Direction {
            NORTH,
            EAST,
            SOUTH,
            WEST
        }
    }

    public static void main(String[] args) {
        new Arena();
    }
}