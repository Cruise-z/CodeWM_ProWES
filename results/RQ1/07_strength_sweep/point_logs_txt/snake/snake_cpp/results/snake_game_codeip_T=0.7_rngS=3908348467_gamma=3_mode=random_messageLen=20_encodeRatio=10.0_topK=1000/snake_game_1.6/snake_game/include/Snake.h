#ifndef SNAKE_H
#define SNAKE_H

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, length, and movement logic.
 * It provides methods for moving the snake and growing its body when food is consumed.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object.
     * 
     * Initializes the snake with a default starting position and length.
     */
    Snake();

    /**
     * @brief Move the snake one step in the current direction.
     * 
     * Updates the snake's position based on its current direction.
     * The tail position is removed while the head position is updated.
     */
    void move();

    /**
     * @brief Grow the snake by adding a new segment to its body.
     * 
     * Increases the snake's length by one segment. This method is typically
     * called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Get the current length of the snake.
     * 
     * @return int The number of segments in the snake's body.
     */
    int getLength() const;

    /**
     * @brief Set the snake's position.
     * 
     * @param x The x-coordinate of the new position.
     * @param y The y-coordinate of the new position.
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the snake's current x-position.
     * 
     * @return int The x-coordinate of the snake's head.
     */
    int getX() const;

    /**
     * @brief Get the snake's current y-position.
     * 
     * @return int The y-coordinate of the snake's head.
     */
    int getY() const;

private:
    int x_;         ///< X coordinate of the snake's head
    int y_;         ///< Y coordinate of the snake's head
    int length_;    ///< Current length of the snake
};

#endif // SNAKE_H