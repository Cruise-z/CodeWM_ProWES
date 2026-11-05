#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the Pong game
 * 
 * The Brick class handles the brick's state, position, and destruction
 * within the game environment.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position and state
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Get the current x position of the brick
     * 
     * @return float The x coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the current y position of the brick
     * 
     * @return float The y coordinate of the brick's position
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
     * @brief Check if the brick is destroyed
     * 
     * @return bool True if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should
     * no longer participate in collision detection or rendering.
     */
    void destroy();

    /**
     * @brief Set the x position of the brick
     * 
     * @param x The new x coordinate for the brick
     */
    void setX(float x);

    /**
     * @brief Set the y position of the brick
     * 
     * @param y The new y coordinate for the brick
     */
    void setY(float y);

private:
    // Brick properties
    float x_;           ///< Current x position
    float y_;           ///< Current y position
    float width_;       ///< Width of the brick
    float height_;      ///< Height of the brick
    bool destroyed_;    ///< State indicating if the brick is destroyed
};

#endif // BRICK_H