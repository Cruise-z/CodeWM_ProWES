import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // Constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final Map<Integer, Point> OBSTACLE_MAP = Map.of(
            1, new Point(1, 2),
            2, new Point(3, 3),
            3, new Point(0, 5)
        );
        
        private int winnerId;
        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private final Map<Integer, Tank> tankMap;

        public Arena() {
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            this.tankMap = new EnumMap<>(Integer.class);
            reset();
        }

        public void reset() {
            winnerId = -1;
            tanks.clear();
            projectiles.clear();

            // Initialize two tanks
            tanks.add(new Tank(1, new Point(1, 1), Direction.EAST, 2));
            tanks.add(new Tank(2, new Point(5, 1), Direction.WEST, 2));

            // Initialize map
            tanks.forEach(tank -> tankMap.put(tank.getId(), tank));
        }

        public void resetWithSeed(long seed) {
            // This method currently behaves the same as reset() since we don't use randomness.
            // Seed storage can be used for future enhancements.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.WEST;
                    case EAST -> Direction.NORTH;
                    case SOUTH -> Direction.EAST;
                    case WEST -> Direction.SOUTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.EAST;
                    case EAST -> Direction.SOUTH;
                    case SOUTH -> Direction.WEST;
                    case WEST -> Direction.NORTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                Point newPosition = calculateNextPosition(tank);
                if (!isObstacle(newPosition.x, newPosition.y)) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                Point projectilePosition = calculateNextPosition(tank);
                if (!isObstacle(projectilePosition.x, projectilePosition.y)) {
                    projectiles.add(new Projectile(tank.getId(), projectilePosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = calculateNextPosition(projectile);
                if (!isWithinBounds(newPosition.x, newPosition.y) || isObstacle(newPosition.x, newPosition.y)) {
                    toRemove.add(projectile);
                } else {
                    projectile.setPosition(newPosition);
                    for (Tank tank : tanks) {
                        if (tank.getId() != projectile.getOwnerId() && tank.getPosition().equals(newPosition)) {
                            tank.takeDamage();
                            if (!tank.isAlive()) {
                                tankMap.remove(tank.getId());
                                winnerId = tank.getId() == 1 ? 2 : 1;
                            }
                            toRemove.add(projectile);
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
            return tankMap.getOrDefault(tankId, null);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLE_MAP.containsValue(new Point(x, y));
        }

        private Point calculateNextPosition(Entity entity) {
            Direction direction = entity.getDirection();
            int dx = 0, dy = 0;
            switch (direction) {
                case NORTH -> dy = -1;
                case EAST -> dx = 1;
                case SOUTH -> dy = 1;
                case WEST -> dx = -1;
            }
            return new Point(entity.getX() + dx, entity.getY() + dy);
        }

        private boolean isWithinBounds(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private abstract static class Entity {
            protected final int id;
            protected final Point position;
            protected final Direction direction;

            public Entity(int id, Point position, Direction direction) {
                this.id = id;
                this.position = position;
                this.direction = direction;
            }

            public int getId() {
                return id;
            }

            public int getX() {
                return position.x;
            }

            public int getY() {
                return position.y;
            }

            public Direction getDirection() {
                return direction;
            }

            public Point getPosition() {
                return position;
            }

            public void setDirection(Direction direction) {
                // This method can be overridden if needed for future enhancements.
            }

            public void setPosition(Point position) {
                // This method can be overridden if needed for future enhancements.
            }
        }

        public static class Point {
            public final int x;
            public final int y;

            public Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;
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

        public static class Tank extends Entity {
            private int health;
            private boolean alive;

            public Tank(int id, Point position, Direction direction, int health) {
                super(id, position, direction);
                this.health = health;
                this.alive = health > 0;
            }

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return alive;
            }

            public void takeDamage() {
                health -= 1;
                alive = health > 0;
            }

            @Override
            public void setDirection(Direction direction) {
                super.setPosition(new Point(this.position.x, this.position.y));
            }

            @Override
            public void setPosition(Point position) {
                super.setPosition(position);
            }
        }

        public static class Projectile extends Entity {
            public Projectile(int ownerId, Point position, Direction direction) {
                super(ownerId, position, direction);
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}