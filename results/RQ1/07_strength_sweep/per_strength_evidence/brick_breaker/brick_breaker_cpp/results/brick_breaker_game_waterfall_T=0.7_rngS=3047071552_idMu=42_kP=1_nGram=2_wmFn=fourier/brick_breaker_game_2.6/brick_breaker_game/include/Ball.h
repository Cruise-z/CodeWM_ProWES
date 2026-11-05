#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class encapsulates the state and behavior of the game ball,
 * including its position, velocity, and movement logic.
 */
class Ball {
private:
    float x_;     ///< X coordinate of the ball's position
    float y_;     ///< Y coordinate of the ball's position
    float dx_;    ///< Velocity in X direction
    float dy_;    ///< Velocity in Y direction
    float radius_;///< Radius of the ball

public:
    /**
     * @brief Construct a new Ball object with default parameters
     * 
     * Initializes the ball with default position at center (0, 0),
     * zero velocity, and a radius of 10.0f.
     */
    Ball();

    /**
     * @brief Construct a new Ball object with custom parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param dx Initial velocity in X direction
     * @param dy Initial velocity in Y direction
     * @param radius Size of the ball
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
     * @brief Get the velocity in X direction
     * 
     * @return float X velocity
     */
    float getDx() const;

    /**
     * @brief Get the velocity in Y direction
     * 
     * @return float Y velocity
     */
    float getDy() const;

    /**
     * @brief Get the radius of the ball
     * 
     * @return float Ball radius
     */
    float getRadius() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x New X position
     * @param y New Y position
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
};

#endif // BALL_H