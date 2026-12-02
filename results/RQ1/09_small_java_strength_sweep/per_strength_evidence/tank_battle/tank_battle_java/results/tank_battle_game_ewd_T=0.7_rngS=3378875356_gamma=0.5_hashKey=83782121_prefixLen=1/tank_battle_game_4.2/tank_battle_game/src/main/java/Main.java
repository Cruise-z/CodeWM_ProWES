import java.util.*;
import java.util.stream.Collectors;

class Main {

  public static void main(String[] args) {
    // Construct a fresh Arena and exit immediately without side effects
    new Arena();
  }

  public static class Arena {
    private static final int ARENA_WIDTH = 7;
    private static final int ARENA_HEIGHT = 7;
    private static final List<int[]> OBSTACLES = List.of(
        new int[]{1, 2},
        new int[]{3, 3},
        new int[]{0, 5}
    );
    private List<Tank> tanks;
    private List<Projectile> projectiles;
    private Optional<Integer> winnerId;

    public Arena() {
      reset();
    }

    public void reset() {
      tanks = List.of(
          new Tank(1, 1, 1, 2, Direction.EAST),
          new Tank(2, 5, 1, 2, Direction.WEST)
      );
      projectiles = new ArrayList<>();
      winnerId = Optional.empty();
    }

    public void resetWithSeed(long seed) {
      // For simplicity in the deterministic fixture, seed usage is omitted as per the requirement
      reset();
    }

