#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, growth, and movement logic.
 * It stores the snake's body segments and provides methods for moving and growing.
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
     * Updates the snake's position by moving one segment in the given direction.
     * The snake grows when it consumes food.
     * 
     * @param dx Change in x-coordinate (typically -1, 0, or 1)
     * @param dy Change in y-coordinate (typically -1, 0, or 1)
     */
    void move(int dx, int dy);

    /**
     * @brief Grows the snake by adding a new segment at the tail.
     * 
     * This method should be called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return A pair representing (x, y) coordinates of the head
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Sets the position of the snake's head.
     * 
     * @param x The x-coordinate of the new head position
     * @param y The y-coordinate of the new head position
     */
    void setPosition(int x, int y);

    /**
     * @brief Checks if the snake collides with itself.
     * 
     * @return True if the snake's head collides with any of its body segments, false otherwise
     */
    bool collidesWithSelf() const;

private:
    std::vector<std::pair<int, int>> body_; ///< Vector storing all body segments (head is at index 0)
    std::pair<int, int> head_;             ///< Current head position
};

#endif // SNAKE_H