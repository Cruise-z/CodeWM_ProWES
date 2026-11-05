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
     * Updates the ball's position according to its velocity vector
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
     * @brief Get the ball's x velocity
     * 
     * @return float The x component of the ball's velocity
     */
    float getVelocityX() const;

    /**
     * @brief Get the ball's y velocity
     * 
     * @return float The y component of the ball's velocity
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
     * @param vx The new x velocity
     * @param vy The new y velocity
     */
    void setVelocity(float vx, float vy);

    /**
     * @brief Reverse the ball's horizontal velocity
     * 
     * Changes the direction of the ball along the x-axis
     */
    void reverseXVelocity();

    /**
     * @brief Reverse the ball's vertical velocity
     * 
     * Changes the direction of the ball along the y-axis
     */
    void reverseYVelocity();

private:
    // Ball properties
    float x_;        ///< Current x position
    float y_;        ///< Current y position
    float vx_;       ///< Velocity in x direction
    float vy_;       ///< Velocity in y direction
};

#endif // BALL_H