#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * The Ball class handles the ball's position, velocity, and movement
 * within the game environment.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball with default position and velocity
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Move the ball based on its current velocity
     * 
     * Updates the ball's position according to its velocity vector.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Get the current x position of the ball
     * 
     * @return float The x coordinate of the ball's position
     */
    float getX() const;

    /**
     * @brief Get the current y position of the ball
     * 
     * @return float The y coordinate of the ball's position
     */
    float getY() const;

    /**
     * @brief Get the current x velocity of the ball
     * 
     * @return float The x component of the ball's velocity
     */
    float getVelocityX() const;

    /**
     * @brief Get the current y velocity of the ball
     * 
     * @return float The y component of the ball's velocity
     */
    float getVelocityY() const;

    /**
     * @brief Set the x position of the ball
     * 
     * @param x The new x coordinate for the ball
     */
    void setX(float x);

    /**
     * @brief Set the y position of the ball
     * 
     * @param y The new y coordinate for the ball
     */
    void setY(float y);

    /**
     * @brief Set the x velocity of the ball
     * 
     * @param vx The new x velocity for the ball
     */
    void setVelocityX(float vx);

    /**
     * @brief Set the y velocity of the ball
     * 
     * @param vy The new y velocity for the ball
     */
    void setVelocityY(float vy);

    /**
     * @brief Reverse the ball's horizontal velocity
     * 
     * This is typically used when the ball collides with a vertical surface
     */
    void reverseXVelocity();

    /**
     * @brief Reverse the ball's vertical velocity
     * 
     * This is typically used when the ball collides with a horizontal surface
     */
    void reverseYVelocity();

private:
    // Ball properties
    float x_;          ///< Current x position
    float y_;          ///< Current y position
    float velocity_x_; ///< Horizontal velocity
    float velocity_y_; ///< Vertical velocity
};

#endif // BALL_H