#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * The Brick class handles the brick's position, size, and state
 * within the game environment. Bricks can be destroyed by the ball.
 */
class Brick {
private:
    float x_;       ///< X coordinate of the brick's left edge
    float y_;       ///< Y coordinate of the brick's top edge
    float width_;   ///< Width of the brick
    float height_;  ///< Height of the brick
    bool alive_;    ///< Whether the brick is currently visible and active

public:
    /**
     * @brief Construct a new Brick object
     * 
     * @param x Initial x coordinate of the brick's left edge
     * @param y Initial y coordinate of the brick's top edge
     * @param width Width of the brick (default: 50.0f)
     * @param height Height of the brick (default: 20.0f)
     */
    Brick(float x, float y, float width = 50.0f, float height = 20.0f);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed, making it invisible and inactive.
     */
    void destroy();

    /**
     * @brief Check if the brick is alive
     * 
     * @return true if the brick is visible and active
     * @return false if the brick has been destroyed
     */
    bool isAlive() const;

    /**
     * @brief Get the current x coordinate
     * 
     * @return float X coordinate of the brick's left edge
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate
     * 
     * @return float Y coordinate of the brick's top edge
     */
    float getY() const;

    /**
     * @brief Get the brick width
     * 
     * @return float Width of the brick
     */
    float getWidth() const;

    /**
     * @brief Get the brick height
     * 
     * @return float Height of the brick
     */
    float getHeight() const;
};

#endif // BRICK_H