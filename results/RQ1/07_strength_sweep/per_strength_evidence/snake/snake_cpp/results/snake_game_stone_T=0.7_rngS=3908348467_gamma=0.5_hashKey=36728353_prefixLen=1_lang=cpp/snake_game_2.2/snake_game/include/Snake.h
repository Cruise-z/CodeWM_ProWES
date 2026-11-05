#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, length, and movement logic.
 * It provides methods for moving the snake and growing its body.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance with default settings.
     * 
     * Initializes the snake with a starting position and length.
     */
    Snake();

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's position based on the given direction.
     * The snake moves one unit in the specified direction.
     * 
     * @param direction A pair representing the movement direction (dx, dy)
     */
    void move(const std::pair<int, int>& direction);

    /**
     * @brief Grows the snake by one unit.
     * 
     * Increases the snake's length by adding a new segment at the tail.
     * This is typically called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Sets the snake's position.
     * 
     * Updates the head position of the snake.
     * 
     * @param position A pair representing the new head position (x, y)
     */
    void setPosition(const std::pair<int, int>& position);

    /**
     * @brief Gets the current head position of the snake.
     * 
     * @return A pair representing the head position (x, y)
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return The number of segments in the snake
     */
    size_t getLength() const;

private:
    /** @brief The list of positions representing the snake's body */
    std::vector<std::pair<int, int>> body_;
    
    /** @brief The current direction of snake movement */
    std::pair<int, int> direction_;
};

#endif // SNAKE_H