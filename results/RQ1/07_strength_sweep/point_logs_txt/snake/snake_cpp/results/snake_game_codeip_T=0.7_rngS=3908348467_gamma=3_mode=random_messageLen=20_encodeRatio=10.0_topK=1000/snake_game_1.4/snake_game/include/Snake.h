#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents a point in 2D space
 */
struct Point {
    int x;
    int y;
    
    Point(int x_val, int y_val) : x(x_val), y(y_val) {}
    Point() : x(0), y(0) {}
};

/**
 * @brief Snake entity class
 * 
 * Manages the snake's position, movement, and growth mechanics.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object
     * 
     * Initializes the snake with a single segment at position (0, 0)
     */
    Snake();

    /**
     * @brief Move the snake one step in the current direction
     * 
     * Updates the snake's position by moving its head one unit forward
     * and shifting all other segments accordingly.
     */
    void Move();

    /**
     * @brief Grow the snake by adding a new segment
     * 
     * Adds a new segment to the tail of the snake, effectively increasing
     * its length by one unit.
     */
    void Grow();

    /**
     * @brief Get the current position of the snake's head
     * 
     * @return Point representing the head position
     */
    Point GetHeadPosition() const;

    /**
     * @brief Get the current size of the snake
     * 
     * @return unsigned int representing the number of segments
     */
    unsigned int GetSize() const;

    /**
     * @brief Set the snake's head position
     * 
     * @param position New head position
     */
    void SetPosition(const Point& position);

    /**
     * @brief Check if the snake has collided with itself
     * 
     * @return true if the snake's head collides with any of its body segments
     * @return false otherwise
     */
    bool IsSelfCollision() const;

private:
    std::vector<Point> segments_;  ///< Snake segments stored as Points
    Point direction_;              ///< Current movement direction
};

#endif // SNAKE_H