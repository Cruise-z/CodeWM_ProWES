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
     * Initializes the snake with a default starting position and length.
     */
    Snake();

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's position based on the given direction.
     * 
     * @param direction The direction to move the snake (e.g., up, down, left, right)
     */
    void move(const std::pair<int, int>& direction);

    /**
     * @brief Makes the snake grow by one unit.
     * 
     * Increases the snake's length by adding a new segment at the tail.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return The coordinates of the snake's head position
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Sets the position of the snake's head.
     * 
     * @param position The new position for the snake's head
     */
    void setPosition(const std::pair<int, int>& position);

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return The number of segments in the snake
     */
    int getLength() const;

private:
    // The snake's body segments stored as coordinates
    std::vector<std::pair<int, int>> body_;
    
    // The direction the snake is currently moving
    std::pair<int, int> direction_;
};

#endif // SNAKE_H