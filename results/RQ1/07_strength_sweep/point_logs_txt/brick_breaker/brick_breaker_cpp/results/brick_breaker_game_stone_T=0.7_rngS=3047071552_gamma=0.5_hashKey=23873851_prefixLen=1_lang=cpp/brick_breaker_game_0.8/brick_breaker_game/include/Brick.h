#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's state, including whether it's active
 * and its position on the screen.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position and active state.
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Get the current X position of the brick
     * 
     * @return float The X coordinate of the brick's center
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the brick
     * 
     * @return float The Y coordinate of the brick's center
     */
    float getY() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the width of the brick
     * 
     * @return float The width of the brick
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float The height of the brick
     */
    float getHeight() const;

    /**
     * @brief Check if the brick is currently active
     * 
     * Active bricks are visible and can be hit by the ball.
     * 
     * @return bool True if the brick is active, false otherwise
     */
    bool isActive() const;

    /**
     * @brief Mark the brick as destroyed
     * 
     * Sets the brick's active state to false, making it invisible
     * and uncollidable.
     */
    void destroy();

private:
    // Brick properties
    float x_;           /**< Current X position */
    float y_;           /**< Current Y position */
    float width_;       /**< Width of the brick */
    float height_;      /**< Height of the brick */
    bool is_active_;    /**< Whether the brick is currently active */
    static const float kDefaultWidth;   /**< Default brick width */
    static const float kDefaultHeight;  /**< Default brick height */
};

#endif // BRICK_H