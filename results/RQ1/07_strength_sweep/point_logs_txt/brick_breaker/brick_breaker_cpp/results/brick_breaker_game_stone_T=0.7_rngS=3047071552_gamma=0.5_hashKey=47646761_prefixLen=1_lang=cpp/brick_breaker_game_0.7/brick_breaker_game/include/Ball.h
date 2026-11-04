#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * The Ball class handles the ball's position, velocity, and movement
 * within the game environment.
 */
class Ball {
private:
    float x_;      ///< X coordinate of the ball's position
    float y_;      ///< Y coordinate of the ball's position
    float dx_;     ///< X component of the ball's velocity
    float dy_;     ///< Y component of the ball's velocity
    float radius_; ///< Radius of the ball

public:
    /**
     * @brief Construct a new Ball object with default parameters
     * 
     * Creates a ball with default position (0, 0), zero velocity,
     * and a default radius of 10.0f.
     */
    Ball();

    /**
     * @brief Construct a new Ball object with specified parameters
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     * @param dx Initial X velocity
     * @param dy Initial Y velocity
     * @param radius Ball radius
     */
    Ball(float x, float y, float dx, float dy, float radius);

    /**
     * @brief Get the current X position of the ball
     * 
     * @return float X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the ball
     * 
     * @return float Y coordinate
     */
    float getY() const;

    /**
     * @brief Get the X velocity of the ball
     * 
     * @return float X velocity
     */
    float getDX() const;

    /**
     * @brief Get the Y velocity of the ball
     * 
     * @return float Y velocity
     */
    float getDY() const;

    /**
     * @brief Get the radius of the ball
     * 
     * @return float Radius
     */
    float getRadius() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the velocity of the ball
     * 
     * @param dx New X velocity
     * @param dy New Y velocity
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Reverse the X velocity (bounce off vertical surfaces)
     * 
     */
    void bounceX();

    /**
     * @brief Reverse the Y velocity (bounce off horizontal surfaces)
     * 
     */
    void bounceY();
};

#endif // BALL_H