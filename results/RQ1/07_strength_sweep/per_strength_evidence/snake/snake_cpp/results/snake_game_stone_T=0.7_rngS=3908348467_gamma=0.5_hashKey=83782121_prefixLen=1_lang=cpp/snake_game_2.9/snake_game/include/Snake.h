#ifndef SNAKE_H
#define SNAKE_H

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, movement, and growth.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake at position (0, 0).
     */
    Snake();

    /**
     * @brief Moves the snake by the specified offset.
     * 
     * @param dx The change in x position.
     * @param dy The change in y position.
     */
    void move(int dx, int dy);

    /**
     * @brief Grows the snake by adding a new segment.
     * 
     * The new segment is added at the tail of the snake.
     */
    void grow();

    /**
     * @brief Gets the current x position of the snake's head.
     * 
     * @return The x coordinate of the snake's head.
     */
    int getX() const;

    /**
     * @brief Gets the current y position of the snake's head.
     * 
     * @return The y coordinate of the snake's head.
     */
    int getY() const;

    /**
     * @brief Sets the position of the snake's head.
     * 
     * @param x The new x coordinate.
     * @param y The new y coordinate.
     */
    void setPosition(int x, int y);

private:
    int x_;  ///< The x coordinate of the snake's head
    int y_;  ///< The y coordinate of the snake's head
};

#endif // SNAKE_H