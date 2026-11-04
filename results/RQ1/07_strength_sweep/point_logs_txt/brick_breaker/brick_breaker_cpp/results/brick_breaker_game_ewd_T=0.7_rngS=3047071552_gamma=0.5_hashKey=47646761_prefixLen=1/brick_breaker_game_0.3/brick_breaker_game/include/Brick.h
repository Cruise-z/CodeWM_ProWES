#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * The Brick class handles the brick's position, size, and state
 * within the game environment. It can be destroyed when hit by the ball.
 */
class Brick {
private:
    float x_;           ///< X coordinate of the brick's position
    float y_;           ///< Y coordinate of the brick's position
    float width_;       ///< Width of the brick
    float height_;      ///< Height of the brick
    bool destroyed_;    ///< State indicating if the brick is destroyed

public:
    /**
     * @brief Construct a new Brick object with default parameters
     * 
     * Initializes the brick at a specified position with default dimensions
     * and sets it as not destroyed.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with custom parameters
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
     * @return float X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the brick
     * 
     * @return float Y coordinate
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
     * @brief Check if the brick is destroyed
     * 
     * @return bool True if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Set the X position of the brick
     * 
     * @param x New X coordinate
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the brick
     * 
     * @param y New Y coordinate
     */
    void setY(float y);

    /**
     * @brief Set the position of the brick
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should
     * no longer be rendered or participate in collision detection.
     */
    void destroy();

    /**
     * @brief Reset the brick to its initial state
     * 
     * Resets the brick to its original position and marks it as not destroyed.
     */
    void reset();
};

#endif // BRICK_H