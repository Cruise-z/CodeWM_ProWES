#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's state, including whether it's destroyed
 * and its position in the game world
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position and sets it to active (not destroyed)
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Check if the brick is currently destroyed
     * 
     * @return true If the brick has been destroyed
     * @return false If the brick is still active
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should not be rendered
     * or participate in collision detection
     */
    void destroy();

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
     * @brief Set the brick's position
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

private:
    // Brick properties
    float x_;           /**< Current x position */
    float y_;           /**< Current y position */
    float width_;       /**< Width of the brick */
    float height_;      /**< Height of the brick */
    bool destroyed_;    /**< Flag indicating if the brick is destroyed */
    static const float kDefaultWidth;   /**< Default width of the brick */
    static const float kDefaultHeight;  /**< Default height of the brick */
};

#endif // BRICK_H