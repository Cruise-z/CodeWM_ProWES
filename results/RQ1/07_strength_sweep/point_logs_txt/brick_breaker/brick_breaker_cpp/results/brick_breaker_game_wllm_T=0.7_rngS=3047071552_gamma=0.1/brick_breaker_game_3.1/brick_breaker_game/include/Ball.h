#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class manages the ball's position, velocity, and movement logic.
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
     * @brief Get the ball's x position
     * 
     * @return float The x coordinate of the ball's center
     */
    float getX() const;

    /**
     * @brief Get the ball's y position
     * 
     * @return float The y coordinate of the ball's center
     */
    float getY() const;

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
     * @brief Set the ball's position
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the ball's velocity
     * 
     * @param vx The new velocity in the x direction
     * @param vy The new velocity in the y direction
     */
    void setVelocity(float vx, float vy);

    /**
     * @brief Reverse the ball's horizontal velocity (bounce off walls)
     * 
     * This is typically called when the ball hits the left or right wall.
     */
    void reverseHorizontalVelocity();

    /**
     * @brief Reverse the ball's vertical velocity (bounce off ceiling/floor)
     * 
     * This is typically called when the ball hits the top or bottom wall.
     */
    void reverseVerticalVelocity();

private:
    // Ball properties
    float x_;          ///< X coordinate of the ball's center
    float y_;          ///< Y coordinate of the ball's center
    float velocity_x_; ///< Horizontal velocity
    float velocity_y_; ///< Vertical velocity
    static constexpr float default_x_ = 400.0f;  ///< Default x position
    static constexpr float default_y_ = 300.0f;  ///< Default y position
    static constexpr float default_velocity_x_ = 2.0f; ///< Default horizontal velocity
    static constexpr float default_velocity_y_ = 2.0f; ///< Default vertical velocity
};

#endif // BALL_H