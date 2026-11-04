#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the brick's position, size, and state.
 */
class Brick {
private:
    float x_;      ///< X coordinate of the brick's position
    float y_;      ///< Y coordinate of the brick's position
    float width_;  ///< Width of the brick
    float height_; ///< Height of the brick
    bool destroyed_; ///< State indicating if the brick is destroyed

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
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is intact
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should
     * no longer be rendered or participate in collisions.
     */
    void destroy();

    /**
     * @brief Set the brick's position
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the brick's width
     * 
     * @param width New width
     */
    void setWidth(float width);

    /**
     * @brief Set the brick's height
     * 
     * @param height New height
     */
    void setHeight(float height);
};

#endif // BRICK_H