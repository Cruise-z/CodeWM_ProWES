#ifndef SNAKE_H
#define SNAKE_H

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, movement, and growth.
 * It provides methods to move the snake in different directions and
 * to grow the snake when it consumes food.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake with a default position at (0, 0).
     */
    Snake();

    /**
     * @brief Moves the snake one step in the specified direction.
     * 
     * @param dx The change in x-coordinate (typically -1, 0, or 1).
     * @param dy The change in y-coordinate (typically -1, 0, or 1).
     */
    void move(int dx, int dy);

    /**
     * @brief Grows the snake by adding a new segment at the tail.
     * 
     * This method is typically called when the snake consumes food.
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
    int x_; ///< The x coordinate of the snake's head
    int y_; ///< The y coordinate of the snake's head
    int length_; ///< The current length of the snake
};

#endif // SNAKE_H