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
     * 
     * @param x The initial x coordinate of the brick
     * @param y The initial y coordinate of the brick
     */
    Brick(float x, float y);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Check if the brick is currently active (not destroyed)
     * 
     * @return true if the brick is active and visible
     * @return false if the brick has been destroyed
     */
    bool isActive() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed, making it inactive
     */
    void destroy();

    /**
     * @brief Get the brick's current x position
     * 
     * @return float The x coordinate of the brick's top-left corner
     */
    float getX() const;

    /**
     * @brief Get the brick's current y position
     * 
     * @return float The y coordinate of the brick's top-left corner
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

private:
    // Brick properties
    float x_;           /**< Current x position (top-left corner) */
    float y_;           /**< Current y position (top-left corner) */
    float width_;       /**< Width of the brick */
    float height_;      /**< Height of the brick */
    bool is_active_;    /**< Whether the brick is currently active */
    static const float kDefaultWidth;   /**< Default width of a brick */
    static const float kDefaultHeight;  /**< Default height of a brick */
};

#endif // BRICK_H