#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's position, size, and state (destroyed or not).
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default position and size
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Get the brick's current x position
     * 
     * @return float The x coordinate of the brick's left edge
     */
    float getX() const;

    /**
     * @brief Get the brick's current y position
     * 
     * @return float The y coordinate of the brick's top edge
     */
    float getY() const;

    /**
     * @brief Get the brick's width
     * 
     * @return float The width of the brick
     */
    float getWidth() const;

    /**
     * @brief Get the brick's height
     * 
     * @return float The height of the brick
     */
    float getHeight() const;

    /**
     * @brief Set the brick's position
     * 
     * @param x The new x coordinate (left edge)
     * @param y The new y coordinate (top edge)
     */
    void setPosition(float x, float y);

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is active
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should not be rendered
     * or considered in collision detection.
     */
    void destroy();

private:
    // Brick properties
    float x_;           ///< Current x position (left edge)
    float y_;           ///< Current y position (top edge)
    float width_;       ///< Width of the brick
    float height_;      ///< Height of the brick
    bool destroyed_;    ///< Whether the brick has been destroyed
};

#endif // BRICK_H