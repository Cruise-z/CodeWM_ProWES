import java.util.Deque;
import java.util.LinkedList;
import java.awt.Point;

class Main {

  public static class SnakeGame {
    private final int width;
    private final int height;
    private final Deque<Main.Point> body = new LinkedList<>();
    private Direction direction = Direction.RIGHT;
    private Point food;
    private int score = 0;
    private boolean gameOver = false;
    private static final int DEFAULT_INITIAL_BODY_LENGTH = 2;

    public SnakeGame(int width, int height) {
      this.width = width;
      this.height = height;
      init();
    }

    private void init() {
      direction = Direction.RIGHT;
      score = 0;
      gameOver = false;
      body.clear();
      int startX = width / 2;
      int startY = height / 2;
      for (int i = DEFAULT_INITIAL_BODY_LENGTH - 1; i >= 0; i--) {
        body.add(new Main.Point(startX - i, startY));
      }
      this.food = null;
    }

    public void reset() {
      init();
    }

    public Main.Point getHeadPosition() {
      return !body.isEmpty() ? body.peek() : null;
    }

    public int getScore() {
      return score;
    }

    public boolean isGameOver() {
      return gameOver;
    }

    public void changeDirection(Direction direction) {
      switch (this.direction) {
        case UP:
          if (direction != Direction.DOWN)
            this.direction = direction;
          break;
        case DOWN:
          if (direction != Direction.UP)
            this.direction = direction;
          break;
        case LEFT:
          if (direction != Direction.RIGHT)
            this.direction = direction;
          break;
        case RIGHT:
          if (direction != Direction.LEFT)
            this.direction = direction;
          break;
      }
    }

    public void move() {
      if (gameOver) return;

      Point headPosition = getHeadPosition();

      Point newHeadPosition = switch (this.direction) {
        case UP    -> new Main.Point(headPosition.x, headPosition.y - 1);
        case DOWN  -> new Main.Point(headPosition.x, headPosition.y + 1);
        case LEFT  -> new Main.Point(headPosition.x - 1, headPosition.y);
        case RIGHT -> new Main.Point(headPosition.x + 1, headPosition.y);
      };

      if (isWallCollision(newHeadPosition) || isSelfCollision(newHeadPosition)) {
        gameOver = true;
        return;
      } else {
        body.addFirst(newHeadPosition);

        if (newHeadPosition.x == food.x && newHeadPosition.y == food.y) {
          // consume food, increase score, don't drop tail
          ++score;
          this.food = null;  // clear the food after consumption
        } else {
          // remove the tail
          body.pollLast();
        }
      }
    }

    private boolean isSelfCollision(Point pointToMove) {
      for (Main.Point pointInBody : body) {
        if (pointInBody.equals(pointToMove)) {
          return true;
        }
      }
      return false;
    }

    private boolean isWallCollision(Point pointToMove) {
      return pointToMove.x >= width  ||
             pointToMove.x < 0       ||
             pointToMove.y >= height ||
             pointToMove.y < 0;
    }


    public int getSnakeLength() {
      return body.size();
    }


    public void setFoodPosition(int x, int y) {
      Point newFoodPos = new Main.Point(x, y);

      for (Main.Point pointInBody : body) {
        if (newFoodPos.equals(pointInBody))
          throw new IllegalArgumentException("Invalid food position");
      }
      this.food = newFoodPos;
    }


  }


  public enum Direction {
    UP,DOWN,LEFT,RIGHT;

    public char toChar () {
      switch(this) {
        case UP    ->   { return 'U'; }
        case DOWN  ->   { return 'D'; }
        case LEFT  ->   { return 'L'; }
        case RIGHT ->   { return 'R'; }
      }
      throw new IllegalArgumentException("Invalid Direction "+this);
    }


  }


  public static class Point {
    public final int x;
    public final int y;
    public Point(int x,int y){
        if (x< 0|| x > Integer.MAX_VALUE) {
           throw new IllegalArgumentException("Invalid coordinate x:" + x);
       }

        if (y < 0||  y > Integer.MAX_VALUE) {
           throw new IllegalArgumentException("Invalid coordinate y :" + y);
       }

      this.x =x; this.y=y; }

      @Override
    public int hashCode () {

      long h=17 + x;
       long h2 = (h <<6 )+~h+x+y*y;
       long h_final = (h *31 )+ y;
       //long hashValue=31 * x + y;
       //long hashValue= Objects.hash(x,y); // alternative
        return (int)(31 * h_final ^ h_final) ;
    }


     @Override
     public boolean equals ( Object o ) {
         return (this==o)|| o !=null && this.getClass()==o.getClass()
                                &&
                               (this.hashCode() ==
                                ((Main.Point)o).hashCode());
      /* alternative
        return (this==o)|| o !=null && this.getClass()==o.getClass()
                                &&
                               (this.hashCode() ==
                                ((Main.Point)o).hashCode());*/
    }


     @Override
     public  String toString () {

       StringBuilder sb=
               new StringBuilder ("{"). append ( this.x).append (",").append ( this.y ). append ("}")  ;


       //String s="{"+this.hashCode () +"="+x+"@" +y + "}"; // alternative
        return sb.toString ();
    }


  }


  public  static  void  main  ( String[] args )  {
    var sg=new  SnakeGame ( 5, 5 ) ;
    sg.move ();
    sg.move ();
    sg.move ();
    sg.move ();
    sg.move ();
    sg.move ();
    sg.move ();
    sg.move ();

    System.out.println ("HEAD=" + sg.getHeadPosition () );
  }
}