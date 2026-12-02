
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    // A01 | Main | public static void main(String[] args) | Entry point
    public static void main(String[] args) {}

    // A15 | Main.Direction | public enum Direction { NORTH, EAST, SOUTH, WEST }
    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
    }

    // A03 - A14 | Main.Arena | ... Various Arena methods and attributes
    public static class Arena {

        public static final int ARENA_WIDTH = 7;
        public static final int ARENA_HEIGHT = 7;

        public static final Set<List<Integer>> OBSTACLES = Set.of(
            List.of(1, 2), List.of(3, 3), List.of(0, 5)
        );

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private Integer winnerId;
        private EnumMap<Direction, int[]> directionVectors;

        public Arena() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, Direction.WEST, 2));
            projectiles = new ArrayList<>();
            winnerId = -1;

            directionVectors = new EnumMap<>(Direction.class);
            directionVectors.put(Direction.NORTH, new int[]{0, -1});
            directionVectors.put(Direction.EAST, new int[]{1, 0});
            directionVectors.put(Direction.SOUTH, new int[]{0, 1});
            directionVectors.put(Direction.WEST, new int[]{-1, 0});
        }

        // A03
        public void reset() {
            tanks.clear();
            tanks.add(new Tank(1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, Direction.WEST, 2));
            projectiles.clear();
            winnerId = -1;
        }

        // A04 | Not used as per task, kept for future reference
        public void resetWithSeed(long seed) {}

        // A05
        public void turnLeft(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            Direction currentDir = tank.getDirection();
            if (currentDir == Direction.NORTH) tank.setDirection(Direction.WEST);
            else tank.setDirection(currentDir.ordinal() - 1 >= 0 ? Direction.values()[currentDir.ordinal() - 1] : Direction.WEST);
        }

        // A06
        public void turnRight(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            Direction currentDir = tank.getDirection();
            if (currentDir == Direction.WEST) tank.setDirection(Direction.NORTH);
            else tank.setDirection(currentDir.ordinal() + 1 < Direction.values().length ? Direction.values()[currentDir.ordinal() + 1] : Direction.NORTH);
        }

        // A07
        public void moveForward(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            Direction dir = tank.getDirection();
            int[] vector = directionVectors.get(dir);
            int newX = tank.getX() + vector[0];
            int newY = tank.getY() + vector[1];

            if (isValidCoordinate(newX, newY) && !isObstacle(newX, newY)) {
                tank.setX(newX);
                tank.setY(newY);
            }
        }

        // A08
        public void fire(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            Direction dir = tank.getDirection();
            int startX = tank.getX();
            int startY = tank.getY();
            int[] vector = directionVectors.get(dir);
            int endX = startX + vector[0];
            int endY = startY + vector[1];

            if (isValidCoordinate(endX, endY) && !isObstacle(endX, endY))
                projectiles.add(new Projectile(endX, endY, tank.getId(), dir));
        }

        // A09
        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                Direction dir = projectile.getDirection();
                int vector[] = directionVectors.get(dir);
                projectile.setX(projectile.getX() + vector[0]);
                projectile.setY(projectile.getY() + vector[1]);

                if (!isValidCoordinate(projectile.getX(), projectile.getY()) || isObstacle(projectile.getX(), projectile.getY()))
                    projectiles.remove(projectile);

                for (Tank tank : tanks) {
                    if (tank.getId() != projectile.getOwnerId() && tank.getX() == projectile.getX() && tank.getY() == projectile.getY()) {
                        projectiles.remove(projectile);
                        tank.setHealth(tank.getHealth() - 1);
                        if (tank.getHealth() <= 0) tank.setAlive(false);
                    }
                }
            }

            tanks.removeIf(tank -> !tank.isAlive());
            if (tanks.size() == 1) winnerId = tanks.get(0).getId();
        }

        // A10
        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanks));
        }

        // A11
        public Tank getTank(int tankId) {
            for (Tank tank : tanks) if (tank.getId() == tankId) return tank;
            throw new IllegalArgumentException("Tank not found");
        }

        // A12
        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
        }

        // A13
        public int getWinnerId() {
            return winnerId;
        }

        // A14
        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(List.of(x, y));
        }

        // Helper function
        private Tank getTankOrThrow(int tankId) {
            for (Tank tank : tanks) if (tank.getId() == tankId) return tank;
            throw new IllegalArgumentException("Tank not found");
        }

        // Helper function
        private boolean isValidCoordinate(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }
    }

    // A16 - A20, A22 | Main.Tank | ... Various Tank methods and attributes
    public static class Tank {
        private int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;
        private boolean alive;

        public Tank(int id, int x, Direction direction, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
            this.alive = true;
        }

        // A16
        public int getId() {
            return id;
        }

        // A17
        public int getX() {
            return x;
        }

        // A18
        public int getY() {
            return y;
        }

        // A19
        public Direction getDirection() {
            return direction;
        }

        // A20
        public int getHealth() {
            return health;
        }

        // A21
        public boolean isAlive() {
            return alive;
        }

        // Helper functions (not part of public API contract)
        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }

        public void setDirection(Direction dir) {
            direction = dir;
        }

        public void setHealth(int h) {
            health = h;
            if (health <= 0) alive = false;
        }

        public void setAlive(boolean a) {
            alive = a;
            if (!a) health = 0;
        }
    }

    // A22 - A25 | Main.Projectile | ... Various Projectile methods and attributes
    public static class Projectile {
        private int ownerId;
        private int x;
        private int y;
        private Direction direction;

        public Projectile(int x, int y, int ownerId, Direction dir) {
            this.x = x;
            this.y = y;
            this.ownerId = ownerId;
            this.direction = dir;
        }

        // A22
        public int getOwnerId() {
            return ownerId;
        }

        // A23
        public int getX() {
            return x;
        }

        // A24
        public int getY() {
            return y;
        }

        // A25
        public Direction getDirection() {
            return direction;
        }

        // Helper functions (not part of public API contract)
        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }
    }
}