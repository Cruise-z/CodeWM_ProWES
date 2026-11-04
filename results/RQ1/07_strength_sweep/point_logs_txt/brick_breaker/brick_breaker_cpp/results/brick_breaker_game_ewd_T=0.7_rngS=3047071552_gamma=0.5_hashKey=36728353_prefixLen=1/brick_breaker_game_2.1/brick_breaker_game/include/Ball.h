#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * The Ball class handles the ball's position, velocity, and movement
 * within the game environment.
 */
class Ball {
private:
    float x_;     ///< X coordinate of the ball's center
    float y_;     ///< Y coordinate of the ball's center
    float dx_;    ///< Velocity in x direction
    float dy_;    ///< Velocity in y direction
    float radius_;///< Radius of the ball

public:
    /**
     * @brief Construct a new Ball object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Initial velocity in x direction
     * @param dy Initial velocity in y direction
     * @param radius Ball radius (default: 10.0f)
     */
    Ball(float x, float y, float dx, float dy, float radius = 10.0f);

    /**
     * @brief Move the ball based on its current velocity
     * 
     * Updates the ball's position according to its velocity components.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Get the current x coordinate
     * 
     * @return float X coordinate of the ball's center
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate
     * 
     * @return float Y coordinate of the ball's center
     */
    float getY() const;

    /**
     * @brief Get the x velocity
     * 
     * @return float Velocity in x direction
     */
    float getDX() const;

    /**
     * @brief Get the y velocity
     * 
     * @return float Velocity in y direction
     */
    float getDY() const;

    /**
     * @brief Get the ball radius
     * 
     * @return float Ball radius
     */
    float getRadius() const;

    /**
     * @brief Set the x velocity
     * 
     * @param dx New velocity in x direction
     */
    void setDX(float dx);

    /**
     * @brief Set the y velocity
     * 
     * @param dy New velocity in y direction
     */
    void setDY(float dy);
};

#endif // BALL_H