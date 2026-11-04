#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class manages the paddle's position and movement
 * within the game space.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle at the center of the screen
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle up
     * 
     * Updates the paddle's position to move it upwards
     * 
     * @return bool True if movement was successful, false otherwise
     */
    bool moveUp();

    /**
     * @brief Move the paddle down
     * 
     * Updates the paddle's position to move it downwards
     * 
     * @return bool True if movement was successful, false otherwise
     */
    bool moveDown();

    /**
     * @brief Get the current x position of the paddle
     * 
     * @return float The x coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Get the current y position of the paddle
     * 
     * @return float The y coordinate of the paddle's position
     */
    float getY() const;

    /**
     * @brief Get the width of the paddle
     * 
     * @return float The width of the paddle
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return float The height of the paddle
     */
    float getHeight() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the speed of the paddle
     * 
     * @param speed The new speed value
     */
    void setSpeed(float speed);

private:
    // Paddle properties
    float x_;       ///< Current x position
    float y_;       ///< Current y position
    float width_;   ///< Width of the paddle
    float height_;  ///< Height of the paddle
    float speed_;   ///< Movement speed
};

#endif // PADDLE_H