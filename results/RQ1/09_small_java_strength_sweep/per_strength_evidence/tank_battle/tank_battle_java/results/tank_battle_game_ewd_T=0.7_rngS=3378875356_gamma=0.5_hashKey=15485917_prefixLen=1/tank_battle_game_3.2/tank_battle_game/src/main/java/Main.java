import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final Map<Integer, Tank> tanksById;
        private static final List<Tank> tanks;
        private static final List<Projectile> projectiles;
        private int winnerId;
        private long seed;

        static {
            tanksById = new EnumMap<>(Integer.class);
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();

            // Initialize default tanks
            tanks.add(new Tank(1, 1, 1, Direction.EAST));
            tanks.add(new Tank(2, 5, 1, Direction.WEST));

            // Assign tanks to map
            tanksById.put(1, tanks.get(0));
            tanksById.put(2, tanks.get(1));

            // Initialize default obstacles
            obstacles = Map.of(
                new Point(1, 2), true,
                new Point(3, 3), true,
                new Point(0, 5), true
            );

            // Initialize default states
            winnerId = -1;
            seed = 0;
        }

        private static final Map<Point, Boolean> obstacles;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks.get(0).reset(1, 1, Direction.EAST);
            tanks.get(1).reset(5, 1, Direction.WEST);

            winnerId = -1;
            projectiles.clear();
        }

        public void resetWithSeed(long seed) {
            reset();
            this.seed = seed;
        }

        public void turnLeft(int tankId) {
            tanksById.get(tankId).turnLeft();
        }

        public void turnRight(int tankId) {
            tanksById.get(tankId).turnRight();
        }

        public void moveForward(int tankId) {
            Tank tank = tanksById.get(tankId);
            int newX = tank.getX();
            int newY = tank.getY();

            switch (tank.getDirection()) {
                case NORTH -> newY -= 1;
                case EAST -> newX += 1;
                case SOUTH -> newY += 1;
                case WEST -> newX -= 1;
            }

            if (!isWithinBounds(newX, newY) || isObstacle(newX, newY)) {
                return;
            }

            tank.setX(newX);
            tank.setY(newY);
        }

        public void fire(int tankId) {
            Tank tank = tanksById.get(tankId);
            Direction direction = tank.getDirection();
            int startX = tank.getX();
            int startY = tank.getY();

            switch (direction) {
                case NORTH -> startY -= 1;
                case EAST -> startX += 1;
                case SOUTH -> startY += 1;
                case WEST -> startX -= 1;
            }

            if (!isWithinBounds(startX, startY) || isObstacle(startX, startY)) {
                return;
            }

            projectiles.add(new Projectile(tank.getId(), startX, startY, direction));
        }

        public void tick() {
            List<Projectiles> toRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int newX = projectile.getX();
                int newY = projectile.getY();

                switch (projectile.getDirection()) {
                    case NORTH -> newY -= 1;
                    case EAST -> newX += 1;
                    case SOUTH -> newY += 1;
                    case WEST -> newX -= 1;
                }

                if (!isWithinBounds(newX, newY) || isObstacle(newX, newY)) {
                    toRemove.add(projectile);
                    continue;
                }

                projectile.setX(newX);
                projectile.setY(newY);

                Tank hitTank = getTankAt(newX, newY);
                if (hitTank != null) {
                    hitTank.takeDamage(1);
                    if (!hitTank.isAlive()) {
                        winnerId = (hitTank.getId() == 1) ? 2 : 1;
                    }
                    toRemove.add(projectile);
                }
            }

            projectiles.removeAll(toRemove);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return tanksById.get(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return obstacles.getOrDefault(new Point(x, y), false);
        }

        private boolean isWithinBounds(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private Tank getTankAt(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y) {
                    return tank;
                }
            }
            return null;
        }

        private static class Point {
            private final int x;
            private final int y;

            private Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (!(o instanceof Point point)) return false;
                return x == point.x && y == point.y;
            }

            @Override
            public int hashCode() {
                int result = Integer.hashCode(x);
                result = 31 * result + Integer.hashCode(y);
                return result;
            }
        }
    }

    public static class Tank {
        private int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;

        public Tank(int id, int x, int y, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = 2;
        }

        public void reset(int x, int y, Direction direction) {
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = 2;
        }

        public void turnLeft() {
            switch (direction) {
                case NORTH -> direction = Direction.WEST;
                case EAST -> direction = Direction.NORTH;
                case SOUTH -> direction = Direction.EAST;
                case WEST -> direction = Direction.SOUTH;
            }
        }

        public void turnRight() {
            switch (direction) {
                case NORTH -> direction = Direction.EAST;
                case EAST -> direction = Direction.SOUTH;
                case SOUTH -> direction = Direction.WEST;
                case WEST -> direction = Direction.NORTH;
            }
        }

        public void takeDamage(int damage) {
            health -= damage;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return x;
        }

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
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

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }

    public static void main(String[] args) {
        new Arena();
    }
}