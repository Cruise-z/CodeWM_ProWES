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
     * @brief Destroy the Snake object
     */
    ~Snake();

    /**
     * @brief Move the snake in the specified direction
     * 
     * @param dx Change in x position
     * @param dy Change in y position
     */
    void move(int dx, int dy);

    /**
     * @brief Grow the snake by adding a segment at the tail
     */
    void grow();

    /**
     * @brief Get the current x position of the snake's head
     * 
     * @return int The x coordinate
     */
    int getX() const;

    /**
     * @brief Get the current y position of the snake's head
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

    /**
     * @brief Get the length of the snake
     * 
     * @return int The number of segments in the snake
     */
    int getLength() const;

private:
    // Snake position (head coordinates)
    int x_;
    int y_;
    
    // Snake length
    int length_;
};

#endif // SNAKE_H