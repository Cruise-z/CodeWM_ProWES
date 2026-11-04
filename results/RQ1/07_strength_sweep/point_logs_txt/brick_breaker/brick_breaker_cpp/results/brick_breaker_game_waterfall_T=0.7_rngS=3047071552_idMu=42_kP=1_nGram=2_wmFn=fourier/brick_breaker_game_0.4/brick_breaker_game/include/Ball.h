#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class encapsulates the ball's properties and behavior,
 * including position, velocity, and movement logic.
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
     * @brief Move the ball according to its current velocity
     * 
     * This method updates the ball's position based on its velocity
     * and handles boundary collisions.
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
     * @param dx The change in x-position per frame
     * @param dy The change in y-position per frame
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Get the ball's horizontal velocity
     * 
     * @return float The horizontal velocity
     */
    float getDx() const;

    /**
     * @brief Get the ball's vertical velocity
     * 
     * @return float The vertical velocity
     */
    float getDy() const;

    /**
     * @brief Reverse the ball's horizontal velocity
     * 
     * This is typically called when the ball hits a paddle or wall
     */
    void reverseX();

    /**
     * @brief Reverse the ball's vertical velocity
     * 
     * This is typically called when the ball hits the top or bottom wall
     */
    void reverseY();

private:
    // Ball position
    float x_;
    float y_;
    
    // Ball velocity
    float dx_;
    float dy_;
};

#endif // BALL_H