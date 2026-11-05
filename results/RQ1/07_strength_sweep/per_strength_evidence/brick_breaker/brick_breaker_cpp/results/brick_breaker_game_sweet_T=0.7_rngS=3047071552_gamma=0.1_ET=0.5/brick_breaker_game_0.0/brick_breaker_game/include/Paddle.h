#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the properties and behavior of the paddle,
 * including its position and movement logic.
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
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to move it leftward.
     * This method should be called when the left arrow key is pressed.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it rightward.
     * This method should be called when the right arrow key is pressed.
     */
    void moveRight();

    /**
     * @brief Set the paddle's position
     * 
     * @param x The x coordinate of the paddle's position
     * @param y The y coordinate of the paddle's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the paddle's x position
     * 
     * @return float The x coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Get the paddle's y position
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
    static constexpr float WIDTH_ = 100.0f;
    static constexpr float HEIGHT_ = 20.0f;
};

#endif // PADDLE_H