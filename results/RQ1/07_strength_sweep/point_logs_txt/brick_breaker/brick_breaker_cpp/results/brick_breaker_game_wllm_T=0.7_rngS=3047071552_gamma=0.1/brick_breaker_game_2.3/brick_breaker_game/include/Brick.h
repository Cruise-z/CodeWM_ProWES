#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class encapsulates the brick's position, size, and state (destroyed or not).
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick at the specified position with default size.
     * 
     * @param x The x coordinate of the brick's center
     * @param y The y coordinate of the brick's center
     */
    Brick(float x, float y);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Get the brick's current x position
     * 
     * @return float The x coordinate of the brick's center
     */
    float getX() const;

    /**
     * @brief Get the brick's current y position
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
     * or participate in collision detection.
     */
    void destroy();

    /**
     * @brief Get the brick's left edge position
     * 
     * @return float The x coordinate of the brick's left edge
     */
    float getLeftEdge() const;

    /**
     * @brief Get the brick's right edge position
     * 
     * @return float The x coordinate of the brick's right edge
     */
    float getRightEdge() const;

    /**
     * @brief Get the brick's top edge position
     * 
     * @return float The y coordinate of the brick's top edge
     */
    float getTopEdge() const;

    /**
     * @brief Get the brick's bottom edge position
     * 
     * @return float The y coordinate of the brick's bottom edge
     */
    float getBottomEdge() const;

private:
    // Brick properties
    float x_;           //!< Current x position (center)
    float y_;           //!< Current y position (center)
    float width_;       //!< Width of the brick
    float height_;      //!< Height of the brick
    bool destroyed_;    //!< Flag indicating if the brick is destroyed
    
    static const float kDefaultWidth;   //!< Default width of the brick
    static const float kDefaultHeight;  //!< Default height of the brick
};

#endif // BRICK_H