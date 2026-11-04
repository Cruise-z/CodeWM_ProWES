#ifndef SNAKE_H
#define SNAKE_H

/**
 * @brief Represents the snake entity in the game
 * 
 * This class manages the snake's position, movement, and growth mechanics.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object
     * 
     * Initializes the snake at position (0, 0) with length 1
     */
    Snake();

    /**
     * @brief Move the snake in the specified direction
     * 
     * @param dx Change in x position
     * @param dy Change in y position
     */
    void move(int dx, int dy);

    /**
     * @brief Grow the snake by adding a new segment
     * 
     * Adds a new segment to the snake's body at the current head position
     */
    void grow();

    /**
     * @brief Get the x coordinate of the snake's head
     * 
     * @return int The x coordinate
     */
    int getX() const;

    /**
     * @brief Get the y coordinate of the snake's head
     * 
     * @return int The y coordinate
     */
    int getY() const;

    /**
     * @brief Set the position of the snake's head
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(int x, int y);

private:
    int x_;     ///< X coordinate of snake's head
    int y_;     ///< Y coordinate of snake's head
    int length_;///< Length of the snake
};

#endif // SNAKE_H