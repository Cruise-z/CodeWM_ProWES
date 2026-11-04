#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the brick's position, size, and state.
 */
class Brick {
private:
    float x_;          ///< X coordinate of the brick's position
    float y_;          ///< Y coordinate of the brick's position
    float width_;      ///< Width of the brick
    float height_;     ///< Height of the brick
    bool destroyed_;   ///< Whether the brick has been destroyed

public:
    /**
     * @brief Construct a new Brick object with default properties
     * 
     * Initializes the brick at a specified position with default dimensions
     * and sets it as not destroyed.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with custom properties
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Brick width
     * @param height Brick height
     */
    Brick(float x, float y, float width, float height);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should
     * no longer be rendered or participate in collision detection.
     */
    void destroy();

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is still active
     */
    bool isDestroyed() const;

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
     * @brief Get the brick's width
     * 
     * @return float Width
     */
    float getWidth() const;

    /**
     * @brief Get the brick's height
     * 
     * @return float Height
     */
    float getHeight() const;

    /**
     * @brief Set the brick's X position
     * 
     * @param x New X position
     */
    void setX(float x);

    /**
     * @brief Set the brick's Y position
     * 
     * @param y New Y position
     */
    void setY(float y);

    /**
     * @brief Set the brick's position
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);
};

#endif // BRICK_H