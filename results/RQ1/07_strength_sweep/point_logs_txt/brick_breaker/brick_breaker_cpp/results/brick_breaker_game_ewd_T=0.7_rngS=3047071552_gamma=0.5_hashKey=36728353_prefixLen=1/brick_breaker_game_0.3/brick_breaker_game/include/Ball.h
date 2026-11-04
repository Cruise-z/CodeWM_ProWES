#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class manages the ball's position, velocity, and movement logic
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object with default position and velocity
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Move the ball based on its current velocity
     * 
     * Updates the ball's position according to its velocity vector
     * 
     * @return void
     */
    void move();

    /**
     * @brief Set the ball's position
     * 
     * @param x The x-coordinate of the ball's position
     * @param y The y-coordinate of the ball's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the ball's x-coordinate position
     * 
     * @return float The x-coordinate of the ball's position
     */
    float getX() const;

    /**
     * @brief Get the ball's y-coordinate position
     * 
     * @return float The y-coordinate of the ball's position
     */
    float getY() const;

    /**
     * @brief Set the ball's velocity
     * 
     * @param dx The change in x-coordinate per frame
     * @param dy The change in y-coordinate per frame
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Get the ball's velocity in x-direction
     * 
     * @return float The velocity in x-direction
     */
    float getVelocityX() const;

    /**
     * @brief Get the ball's velocity in y-direction
     * 
     * @return float The velocity in y-direction
     */
    float getVelocityY() const;

    /**
     * @brief Reverse the ball's horizontal velocity
     * 
     * @return void
     */
    void reverseXVelocity();

    /**
     * @brief Reverse the ball's vertical velocity
     * 
     * @return void
     */
    void reverseYVelocity();

private:
    // Ball position
    float x_;
    float y_;
    
    // Ball velocity
    float dx_;
    float dy_;
};

#endif // BALL_H