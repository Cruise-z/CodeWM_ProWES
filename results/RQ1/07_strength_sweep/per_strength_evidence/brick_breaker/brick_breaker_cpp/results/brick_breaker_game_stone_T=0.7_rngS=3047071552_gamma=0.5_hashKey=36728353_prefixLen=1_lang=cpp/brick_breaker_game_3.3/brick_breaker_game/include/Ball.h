#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class manages the ball's position, velocity, and movement
 * within the game space.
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
     * @brief Move the ball based on its current velocity
     * 
     * Updates the ball's position according to its velocity vector
     * 
     * @return bool True if movement was successful, false otherwise
     */
    bool move();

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
     * @brief Set the position of the ball
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the velocity of the ball
     * 
     * @param vx The new x velocity
     * @param vy The new y velocity
     */
    void setVelocity(float vx, float vy);

    /**
     * @brief Reverse the x velocity of the ball
     * 
     * Used for wall or paddle bounces
     */
    void reverseXVelocity();

    /**
     * @brief Reverse the y velocity of the ball
     * 
     * Used for wall or paddle bounces
     */
    void reverseYVelocity();

private:
    // Ball properties
    float x_;       ///< Current x position
    float y_;       ///< Current y position
    float vx_;      ///< Velocity in x direction
    float vy_;      ///< Velocity in y direction
};

#endif // BALL_H