#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's state, including whether it's active
 * and its position on the screen
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position and active state
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Check if the brick is currently active
     * 
     * @return true if the brick is active and visible
     * @return false if the brick has been destroyed
     */
    bool isActive() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as inactive, making it disappear from the game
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
    bool is_active_;    /**< Whether the brick is currently active */
    static const float kDefaultWidth;   /**< Default width of the brick */
    static const float kDefaultHeight;  /**< Default height of the brick */
};

#endif // BRICK_H