#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

// Forward declaration of Direction enum
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

// Position type alias for clarity
using Position = std::pair<int, int>;

/**
 * @brief Represents the snake entity in the game
 * 
 * This class manages the snake's position, movement, and growth logic.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object at the origin
     */
    Snake();

    /**
     * @brief Move the snake in the specified direction
     * 
     * @param direction The direction to move the snake
     */
    void move(Direction direction);

    /**
     * @brief Grow the snake by adding a new segment at the tail
     */
    void grow();

    /**
     * @brief Get the current positions of all segments of the snake
     * 
     * @return const std::vector<Position>& Vector of positions representing the snake
     */
    const std::vector<Position>& get_position() const;

    /**
     * @brief Get the head position of the snake
     * 
     * @return Position The head position
     */
    Position get_head() const;

private:
    /// @brief Vector storing all positions of the snake segments
    std::vector<Position> positions_;
    
    /// @brief Current direction of the snake movement
    Direction current_direction_;
};

#endif // SNAKE_H