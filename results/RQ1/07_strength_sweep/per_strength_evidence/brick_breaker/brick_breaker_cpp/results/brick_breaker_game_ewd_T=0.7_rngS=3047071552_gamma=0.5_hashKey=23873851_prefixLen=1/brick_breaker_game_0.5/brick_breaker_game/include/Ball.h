#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class handles the ball's position, velocity, and movement logic.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball at the center of the screen with zero velocity
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Move the ball according to its current velocity
     * 
     * Updates the ball's position based on its velocity vector
     */
    void move();

    /**
     * @brief Get the current x position of the ball
     * 
     * @return float The x coordinate of the ball's center
     */
    float getX() const;

    /**
     * @brief Get the current y position of the ball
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
     * @param vx The new horizontal velocity
     * @param vy The new vertical velocity
     */
    void setVelocity(float vx, float vy);

    /**
     * @brief Reverse the ball's horizontal velocity
     * 
     * Used when the ball hits a wall or paddle
     */
    void reverseVelocityX();

    /**
     * @brief Reverse the ball's vertical velocity
     * 
     * Used when the ball hits a wall or paddle
     */
    void reverseVelocityY();

private:
    // Ball properties
    float x_;           ///< Current x position
    float y_;           ///< Current y position
    float velocity_x_;  ///< Horizontal velocity
    float velocity_y_;  ///< Vertical velocity
    static constexpr float kDefaultSpeed_ = 2.0f;  ///< Default ball speed
    static constexpr float kRadius_ = 10.0f;       ///< Ball radius for collision detection
};

#endif // BALL_H