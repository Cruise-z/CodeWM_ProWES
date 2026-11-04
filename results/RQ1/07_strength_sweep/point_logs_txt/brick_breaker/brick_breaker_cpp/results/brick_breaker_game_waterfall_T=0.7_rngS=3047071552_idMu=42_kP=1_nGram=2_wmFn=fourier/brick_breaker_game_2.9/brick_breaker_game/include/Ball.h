#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball entity in the game
 * 
 * The Ball class manages the ball's position, velocity, and movement
 * within the game space. It encapsulates the ball's physical properties
 * and provides methods for updating its state.
 */
class Ball {
private:
    float x_;         ///< X coordinate of the ball's position
    float y_;         ///< Y coordinate of the ball's position
    float dx_;        ///< Velocity in X direction
    float dy_;        ///< Velocity in Y direction
    float radius_;    ///< Radius of the ball

public:
    /**
     * @brief Construct a new Ball object with default parameters
     * 
     * Initializes the ball with default position at center (0, 0),
     * zero velocity, and a radius of 10 units.
     */
    Ball();

    /**
     * @brief Construct a new Ball object with specified parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param dx Initial velocity in X direction
     * @param dy Initial velocity in Y direction
     * @param radius Ball radius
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
     * @brief Get the X velocity of the ball
     * 
     * @return float Velocity in X direction
     */
    float getDx() const;

    /**
     * @brief Get the Y velocity of the ball
     * 
     * @return float Velocity in Y direction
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