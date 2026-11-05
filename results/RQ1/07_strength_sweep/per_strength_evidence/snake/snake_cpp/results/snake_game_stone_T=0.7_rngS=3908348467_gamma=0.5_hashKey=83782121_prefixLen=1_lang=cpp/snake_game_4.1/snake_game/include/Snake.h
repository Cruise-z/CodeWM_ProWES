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
     * Initializes the snake at position (0, 0)
     */
    Snake();

    /**
     * @brief Destroy the Snake object
     */
    ~Snake();

    /**
     * @brief Move the snake by specified offset
     * 
     * @param dx horizontal movement offset
     * @param dy vertical movement offset
     */
    void move(int dx, int dy);

    /**
     * @brief Grow the snake by adding a segment
     * 
     * This method adds a new segment to the snake's body.
     */
    void grow();

    /**
     * @brief Get the current x position of the snake's head
     * 
     * @return int the x coordinate
     */
    int getX() const;

    /**
     * @brief Get the current y position of the snake's head
     * 
     * @return int the y coordinate
     */
    int getY() const;

    /**
     * @brief Set the snake's position
     * 
     * @param x the new x coordinate
     * @param y the new y coordinate
     */
    void setPosition(int x, int y);

private:
    // Snake position
    int x_;
    int y_;
    
    // Snake length
    int length_;
};

#endif // SNAKE_H