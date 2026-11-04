#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class manages the ball's position, velocity, and movement behavior
 * within the game environment.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object with default position and velocity
     * 
     * Initializes the ball at position (0, 0) with zero velocity
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     * 
     * Cleans up any resources managed by the ball.
     */
    ~Ball();

    /**
     * @brief Get the current x-coordinate of the ball
     * 
     * @return float The x-position of the ball
     */
    float getX() const;

    /**
     * @brief Get the current y-coordinate of the ball
     * 
     * @return float The y-position of the ball
     */
    float getY() const;

    /**
     * @brief Get the ball's horizontal velocity
     * 
     * @return float The velocity in the x-direction
     */
    float getVelocityX() const;

    /**
     * @brief Get the ball's vertical velocity
     * 
     * @return float The velocity in the y-direction
     */
    float getVelocityY() const;

    /**
     * @brief Set the ball's position
     * 
     * @param x New x-coordinate
     * @param y New y-coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the ball's velocity
     * 
     * @param vx New velocity in x-direction
     * @param vy New velocity in y-direction
     */
    void setVelocity(float vx, float vy);

    /**
     * @brief Update the ball's position based on its velocity
     * 
     * This method should be called each frame to move the ball according to
     * its current velocity.
     */
    void move();

    /**
     * @brief Reverse the ball's horizontal velocity
     * 
     * Used when the ball collides with vertical boundaries or paddles
     */
    void reverseXVelocity();

    /**
     * @brief Reverse the ball's vertical velocity
     * 
     * Used when the ball collides with horizontal boundaries or bricks
     */
    void reverseYVelocity();

private:
    // Ball properties
    float x_;           /**< Current x-coordinate */
    float y_;           /**< Current y-coordinate */
    float velocity_x_;  /**< Horizontal velocity */
    float velocity_y_;  /**< Vertical velocity */
};

#endif // BALL_H