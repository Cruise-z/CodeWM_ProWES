#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's position, size, and destruction state.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick at the specified position with default dimensions.
     * 
     * @param x The initial x coordinate of the brick's center
     * @param y The initial y coordinate of the brick's center
     */
    Brick(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should not be rendered
     * or participate in collision detection.
     */
    void destroy();

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true If the brick has been destroyed
     * @return false If the brick is still intact
     */
    bool isDestroyed() const;

    /**
     * @brief Get the brick's x position
     * 
     * @return float The x coordinate of the brick's center
     */
    float getX() const;

    /**
     * @brief Get the brick's y position
     * 
     * @return float The y coordinate of the brick's center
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
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

private:
    // Brick properties
    float x_;           ///< X coordinate of the brick's center
    float y_;           ///< Y coordinate of the brick's center
    float width_;       ///< Width of the brick
    float height_;      ///< Height of the brick
    bool destroyed_;    ///< Flag indicating if the brick is destroyed
    static constexpr float default_width_ = 75.0f;   ///< Default brick width
    static constexpr float default_height_ = 20.0f;  ///< Default brick height
};

#endif // BRICK_H