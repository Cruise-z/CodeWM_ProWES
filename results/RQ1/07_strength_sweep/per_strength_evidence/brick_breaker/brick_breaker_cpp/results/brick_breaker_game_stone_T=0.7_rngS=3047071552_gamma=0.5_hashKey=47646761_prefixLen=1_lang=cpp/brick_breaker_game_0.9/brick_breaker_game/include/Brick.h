#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * The Brick class handles the brick's position, size, and state
 * within the game environment. It can be destroyed when hit by the ball.
 */
class Brick {
private:
    float x_;     ///< X coordinate of the brick's position
    float y_;     ///< Y coordinate of the brick's position
    float width_; ///< Width of the brick
    float height_;///< Height of the brick
    bool destroyed_; ///< State indicating if the brick is destroyed

public:
    /**
     * @brief Construct a new Brick object
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Brick width
     * @param height Brick height
     */
    Brick(float x = 0.0f, float y = 0.0f, float width = 80.0f, float height = 30.0f);

    /**
     * @brief Get the current X position
     * 
     * @return float X position
     */
    float getX() const;

    /**
     * @brief Get the current Y position
     * 
     * @return float Y position
     */
    float getY() const;

    /**
     * @brief Get the brick width
     * 
     * @return float Brick width
     */
    float getWidth() const;

    /**
     * @brief Get the brick height
     * 
     * @return float Brick height
     */
    float getHeight() const;

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return bool True if brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Set the brick's position
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should
     * no longer be rendered or participate in collision detection.
     */
    void destroy();
};

#endif // BRICK_H