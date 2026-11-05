#ifndef SNAKE_H
#define SNAKE_H

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, movement, and growth behavior.
 * It provides methods to move the snake in different directions and grow its body.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance with default starting position.
     * 
     * Initializes the snake at position (0, 0) with a default length of 1.
     */
    Snake();

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's head position based on the given direction.
     * The snake's body follows the head in subsequent moves.
     * 
     * @param dx Change in x-coordinate (typically -1, 0, or 1)
     * @param dy Change in y-coordinate (typically -1, 0, or 1)
     */
    void move(int dx, int dy);

    /**
     * @brief Grows the snake by adding a new segment at the tail.
     * 
     * Increases the snake's length by one segment, typically called when
     * the snake consumes food.
     */
    void grow();

    /**
     * @brief Gets the current x-coordinate of the snake's head.
     * 
     * @return The x-coordinate of the snake's head position
     */
    int getX() const;

    /**
     * @brief Gets the current y-coordinate of the snake's head.
     * 
     * @return The y-coordinate of the snake's head position
     */
    int getY() const;

    /**
     * @brief Sets the position of the snake's head.
     * 
     * @param x The new x-coordinate for the snake's head
     * @param y The new y-coordinate for the snake's head
     */
    void setPosition(int x, int y);

private:
    /** @brief The x-coordinate of the snake's head */
    int x_;

    /** @brief The y-coordinate of the snake's head */
    int y_;

    /** @brief The length of the snake */
    int length_;
};

#endif // SNAKE_H