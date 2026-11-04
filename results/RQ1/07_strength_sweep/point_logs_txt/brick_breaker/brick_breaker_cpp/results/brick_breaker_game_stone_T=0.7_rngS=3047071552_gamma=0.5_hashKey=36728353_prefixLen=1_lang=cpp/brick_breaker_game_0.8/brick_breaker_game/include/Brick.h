#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's position, size, and state
 * within the game space. Bricks can be destroyed when hit by the ball.
 */
class Brick {
private:
    float x_;          ///< X coordinate of the brick's position
    float y_;          ///< Y coordinate of the brick's position
    float width_;      ///< Width of the brick
    float height_;     ///< Height of the brick
    bool destroyed_;   ///< Flag indicating if the brick is destroyed

public:
    /**
     * @brief Construct a new Brick object with default settings
     * 
     * Initializes the brick at the specified position with
     * default size and sets it as not destroyed.
     * 
     * @param x X coordinate of the brick's position
     * @param y Y coordinate of the brick's position
     */
    Brick(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Get the current X position of the brick
     * 
     * @return float The X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the brick
     * 
     * @return float The Y coordinate
     */
    float getY() const;

    /**
     * @brief Get the width of the brick
     * 
     * @return float The width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float The height
     */
    float getHeight() const;

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return bool True if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick
     * should no longer be rendered or interacted with.
     */
    void destroy();

    /**
     * @brief Reset the brick to its initial state
     * 
     * Sets the brick back to its original position and marks it
     * as not destroyed.
     */
    void reset();
};

#endif // BRICK_H