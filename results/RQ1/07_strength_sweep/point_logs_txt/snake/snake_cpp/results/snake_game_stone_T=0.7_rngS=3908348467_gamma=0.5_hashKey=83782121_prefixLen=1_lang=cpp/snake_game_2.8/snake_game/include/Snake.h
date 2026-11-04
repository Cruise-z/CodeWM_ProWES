#ifndef SNAKE_H
#define SNAKE_H

/**
 * @brief Represents the snake entity in the game
 * 
 * This class manages the snake's position, length, and movement logic.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object
     */
    Snake();

    /**
     * @brief Move the snake in the current direction
     * 
     * Updates the snake's position based on its current direction.
     */
    void move();

    /**
     * @brief Grow the snake by one segment
     * 
     * Increases the snake's length by adding a new segment at the tail.
     */
    void grow();

    /**
     * @brief Get the current length of the snake
     * 
     * @return int The number of segments in the snake
     */
    int getLength() const;

    /**
     * @brief Set the snake's position
     * 
     * @param x The x coordinate of the snake's head
     * @param y The y coordinate of the snake's head
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the snake's current x position
     * 
     * @return int The x coordinate of the snake's head
     */
    int getX() const;

    /**
     * @brief Get the snake's current y position
     * 
     * @return int The y coordinate of the snake's head
     */
    int getY() const;

private:
    int length_;    ///< Current length of the snake
    int x_;         ///< X coordinate of snake's head
    int y_;         ///< Y coordinate of snake's head
};

#endif // SNAKE_H