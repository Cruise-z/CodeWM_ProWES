#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's state, position, and destruction logic.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position and state.
     * 
     * @param x The X coordinate of the brick's center
     * @param y The Y coordinate of the brick's center
     */
    Brick(float x, float y);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick has been destroyed
     * @return false if the brick is still active
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     */
    void destroy();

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
     * @brief Get the left edge of the brick
     * 
     * @return float The X coordinate of the left edge of the brick
     */
    float getLeftEdge() const;

    /**
     * @brief Get the right edge of the brick
     * 
     * @return float The X coordinate of the right edge of the brick
     */
    float getRightEdge() const;

    /**
     * @brief Get the top edge of the brick
     * 
     * @return float The Y coordinate of the top edge of the brick
     */
    float getTopEdge() const;

    /**
     * @brief Get the bottom edge of the brick
     * 
     * @return float The Y coordinate of the bottom edge of the brick
     */
    float getBottomEdge() const;

private:
    // Brick properties
    float x_;           /**< Current X position of the brick's center */
    float y_;           /**< Current Y position of the brick's center */
    float width_;       /**< Width of the brick */
    float height_;      /**< Height of the brick */
    bool destroyed_;    /**< Flag indicating if the brick is destroyed */
    static const float kDefaultWidth;   /**< Default brick width */
    static const float kDefaultHeight;  /**< Default brick height */
};

#endif // BRICK_H