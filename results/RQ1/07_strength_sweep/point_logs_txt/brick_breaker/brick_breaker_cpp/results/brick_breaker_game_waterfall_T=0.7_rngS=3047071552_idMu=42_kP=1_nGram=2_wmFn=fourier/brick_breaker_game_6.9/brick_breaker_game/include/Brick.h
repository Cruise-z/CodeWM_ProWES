#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Brick class represents a brick in the Pong game.
 * It handles the brick's position, status, and destruction.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default position and status.
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Check if the brick is destroyed.
     * 
     * @return true If the brick is destroyed.
     * @return false If the brick is still alive.
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick.
     * 
     * This method marks the brick as destroyed.
     */
    void destroy();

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

private:
    // Brick properties
    float x_;           /**< Current x position */
    float y_;           /**< Current y position */
    float width_;       /**< Width of the brick */
    float height_;      /**< Height of the brick */
    bool destroyed_;    /**< Status of the brick - true if destroyed */
};

#endif // BRICK_H