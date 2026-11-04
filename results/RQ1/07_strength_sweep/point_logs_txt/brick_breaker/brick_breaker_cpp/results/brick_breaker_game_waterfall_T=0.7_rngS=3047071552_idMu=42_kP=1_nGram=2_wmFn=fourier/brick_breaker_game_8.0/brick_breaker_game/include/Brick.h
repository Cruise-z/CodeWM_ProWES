#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Brick class represents a brick in the Pong game.
 * It handles the brick's position, size, and destruction state.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default position and size.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified position and size.
     * 
     * @param x The x coordinate of the brick's top-left corner.
     * @param y The y coordinate of the brick's top-left corner.
     * @param width The width of the brick.
     * @param height The height of the brick.
     */
    Brick(float x, float y, float width, float height);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Get the current x position of the brick.
     * 
     * @return float The x coordinate of the brick.
     */
    float getX() const;

    /**
     * @brief Get the current y position of the brick.
     * 
     * @return float The y coordinate of the brick.
     */
    float getY() const;

    /**
     * @brief Set the position of the brick.
     * 
     * @param x The new x coordinate.
     * @param y The new y coordinate.
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the width of the brick.
     * 
     * @return float The width of the brick.
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick.
     * 
     * @return float The height of the brick.
     */
    float getHeight() const;

    /**
     * @brief Check if the brick is destroyed.
     * 
     * @return true If the brick has been destroyed.
     * @return false If the brick is still active.
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick.
     * 
     * This method marks the brick as destroyed. Once destroyed,
     * the brick should no longer be rendered or considered in collision detection.
     */
    void destroy();

private:
    // Brick properties
    float x_;         /**< Current x position */
    float y_;         /**< Current y position */
    float width_;     /**< Width of the brick */
    float height_;    /**< Height of the brick */
    bool destroyed_;  /**< Flag indicating if the brick is destroyed */
};

#endif // BRICK_H