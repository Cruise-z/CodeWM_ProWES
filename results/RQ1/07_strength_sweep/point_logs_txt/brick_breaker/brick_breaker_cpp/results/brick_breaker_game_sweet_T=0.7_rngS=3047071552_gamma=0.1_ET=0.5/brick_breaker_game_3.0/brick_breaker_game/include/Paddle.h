#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class manages the paddle's position and movement behavior
 * within the game space.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle with default position and size.
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle up
     * 
     * Updates the paddle's position to move it upward within the game bounds.
     */
    void moveUp();

    /**
     * @brief Move the paddle down
     * 
     * Updates the paddle's position to move it downward within the game bounds.
     */
    void moveDown();

    /**
     * @brief Set the paddle's position
     * 
     * @param x The x-coordinate of the paddle's position
     * @param y The y-coordinate of the paddle's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the paddle's current x-position
     * 
     * @return float The x-coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Get the paddle's current y-position
     * 
     * @return float The y-coordinate of the paddle's position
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
    static const float kWidth;
    static const float kHeight;
    
    // Movement speed
    static const float kSpeed;
};

#endif // PADDLE_H