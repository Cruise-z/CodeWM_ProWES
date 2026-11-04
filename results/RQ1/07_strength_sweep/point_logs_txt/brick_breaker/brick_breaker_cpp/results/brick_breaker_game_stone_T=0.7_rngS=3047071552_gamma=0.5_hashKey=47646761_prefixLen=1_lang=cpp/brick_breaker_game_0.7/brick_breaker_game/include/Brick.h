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
    float x_;       ///< X coordinate of the brick's position
    float y_;       ///< Y coordinate of the brick's position
    float width_;   ///< Width of the brick
    float height_;  ///< Height of the brick
    bool destroyed_;///< Flag indicating if the brick is destroyed

public:
    /**
     * @brief Construct a new Brick object with default parameters
     * 
     * Creates a brick with default position (0, 0), width 50.0f,
     * height 20.0f, and not destroyed.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified parameters
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     * @param width Brick width
     * @param height Brick height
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
     * @brief Set the position of the brick
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick
     * should not be rendered or interacted with.
     */
    void destroy();

    /**
     * @brief Get the left edge of the brick
     * 
     * @return float X coordinate of the left edge
     */
    float getLeft() const;

    /**
     * @brief Get the right edge of the brick
     * 
     * @return float X coordinate of the right edge
     */
    float getRight() const;

    /**
     * @brief Get the top edge of the brick
     * 
     * @return float Y coordinate of the top edge
     */
    float getTop() const;

    /**
     * @brief Get the bottom edge of the brick
     * 
     * @return float Y coordinate of the bottom edge
     */
    float getBottom() const;
};

#endif // BRICK_H