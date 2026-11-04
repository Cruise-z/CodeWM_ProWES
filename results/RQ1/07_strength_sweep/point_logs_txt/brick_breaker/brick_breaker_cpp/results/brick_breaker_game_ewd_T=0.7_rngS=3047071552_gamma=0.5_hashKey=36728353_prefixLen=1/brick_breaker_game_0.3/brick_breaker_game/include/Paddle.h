#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class manages the paddle's position, size, and movement logic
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
     * @brief Move the paddle based on input
     * 
     * Updates the paddle's position according to its speed and direction
     * 
     * @return void
     */
    void move();

    /**
     * @brief Set the paddle's position
     * 
     * @param x The x-coordinate of the paddle's position
     * @param y The y-coordinate of the paddle's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the paddle's x-coordinate position
     * 
     * @return float The x-coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Get the paddle's y-coordinate position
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

    /**
     * @brief Set the paddle's velocity
     * 
     * @param dx The change in x-coordinate per frame
     */
    void setVelocity(float dx);

    /**
     * @brief Get the paddle's velocity in x-direction
     * 
     * @return float The velocity in x-direction
     */
    float getVelocityX() const;

    /**
     * @brief Move the paddle up
     * 
     * @return void
     */
    void moveUp();

    /**
     * @brief Move the paddle down
     * 
     * @return void
     */
    void moveDown();

private:
    // Paddle position
    float x_;
    float y_;
    
    // Paddle dimensions
    float width_;
    float height_;
    
    // Paddle velocity
    float dx_;
};

#endif // PADDLE_H