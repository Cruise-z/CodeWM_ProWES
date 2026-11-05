#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class encapsulates the ball's position, velocity, and movement behavior.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball with default position and velocity.
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Move the ball according to its current velocity
     * 
     * Updates the ball's position based on its velocity vector.
     * This method should be called each frame to animate the ball.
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
     * @brief Get the ball's current x-position
     * 
     * @return float The x-coordinate of the ball's position
     */
    float getX() const;

    /**
     * @brief Get the ball's current y-position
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
     * @brief Get the ball's current velocity in x-direction
     * 
     * @return float The velocity in the x-direction
     */
    float getDX() const;

    /**
     * @brief Get the ball's current velocity in y-direction
     * 
     * @return float The velocity in the y-direction
     */
    float getDY() const;

    /**
     * @brief Reverse the ball's horizontal velocity
     * 
     * This is typically called when the ball hits a wall or paddle.
     */
    void reverseDX();

    /**
     * @brief Reverse the ball's vertical velocity
     * 
     * This is typically called when the ball hits a wall or paddle.
     */
    void reverseDY();

private:
    // Ball properties
    float x_;      ///< Current x-coordinate of the ball
    float y_;      ///< Current y-coordinate of the ball
    float dx_;     ///< Velocity in x-direction
    float dy_;     ///< Velocity in y-direction
    
    // Default values
    static const float kDefaultX;
    static const float kDefaultY;
    static const float kDefaultDX;
    static const float kDefaultDY;
};

#endif // BALL_H