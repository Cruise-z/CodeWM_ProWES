#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

// Forward declaration to avoid circular dependencies
class Rules;

/**
 * @brief Represents the snake in the game
 * 
 * The snake is composed of a series of segments and can move in four directions.
 * It grows when it consumes food.
 */
class Snake {
private:
    /// Vector to store the positions of each segment of the snake
    std::vector<std::pair<int, int>> segments_;
    
    /// Current direction of the snake's movement
    std::pair<int, int> direction_;

public:
    /**
     * @brief Construct a new Snake object
     * 
     * Initializes the snake with a default position and direction.
     */
    Snake();
    
    /**
     * @brief Destroy the Snake object
     */
    ~Snake() = default;
    
    /**
     * @brief Move the snake one step in its current direction
     * 
     * Updates the position of each segment based on the current direction.
     * The head moves forward while the tail follows.
     */
    void move();
    
    /**
     * @brief Grow the snake by adding a new segment at the tail
     * 
     * Called when the snake consumes food. Adds a new segment at the current tail position.
     */
    void grow();
    
    /**
     * @brief Set the direction of the snake
     * 
     * @param new_direction The new direction as a pair of integers (dx, dy)
     */
    void setDirection(const std::pair<int, int>& new_direction);
    
    /**
     * @brief Get the current direction of the snake
     * 
     * @return The current direction as a pair of integers (dx, dy)
     */
    std::pair<int, int> getDirection() const;
    
    /**
     * @brief Get the head position of the snake
     * 
     * @return The position of the snake's head as a pair of integers (x, y)
     */
    std::pair<int, int> getHeadPosition() const;
    
    /**
     * @brief Get all segment positions of the snake
     * 
     * @return A vector containing all segment positions
     */
    std::vector<std::pair<int, int>> getSegments() const;
    
    /**
     * @brief Check if the snake has collided with itself
     * 
     * @return true if the snake has collided with itself, false otherwise
     */
    bool checkSelfCollision() const;
    
    /**
     * @brief Reset the snake to its initial state
     * 
     * Clears all segments and resets to default position and direction.
     */
    void reset();
};

#endif // SNAKE_H