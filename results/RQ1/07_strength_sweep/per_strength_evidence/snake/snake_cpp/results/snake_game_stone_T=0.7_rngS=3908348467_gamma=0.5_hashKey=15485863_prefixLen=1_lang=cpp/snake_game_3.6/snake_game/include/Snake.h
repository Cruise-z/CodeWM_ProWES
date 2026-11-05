#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * Represents a point in the game grid.
 */
struct Point {
    int x;
    int y;
    
    /**
     * Default constructor initializes point to (0, 0).
     */
    Point() : x(0), y(0) {}
    
    /**
     * Constructor with explicit coordinates.
     * @param x The x-coordinate
     * @param y The y-coordinate
     */
    Point(int x, int y) : x(x), y(y) {}
};

/**
 * Represents the direction of snake movement.
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * Manages the snake entity in the game.
 * Handles snake movement, growth, and position tracking.
 */
class Snake {
public:
    /**
     * Constructs a new Snake instance.
     * Initializes the snake with a default starting position.
     */
    Snake();

    /**
     * Moves the snake one step in the specified direction.
     * @param direction The direction to move the snake
     */
    void move(Direction direction);

    /**
     * Increases the length of the snake by one segment.
     * Adds a new segment at the tail of the snake.
     */
    void grow();

    /**
     * Gets the current position of the snake's head.
     * @return The position of the snake's head as a Point
     */
    Point getPosition() const;

    /**
     * Sets the position of the snake's head.
     * @param position The new position for the snake's head
     */
    void setPosition(const Point& position);

    /**
     * Gets the full body of the snake.
     * @return A vector containing all positions of the snake segments
     */
    std::vector<Point> getBody() const;

private:
    /**
     * The body of the snake, represented as a vector of points.
     * The first element is the head of the snake.
     */
    std::vector<Point> body_;

    /**
     * The current direction the snake is moving.
     */
    Direction current_direction_;
};

#endif // SNAKE_H