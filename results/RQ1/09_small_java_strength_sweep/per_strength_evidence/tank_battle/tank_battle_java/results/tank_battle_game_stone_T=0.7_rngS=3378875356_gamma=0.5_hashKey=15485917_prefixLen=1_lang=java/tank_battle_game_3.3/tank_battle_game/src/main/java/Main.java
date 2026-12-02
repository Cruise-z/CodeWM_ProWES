import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Constructs a new Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Point> OBSTACLES = EnumSet.of(
                new Point(1, 2),
                new Point(3, 3),
                new Point(0, 5)
        );
        private static final int TANK_INITIAL_HEALTH = 2;

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, new Point(1, 1), Direction.EAST, TANK_INITIAL_HEALTH));
            tanks.add(new Tank(2, new Point(5, 1), Direction.WEST, TANK_INITIAL_HEALTH));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            // Seed storage is not used in this simplified implementation.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
                    case NORTH:
                        tank.setDirection(Direction.WEST);
                        break;
                    case WEST:
                        tank.setDirection(Direction.SOUTH);
                        break;
                    case SOUTH:
                        tank.setDirection(Direction.EAST);
                        break;
                    case EAST:
                        tank.setDirection(Direction.NORTH);
                        break;
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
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
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point newPosition = getNextPosition(tank);
                if (!isObstacle(newPosition.x, newPosition.y) && isValidPosition(newPosition)) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point projectilePosition = getNextPosition(tank);
                if (!isObstacle(projectilePosition.x, projectilePosition.y) && isValidPosition(projectilePosition)) {
                    projectiles.add(new Projectile(tank.getId(), projectilePosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                Point nextPosition = getNextPosition(projectile);
                if (isObstacle(nextPosition.x, nextPosition.y) || !isValidPosition(nextPosition)) {
                    projectiles.remove(projectile);
                } else {
                    projectile.setPosition(nextPosition);
                    for (Tank tank : tanks) {
                        if (tank.getId() != projectile.getOwnerId() && tank.getPosition().equals(nextPosition)) {
                            projectiles.remove(projectile);
                            tank.takeDamage(1);
                            if (!tank.isAlive()) {
                                winnerId = getOtherTank(tank.getId()).getId();
                                tanks.remove(tank);
                            }
                            break;
                        }
                    }
                }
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

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Point(x, y));
        }

        private Point getNextPosition(MovableEntity entity) {
            switch (entity.getDirection()) {
                case NORTH:
                    return new Point(entity.getX(), entity.getY() - 1);
                case SOUTH:
                    return new Point(entity.getX(), entity.getY() + 1);
                case EAST:
                    return new Point(entity.getX() + 1, entity.getY());
                case WEST:
                    return new Point(entity.getX() - 1, entity.getY());
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean isValidPosition(Point point) {
            return point.x >= 0 && point.x < ARENA_WIDTH && point.y >= 0 && point.y < ARENA_HEIGHT;
        }

        private Tank getOtherTank(int currentTankId) {
            for (Tank tank : tanks) {
                if (tank.getId() != currentTankId) {
                    return tank;
                }
            }
            return null;
        }

        private static class Point {
            private final int x;
            private final int y;

            Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            int getX() {
                return x;
            }

            int getY() {
                return y;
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
                return 31 * x + y;
            }
        }

        private interface MovableEntity {
            int getX();
            int getY();
            Direction getDirection();
            void setPosition(Point position);
        }

        public static class Tank implements MovableEntity {
            private final int id;
            private Point position;
            private Direction direction;
            private int health;

            Tank(int id, Point position, Direction direction, int health) {
                this.id = id;
                this.position = position;
                this.direction = direction;
                this.health = health;
            }

            public int getId() {
                return id;
            }

            @Override
            public int getX() {
                return position.getX();
            }

            @Override
            public int getY() {
                return position.getY();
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

            void setDirection(Direction direction) {
                this.direction = direction;
            }

            void setPosition(Point position) {
                this.position = position;
            }

            void takeDamage(int damage) {
                this.health -= damage;
            }
        }

        public static class Projectile implements MovableEntity {
            private final int ownerId;
            private Point position;
            private final Direction direction;

            Projectile(int ownerId, Point position, Direction direction) {
                this.ownerId = ownerId;
                this.position = position;
                this.direction = direction;
            }

            public int getOwnerId() {
                return ownerId;
            }

            @Override
            public int getX() {
                return position.getX();
            }

            @Override
            public int getY() {
                return position.getY();
            }

            @Override
            public Direction getDirection() {
                return direction;
            }

            void setPosition(Point position) {
                this.position = position;
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}