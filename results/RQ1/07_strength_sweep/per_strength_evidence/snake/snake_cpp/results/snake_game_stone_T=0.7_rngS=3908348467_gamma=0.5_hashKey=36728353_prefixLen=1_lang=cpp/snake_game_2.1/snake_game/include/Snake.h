#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game
 * 
 * Manages the snake's position, length, and movement logic
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object
     * 
     * Initializes the snake with default starting position and length
     */
    Snake();

    /**
     * @brief Move the snake one step in its current direction
     * 
     * Updates the snake's position based on its current direction
     */
    void move();

    /**
     * @brief Grow the snake by one unit
     * 
     * Increases the snake's length by adding a new segment at the tail
     */
    void grow();

    /**
     * @brief Get the current position of the snake's head
     * 
     * @return std::pair<int, int> Position of the snake's head
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Set the position of the snake's head
     * 
     * @param position New position for the snake's head
     */
    void setPosition(const std::pair<int, int>& position);

    /**
     * @brief Get the current length of the snake
     * 
     * @return int Length of the snake
     */
    int getLength() const;

    /**
     * @brief Get the snake's body segments
     * 
     * @return std::vector<std::pair<int, int>> Vector of positions representing the snake body
     */
    std::vector<std::pair<int, int>> getBody() const;

private:
    /** @brief Current position of the snake's head */
    std::pair<int, int> position_;

    /** @brief Vector storing all body segments of the snake */
    std::vector<std::pair<int, int>> body_;

    /** @brief Current length of the snake */
    int length_;

    /** @brief Direction of snake movement (0: up, 1: right, 2: down, 3: left) */
    int direction_;
};

#endif // SNAKE_H