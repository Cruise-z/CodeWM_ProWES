#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * The Brick class manages the brick's position, size, and state
 * within the game environment. It tracks whether the brick has been hit
 * and can be destroyed when hit by the ball.
 */
class Brick {
private:
    float x_;     ///< X coordinate of the brick's position
    float y_;     ///< Y coordinate of the brick's position
    float width_; ///< Width of the brick
    float height_;///< Height of the brick
    bool destroyed_; ///< Flag indicating if the brick has been destroyed

public:
    /**
     * @brief Construct a new Brick object with default parameters
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Width of the brick
     * @param height Height of the brick
     */
    Brick(float x, float y, float width, float height);

    /**
     * @brief Get the current X position of the brick
     * 
     * @return float X position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the brick
     * 
     * @return float Y position
     */
    float getY() const;

    /**
     * @brief Get the width of the brick
     * 
     * @return float Width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float Height
     */
    float getHeight() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Check if the brick has been destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is intact
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick
     * should no longer be rendered or participate in collisions.
     */
    void destroy();
};

#endif // BRICK_H