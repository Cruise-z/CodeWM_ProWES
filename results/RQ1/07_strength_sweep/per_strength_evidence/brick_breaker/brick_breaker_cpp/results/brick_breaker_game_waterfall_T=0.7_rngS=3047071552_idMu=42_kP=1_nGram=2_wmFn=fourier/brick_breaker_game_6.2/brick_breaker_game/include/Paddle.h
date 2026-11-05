#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Paddle class represents the player-controlled paddle entity
 * 
 * This class handles the paddle's position, movement, and boundary constraints
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object with default position
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle up
     * 
     * Updates the paddle's Y position to move it upward
     */
    void moveUp();

    /**
     * @brief Move the paddle down
     * 
     * Updates the paddle's Y position to move it downward
     */
    void moveDown();

    /**
     * @brief Set the paddle's position
     * 
     * @param x X coordinate of the paddle's position
     * @param y Y coordinate of the paddle's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the paddle's current X position
     * 
     * @return float X coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Get the paddle's current Y position
     * 
     * @return float Y coordinate of the paddle's position
     */
    float getY() const;

    /**
     * @brief Get the paddle's width
     * 
     * @return float Width of the paddle
     */
    float getWidth() const;

    /**
     * @brief Get the paddle's height
     * 
     * @return float Height of the paddle
     */
    float getHeight() const;

private:
    // Paddle properties
    float x_;      /**< Current X position */
    float y_;      /**< Current Y position */
    float width_;  /**< Width of the paddle */
    float height_; /**< Height of the paddle */
};

#endif // PADDLE_H