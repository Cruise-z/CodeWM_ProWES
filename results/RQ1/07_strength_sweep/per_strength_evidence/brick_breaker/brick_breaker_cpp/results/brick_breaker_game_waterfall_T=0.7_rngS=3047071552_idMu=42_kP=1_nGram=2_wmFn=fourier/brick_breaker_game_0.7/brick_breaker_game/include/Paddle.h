#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class encapsulates the paddle's properties and behavior,
 * including position and movement logic.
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
     * Updates the paddle's position to move it upward.
     * This method should be called when the player presses the up key.
     */
    void moveUp();

    /**
     * @brief Move the paddle down
     * 
     * Updates the paddle's position to move it downward.
     * This method should be called when the player presses the down key.
     */
    void moveDown();

    /**
     * @brief Set the paddle's position
     * 
     * @param x The x coordinate of the paddle's position
     * @param y The y coordinate of the paddle's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the paddle's current x position
     * 
     * @return float The x coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Get the paddle's current y position
     * 
     * @return float The y coordinate of the paddle's position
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

private:
    // Paddle position
    float x_;
    float y_;
    
    // Paddle dimensions
    static constexpr float WIDTH_ = 10.0f;
    static constexpr float HEIGHT_ = 60.0f;
};

#endif // PADDLE_H