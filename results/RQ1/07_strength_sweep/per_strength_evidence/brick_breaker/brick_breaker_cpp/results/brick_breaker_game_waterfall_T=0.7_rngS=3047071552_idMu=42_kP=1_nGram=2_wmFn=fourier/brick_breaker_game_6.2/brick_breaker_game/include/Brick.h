#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Brick class represents a destructible brick in the game
 * 
 * This class handles the brick's position, dimensions, and destruction state
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default position and size
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified position and size
     * 
     * @param x X coordinate of the brick's position
     * @param y Y coordinate of the brick's position
     * @param width Width of the brick
     * @param height Height of the brick
     */
    Brick(float x, float y, float width, float height);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Set the brick's position
     * 
     * @param x X coordinate of the brick's position
     * @param y Y coordinate of the brick's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the brick's current X position
     * 
     * @return float X coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the brick's current Y position
     * 
     * @return float Y coordinate of the brick's position
     */
    float getY() const;

    /**
     * @brief Get the brick's width
     * 
     * @return float Width of the brick
     */
    float getWidth() const;

    /**
     * @brief Get the brick's height
     * 
     * @return float Height of the brick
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
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     */
    void destroy();

private:
    // Brick properties
    float x_;         /**< Current X position */
    float y_;         /**< Current Y position */
    float width_;     /**< Width of the brick */
    float height_;    /**< Height of the brick */
    bool destroyed_;  /**< Destruction state of the brick */
};

#endif // BRICK_H