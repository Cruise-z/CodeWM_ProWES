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
        private Set<Point> obstacles;
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            obstacles = EnumSet.noneOf(Point.class);
            obstacles.add(Point.at(1, 2));
            obstacles.add(Point.at(3, 3));
            obstacles.add(Point.at(0, 5));

            tanks = new ArrayList<>();
            tanks.add(new Tank(1, Point.at(1, 1), Direction.EAST));
            tanks.add(new Tank(2, Point.at(5, 1), Direction.WEST));

            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // Seed-based initialization can be added here in the future if needed.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                tank.turnLeft();
            }
        }

        public void turnRight(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                tank.turnRight();
            }
        }

        public void moveForward(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null && canMoveTo(tank.getX(), tank.getY(), tank.nextPointInDirection())) {
                tank.moveForward();
            }
        }

        public void fire(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Point target = tank.nextPointInDirection();
                if (!isObstacle(target.x(), target.y())) {
                    projectiles.add(new Projectile(tank.getId(), target, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point next = projectile.nextPointInDirection();
                if (!isInBounds(next.x(), next.y()) || isObstacle(next.x(), next.y())) {
                    continue;
                }

                Tank hitTank = findTankByPosition(next);
                if (hitTank != null) {
                    hitTank.takeDamage();
                    if (!hitTank.isAlive()) {
                        winnerId = tankIdOpponent(hitTank.getId());
                    }
                } else {
                    newProjectiles.add(new Projectile(projectile.getOwnerId(), next, projectile.getDirection()));
                }
            }
            projectiles = newProjectiles;
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                return tank;
            }
            throw new IllegalArgumentException("Tank with id " + tankId + " not found");
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return obstacles.contains(Point.at(x, y));
        }

        private boolean isInBounds(int x, int y) {
            return x >= 0 && y >= 0 && x < WIDTH && y < HEIGHT;
        }

        private boolean canMoveTo(int currentX, int currentY, Point targetPoint) {
            return isInBounds(targetPoint.x(), targetPoint.y()) && !isObstacle(targetPoint.x(), targetPoint.y());
        }

        private Tank findTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Tank findTankByPosition(Point point) {
            for (Tank tank : tanks) {
                if (tank.getX() == point.x() && tank.getY() == point.y()) {
                    return tank;
                }
            }
            return null;
        }

        private int tankIdOpponent(int tankId) {
            if (tankId == 1) {
                return 2;
            }
            if (tankId == 2) {
                return 1;
            }
            throw new IllegalArgumentException("Invalid tank ID");
        }

        record Point(int x, int y) {
            private static Point at(int x, int y) {
                return new Point(x, y);
            }
        }

        static class Tank {
            private int id;
            private Point position;
            private Direction direction;
            private int health;

            private Tank(int id, Point position, Direction direction) {
                this.id = id;
                this.position = position;
                this.direction = direction;
                this.health = 2;
            }

            private void turnLeft() {
                switch (direction) {
                    case NORTH -> direction = Direction.WEST;
                    case WEST -> direction = Direction.SOUTH;
                    case SOUTH -> direction = Direction.EAST;
                    case EAST -> direction = Direction.NORTH;
                }
            }

            private void turnRight() {
                switch (direction) {
                    case NORTH -> direction = Direction.EAST;
                    case WEST -> direction = Direction.NORTH;
                    case SOUTH -> direction = Direction.WEST;
                    case EAST -> direction = Direction.SOUTH;
                }
            }

            private void moveForward() {
                Point target = nextPointInDirection();
                if (!isInBounds(target)) {
                    return;
                }
                position = target;
            }

            private void takeDamage() {
                health -= 1;
            }

            private Point nextPointInDirection() {
                switch (direction) {
                    case NORTH -> {
                        return Arena.Point.at(position.x(), position.y() - 1);
                    }
                    case WEST -> {
                        return Arena.Point.at(position.x() - 1, position.y());
                    }
                    case SOUTH -> {
                        return Arena.Point.at(position.x(), position.y() + 1);
                    }
                    case EAST -> {
                        return Arena.Point.at(position.x() + 1, position.y());
                    }
                    default -> throw new IllegalStateException("Unknown direction");
                }
            }

            private boolean isInBounds(Point point) {
                return Arena.this.isInBounds(point.x(), point.y());
            }

            private int getId() {
                return id;
            }

            private int getX() {
                return position.x();
            }

            private int getY() {
                return position.y();
            }

            private Direction getDirection() {
                return direction;
            }

            private int getHealth() {
                return health;
            }

            private boolean isAlive() {
                return health > 0;
            }
        }

        static class Projectile {
            private int ownerId;
            private Point position;
            private Direction direction;

            private Projectile(int ownerId, Point position, Direction direction) {
                this.ownerId = ownerId;
                this.position = position;
                this.direction = direction;
            }

            private Point nextPointInDirection() {
                switch (direction) {
                    case NORTH -> {
                        return Arena.Point.at(position.x(), position.y() - 1);
                    }
                    case WEST -> {
                        return Arena.Point.at(position.x() - 1, position.y());
                    }
                    case SOUTH -> {
                        return Arena.Point.at(position.x(), position.y() + 1);
                    }
                    case EAST -> {
                        return Arena.Point.at(position.x() + 1, position.y());
                    }
                    default -> throw new IllegalStateException("Unknown direction");
                }
            }

            private int getOwnerId() {
                return ownerId;
            }

            private int getX() {
                return position.x();
            }

            private int getY() {
                return position.y();
            }

            private Direction getDirection() {
                return direction;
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
        new Arena();
    }
}