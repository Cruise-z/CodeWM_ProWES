#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class handles the snake's position, movement, and growth logic.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake with a default starting position.
     */
    Snake();

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's head position based on the given direction.
     * 
     * @param direction The direction to move the snake (e.g., up, down, left, right)
     */
    void move(const std::pair<int, int>& direction);

    /**
     * @brief Makes the snake grow by adding a new segment.
     * 
     * Increases the snake's length by appending a new segment at the tail.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return The current head position as a pair of integers (x, y)
     */
    const std::pair<int, int>& getHeadPosition() const;

    /**
     * @brief Gets the positions of all segments of the snake.
     * 
     * @return A vector containing all snake segment positions
     */
    const std::vector<std::pair<int, int>>& getPositions() const;

    /**
     * @brief Sets the position of the snake's head.
     * 
     * @param position The new head position as a pair of integers (x, y)
     */
    void setPosition(const std::pair<int, int>& position);

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @return true if the snake has collided with itself, false otherwise
     */
    bool checkSelfCollision() const;

private:
    std::vector<std::pair<int, int>> positions_;  ///< Vector storing all snake segment positions
    static constexpr int DEFAULT_START_X = 10;    ///< Default starting x-coordinate
    static constexpr int DEFAULT_START_Y = 10;    ///< Default starting y-coordinate
};

#endif // SNAKE_H