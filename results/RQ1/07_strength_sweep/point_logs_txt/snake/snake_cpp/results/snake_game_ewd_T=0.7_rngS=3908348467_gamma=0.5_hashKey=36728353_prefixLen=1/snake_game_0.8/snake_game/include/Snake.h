#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, direction, and growth behavior.
 * It handles movement logic and provides methods for updating the snake's state.
 */
class Snake {
public:
    /**
     * @brief Direction enum for snake movement.
     */
    enum class Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    };

    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake with a default position and direction.
     */
    Snake();

    /**
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the snake's position based on its current direction.
     * The snake grows when it consumes food, which is handled by the grow() method.
     */
    void move();

    /**
     * @brief Makes the snake grow by one segment.
     * 
     * Increases the snake's length by adding a new segment at the tail.
     * This method should be called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Sets the snake's current direction.
     * 
     * @param direction The new direction for the snake to move.
     */
    void setDirection(Direction direction);

    /**
     * @brief Gets the snake's current direction.
     * 
     * @return The current direction of the snake.
     */
    Direction getDirection() const;

    /**
     * @brief Gets the snake's head position.
     * 
     * @return The coordinates of the snake's head position.
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Sets the snake's head position.
     * 
     * @param position The new head position coordinates.
     */
    void setPosition(std::pair<int, int> position);

    /**
     * @brief Gets the snake's body segments.
     * 
     * @return Vector containing all body segment positions.
     */
    const std::vector<std::pair<int, int>>& getBody() const;

private:
    std::vector<std::pair<int, int>> body_;     ///< Vector storing all body segment positions
    Direction direction_;                       ///< Current movement direction of the snake
    static constexpr int default_length_ = 3;   ///< Default initial length of the snake
    static constexpr int default_x_ = 5;        ///< Default initial x coordinate
    static constexpr int default_y_ = 5;        ///< Default initial y coordinate
};

#endif // SNAKE_H