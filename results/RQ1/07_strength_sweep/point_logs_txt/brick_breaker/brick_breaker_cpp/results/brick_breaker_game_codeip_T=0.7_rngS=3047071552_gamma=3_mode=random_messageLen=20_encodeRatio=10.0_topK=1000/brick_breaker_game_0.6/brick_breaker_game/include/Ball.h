#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * This class encapsulates the properties and behavior of the game ball,
 * including its position, velocity, and movement logic.
 */
class Ball {
private:
    float x_;      ///< X coordinate of the ball's position
    float y_;      ///< Y coordinate of the ball's position
    float vx_;     ///< X velocity of the ball
    float vy_;     ///< Y velocity of the ball
    float radius_; ///< Radius of the ball

public:
    /**
     * @brief Construct a new Ball object with default parameters
     * 
     * Creates a ball with default position at (0, 0), zero velocity,
     * and a radius of 10.0f.
     */
    Ball();

    /**
     * @brief Construct a new Ball object with custom parameters
     * 
     * @param x Initial x position
     * @param y Initial y position
     * @param vx Initial x velocity
     * @param vy Initial y velocity
     * @param radius Ball radius
     */
    Ball(float x, float y, float vx, float vy, float radius);

    /**
     * @brief Get the current x position of the ball
     * 
     * @return float The x coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y position of the ball
     * 
     * @return float The y coordinate
     */
    float getY() const;

    /**
     * @brief Get the x velocity of the ball
     * 
     * @return float The x velocity
     */
    float getVx() const;

    /**
     * @brief Get the y velocity of the ball
     * 
     * @return float The y velocity
     */
    float getVy() const;

    /**
     * @brief Get the radius of the ball
     * 
     * @return float The ball radius
     */
    float getRadius() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x New x position
     * @param y New y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the velocity of the ball
     * 
     * @param vx New x velocity
     * @param vy New y velocity
     */
    void setVelocity(float vx, float vy);

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Reverse the ball's horizontal velocity
     * 
     * Changes the direction of the ball along the x-axis.
     */
    void reverseX();

    /**
     * @brief Reverse the ball's vertical velocity
     * 
     * Changes the direction of the ball along the y-axis.
     */
    void reverseY();
};

#endif // BALL_H