    public void turnLeft(int tankId) {
      Tank tank = getMutableTankOrThrow(tankId);
      switch (tank.getDirection()) {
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

    public void turnRight(int tankId) {
      Tank tank = getMutableTankOrThrow(tankId);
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

    public void moveForward(int tankId) {
      Tank tank = getMutableTankOrThrow(tankId);
      int newX = tank.getX(), newY = tank.getY();
      switch (tank.getDirection()) {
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
        tank.setX(newX);
        tank.setY(newY);
      }
    }

    public void fire(int tankId) {
      Tank tank = getMutableTankOrThrow(tankId);
      int projX = tank.getX(), projY = tank.getY();
      switch (tank.getDirection()) {
        case NORTH:
          projY--;
          break;
        case EAST:
          projX++;
          break;
        case SOUTH:
          projY++;
          break;
        case WEST:
          projX--;
          break;
      }
      if (isValidPosition(projX, projY) && !isObstacle(projX, projY)) {
        projectiles.add(new Projectile(tank.getId(), projX, projY, tank.getDirection()));
      }
    }

    public void tick() {
      Iterator<Projectile> projectileIterator = projectiles.iterator();
      while (projectileIterator.hasNext()) {
        Projectile projectile = projectileIterator.next();
        int projX = projectile.getX(), projY = projectile.getY();
        switch (projectile.getDirection()) {
          case NORTH:
            projY--;
            break;
          case EAST:
            projX++;
            break;
          case SOUTH:
            projY++;
            break;
          case WEST:
            projX--;
            break;
        }
        if (isValidPosition(projX, projY)) {
          if (isObstacle(projX, projY)) {
            projectileIterator.remove();
            continue;
          }
          Optional<Tank> hitTank = tanks.stream()
              .filter(t -> t.getX() == projX && t.getY() == projY)
              .findFirst();
          if (hitTank.isPresent()) {
            Tank tank = hitTank.get();
            tank.setHealth(tank.getHealth() - 1);
            if (tank.getHealth() <= 0) {
              tanks.remove(tank);
            }
            projectileIterator.remove();
            if (tanks.size() == 1) {
              winnerId = tanks.get(0).getId();
            }
            continue;
          }
          projectile.setX(projX);
          projectile.setY(projY);
        } else {
          projectileIterator.remove();
        }
      }
    }

    public List<Tank> getTanks() {
      return Collections.unmodifiableList(new ArrayList<>(tanks));
    }

    public Tank getTank(int tankId) {
      return getMutableTankOrThrow(tankId);
    }

    public List<Projectile> getProjectiles() {
      return Collections.unmodifiableList(new ArrayList<>(projectiles));
    }

    public int getWinnerId() {
      return winnerId.orElse(-1);
    }

    public boolean isObstacle(int x, int y) {
      for (int[] obstacle : OBSTACLES) {
        if (obstacle[0] == x && obstacle[1] == y) {
          return true;
        }
      }
      return false;
    }

    private boolean isValidPosition(int x, int y) {
      return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
    }

    private Tank getMutableTankOrThrow(int tankId) {
      return tanks.stream()
          .filter(t -> t.getId() == tankId)
          .findFirst()
          .orElseThrow(() -> new IllegalArgumentException("Tank with ID " + tankId + " does not exist."));
    }
  }

  public static class Tank {
    private final int id;
    private final Direction initDir;
    private final int initHealth;
    private final List<int[]> moveDirs;
    private int health;
    private boolean alive;

    private int x;
    private int y;
    private Direction dir;

    public Tank(int id, int startX, int startY, int health, Direction initDir) {
      this.id = id;
      this.initDir = initDir;
      this.initHealth = health;
      this.x = startX;
      this.y = startY;
      this.dir = initDir;
      this.health = health;
      this.alive = true;
      this.moveDirs = List.of(
          new int[]{-1, 0},  // NORTH
          new int[]{1, 0},  // EAST
          new int[]{1, 0},  // SOUTH
          new int[]{-1, 0}   // WEST
      );
    }

    public int getId() {
      return this.id;
    }

    public int getX() {
      return this.x;
    }

    public int getY() {
      return this.y;
    }

    public Direction getDirection() {
      return this.dir;
    }

    public int getHealth() {
      return this.health;
    }

    public boolean isAlive() {
      return this.alive;
    }

    public void setX(int x) {
      this.x = x;
    }

    public void setY(int y) {
      this.y = y;
    }

    public void setHealth(int health) {
      this.health = health;
      this.alive = (this.health > 0);
    }

    public void setDirection(Direction direction) {
      this.dir = direction;
    }
  }

  public static class Projectile {
    private final int ownerId;

    private final List<int[]> moveDirs;
    private final Direction initDir;
    private final List<ProjectileState> states;

    private final int initX, initY;

    private int currIndex;
    private boolean destroyed;

    private static class ProjectileState {
      private final int currIndex;
      private final Direction currDir;
      private final boolean destroyed;

      ProjectileState(int currIndex, Direction currDir, boolean destroyed) {
        this.currIndex = currIndex;
        this.currDir = currDir;
        this.destroyed = destroyed;
      }
    }

    public Projectile(int ownerId, int startX, int startY, Direction initDir) {
      this.ownerId = ownerId;

      this.initDir = initDir;
      this.initX = startX;
      this.initY = startY;

      this.moveDirs = List.of(
          new int[]{-1, 0},  // NORTH
          new int[]{1, 0},  // EAST
          new int[]{1, 0},  // SOUTH
          new int[]{-1, 0}   // WEST
      );

      this.currIndex = initDir.ordinal();
      this.destroyed = false;
    }

    public int getOwnerId() {
      return this.ownerId;
    }

    public int getX() {
      switch (this.currIndex) {
        case 0: // NORTH
        case 1: // EAST
        case 2: // SOUTH
        case 3: // WEST
        default:
          int[] moveDir = this.moveDirs.get(this.currIndex);
          return this.initX + moveDir[0];
      }
    }

    public int getY() {
      switch (this.currIndex) {
        case 0: // NORTH
        case 1: // EAST
        case 2: // SOUTH
        case 3: // WEST
        default:
          int[] moveDir = this.moveDirs.get(this.currIndex);
          return this.initY + moveDir[1];
      }
    }

    public Direction getDirection() {
      switch (this.currIndex) {
        case 0: // NORTH
        case 1: // EAST
        case 2: // SOUTH
        case 3: // WEST
        default:
          return this.initDir;
      }
    }

    public int getInitX() {
      return this.initX;
    }

    public int getInitY() {
      return this.initY;
    }

    protected void setState(int currIndex, boolean destroyed) {
      this.currIndex = currIndex;
      this.destroyed = destroyed;
    }

    protected void destroy() {
      this.destroyed = true;
    }
  }

  public enum Direction {
    NORTH, EAST, SOUTH, WEST
  }
}