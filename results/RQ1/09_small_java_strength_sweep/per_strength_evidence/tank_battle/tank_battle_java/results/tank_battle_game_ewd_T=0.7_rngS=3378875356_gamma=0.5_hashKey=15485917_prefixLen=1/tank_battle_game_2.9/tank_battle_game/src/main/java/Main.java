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
            if (!isWithinBounds(newPosition) || isObstacle(newPosition.x, newPosition.y)) {
                return;
            }
            tank.setPosition(newPosition.x, newPosition.y);
        }

        public void fire(int tankId) {
            Tank tank = findTank(tankId);
            Point projectilePosition = calculateNewPosition(tank);
            if (!isWithinBounds(projectilePosition) || isObstacle(projectilePosition.x, projectilePosition.y)) {
                return;
            }
            projectiles.add(new Projectile(tank.getId(), projectilePosition.x, projectilePosition.y, tank.getDirection()));
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = calculateNewPosition(projectile);
                if (!isWithinBounds(newPosition) || isObstacle(newPosition.x, newPosition.y)) {
                    toRemove.add(projectile);
                    continue;
                }
                Tank hitTank = findTankAt(newPosition);
                if (hitTank != null) {
                    hitTank.takeDamage();
                    if (!hitTank.isAlive()) {
                        winnerId = (hitTank.getId() == 1) ? 2 : 1;
                    }
                    toRemove.add(projectile);
                } else {
                    projectile.setPosition(newPosition.x, newPosition.y);
                }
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
            throw new IllegalArgumentException("Tank with id " + tankId + " not found");
        }

        private Tank findTankAt(Point position) {
            for (Tank tank : tanks) {
                if (tank.getX() == position.x && tank.getY() == position.y) {
                    return tank;
                }
            }
            return null;
        }

        private Point calculateNewPosition(Movable movable) {
            switch (movable.getDirection()) {
                case NORTH:
                    return new Point(movable.getX(), movable.getY() - 1);
                case EAST:
                    return new Point(movable.getX() + 1, movable.getY());
                case SOUTH:
                    return new Point(movable.getX(), movable.getY() + 1);
                case WEST:
                    return new Point(movable.getX() - 1, movable.getY());
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean isWithinBounds(Point point) {
            return point.x >= 0 && point.x < WIDTH && point.y >= 0 && point.y < HEIGHT;
        }

        private static class Point {
            private int x;
            private int y;

            private Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (!(o instanceof Point)) return false;
                Point point = (Point) o;
                return x == point.x && y == point.y;
            }

            @Override
            public int hashCode() {
                int result = Integer.hashCode(x);
                result = 31 * result + Integer.hashCode(y);
                return result;
            }
        }

        private interface Movable {
            int getX();
            int getY();
            Direction getDirection();
        }

        private static class Tank implements Movable {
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

            private void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }

            private void turnLeft() {
                switch (direction) {
                    case NORTH -> direction = Direction.WEST;
                    case EAST -> direction = Direction.NORTH;
                    case SOUTH -> direction = Direction.EAST;
                    case WEST -> direction = Direction.SOUTH;
                }
            }

            private void turnRight() {
                switch (direction) {
                    case NORTH -> direction = Direction.EAST;
                    case EAST -> direction = Direction.SOUTH;
                    case SOUTH -> direction = Direction.WEST;
                    case WEST -> direction = Direction.NORTH;
                }
            }

            private void takeDamage() {
                health--;
            }

            @Override
            public int getId() {
                return id;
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

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return health > 0;
            }
        }

        private static class Projectile implements Movable {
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

            private void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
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

            public int getOwnerId() {
                return ownerId;
            }
        }

        public enum Direction {
            NORTH,
            EAST,
            SOUTH,
            WEST
        }
    }

    public static void main(String[] args) {
        // Constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }
}