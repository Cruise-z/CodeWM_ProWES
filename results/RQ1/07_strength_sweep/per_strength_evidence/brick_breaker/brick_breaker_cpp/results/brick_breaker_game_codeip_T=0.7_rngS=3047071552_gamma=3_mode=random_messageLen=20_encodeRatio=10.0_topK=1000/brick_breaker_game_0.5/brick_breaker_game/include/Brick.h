#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the brick's position, size, and state.
 */
class Brick {
private:
    float x_;     ///< X coordinate of the brick's position
    float y_;     ///< Y coordinate of the brick's position
    float width_; ///< Width of the brick
    float height_;///< Height of the brick
    bool destroyed_; ///< Whether the brick has been destroyed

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
     * @brief Get the width of the brick
     * 
     * @return float Brick width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float Brick height
     */
    float getHeight() const;

    /**
     * @brief Check if the brick has been destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is intact
     */
    bool isDestroyed() const;

    /**
     * @brief Set the X position of the brick
     * 
     * @param x New X position
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the brick
     * 
     * @param y New Y position
     */
    void setY(float y);

    /**
     * @brief Set the position of the brick
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     */
    void destroy();
};

#endif // BRICK_H