#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Paddle entity class
 * 
 * Represents the paddle in the game with position and movement behavior.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object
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
     * 
     * @return void
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it rightward.
     * 
     * @return void
     */
    void moveRight();

    /**
     * @brief Set the paddle's position
     * 
     * @param x X coordinate of the paddle's position
     * @param y Y coordinate of the paddle's position
     * @return void
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the paddle's x position
     * 
     * @return float X coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Get the paddle's y position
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
    // Paddle position
    float x_;
    float y_;
    
    // Paddle dimensions
    static constexpr float width_ = 100.0f;
    static constexpr float height_ = 20.0f;
};

#endif // PADDLE_H