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
     * Initializes the ball at the center of the screen with zero velocity.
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
     * @brief Get the ball's current x position
     * 
     * @return float The x coordinate of the ball's center
     */
    float getX() const;

    /**
     * @brief Get the ball's current y position
     * 
     * @return float The y coordinate of the ball's center
     */
    float getY() const;

    /**
     * @brief Set the ball's position
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the ball's horizontal velocity
     * 
     * @return float The velocity in the x direction
     */
    float getVelocityX() const;

    /**
     * @brief Get the ball's vertical velocity
     * 
     * @return float The velocity in the y direction
     */
    float getVelocityY() const;

    /**
     * @brief Set the ball's velocity
     * 
     * @param vx The new velocity in the x direction
     * @param vy The new velocity in the y direction
     */
    void setVelocity(float vx, float vy);

    /**
     * @brief Reverse the ball's horizontal velocity
     * 
     * This is typically called when the ball hits a wall or paddle.
     */
    void reverseVelocityX();

    /**
     * @brief Reverse the ball's vertical velocity
     * 
     * This is typically called when the ball hits a wall or paddle.
     */
    void reverseVelocityY();

private:
    // Ball properties
    float x_;       //!< Current x position
    float y_;       //!< Current y position
    float vx_;      //!< Velocity in x direction
    float vy_;      //!< Velocity in y direction
    static const float kDefaultSpeed;  //!< Default speed multiplier
    static const float kRadius;        //!< Radius of the ball
};

#endif // BALL_H