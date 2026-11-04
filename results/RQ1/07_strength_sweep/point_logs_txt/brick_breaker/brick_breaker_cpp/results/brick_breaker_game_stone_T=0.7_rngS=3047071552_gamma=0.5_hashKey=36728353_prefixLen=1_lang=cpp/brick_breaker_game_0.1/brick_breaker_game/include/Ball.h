#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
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
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Get the ball's x position
     * 
     * @return float The x coordinate of the ball's position
     */
    float getX() const;

    /**
     * @brief Get the ball's y position
     * 
     * @return float The y coordinate of the ball's position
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
     * @brief Get the ball's x velocity
     * 
     * @return float The velocity in the x direction
     */
    float getVelocityX() const;

    /**
     * @brief Get the ball's y velocity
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
    void reverseXVelocity();

    /**
     * @brief Reverse the ball's vertical velocity
     * 
     * This is typically called when the ball hits a wall or the ceiling/floor.
     */
    void reverseYVelocity();

private:
    // Ball position
    float x_;
    float y_;

    // Ball velocity
    float velocity_x_;
    float velocity_y_;
};

#endif // BALL_H