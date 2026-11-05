#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class manages the paddle's position, size, and movement logic.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object with default position and size
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle up
     * 
     * Updates the paddle's position to move it upward.
     * This method should be called when the player wants to move the paddle up.
     */
    void moveUp();

    /**
     * @brief Move the paddle down
     * 
     * Updates the paddle's position to move it downward.
     * This method should be called when the player wants to move the paddle down.
     */
    void moveDown();

    /**
     * @brief Get the paddle's current x position
     * 
     * @return float The x coordinate of the paddle's left edge
     */
    float getX() const;

    /**
     * @brief Get the paddle's current y position
     * 
     * @return float The y coordinate of the paddle's top edge
     */
    float getY() const;

    /**
     * @brief Get the paddle's width
     * 
     * @return float The width of the paddle
     */
    float getWidth() const;

    /**
     * @brief Get the paddle's height
     * 
     * @return float The height of the paddle
     */
    float getHeight() const;

    /**
     * @brief Set the paddle's position
     * 
     * @param x The new x coordinate (left edge)
     * @param y The new y coordinate (top edge)
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the paddle's vertical velocity
     * 
     * @return float The velocity in the y direction
     */
    float getVelocityY() const;

    /**
     * @brief Set the paddle's vertical velocity
     * 
     * @param vy The new velocity in the y direction
     */
    void setVelocityY(float vy);

private:
    // Paddle properties
    float x_;       ///< Current x position (left edge)
    float y_;       ///< Current y position (top edge)
    float width_;   ///< Width of the paddle
    float height_;  ///< Height of the paddle
    float vy_;      ///< Velocity in y direction
};

#endif // PADDLE_H