#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * The Ball class handles the ball's position, velocity, and movement
 * within the game environment.
 */
class Ball {
private:
    float x_;     ///< X coordinate of the ball's position
    float y_;     ///< Y coordinate of the ball's position
    float dx_;    ///< X component of the ball's velocity
    float dy_;    ///< Y component of the ball's velocity
    float radius_;///< Radius of the ball

public:
    /**
     * @brief Construct a new Ball object
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param dx Initial X velocity
     * @param dy Initial Y velocity
     * @param radius Ball radius
     */
    Ball(float x = 0.0f, float y = 0.0f, float dx = 0.0f, float dy = 0.0f, float radius = 10.0f);

    /**
     * @brief Get the current X position
     * 
     * @return float X position
     */
    float getX() const;

    /**
     * @brief Get the current Y position
     * 
     * @return float Y position
     */
    float getY() const;

    /**
     * @brief Get the X velocity
     * 
     * @return float X velocity
     */
    float getDX() const;

    /**
     * @brief Get the Y velocity
     * 
     * @return float Y velocity
     */
    float getDY() const;

    /**
     * @brief Get the ball radius
     * 
     * @return float Ball radius
     */
    float getRadius() const;

    /**
     * @brief Set the ball's position
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the ball's velocity
     * 
     * @param dx New X velocity
     * @param dy New Y velocity
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Move the ball based on its velocity
     * 
     * Updates the ball's position according to its current velocity.
     * This method should be called each frame to animate the ball.
     */
    void move();
};

#endif // BALL_H