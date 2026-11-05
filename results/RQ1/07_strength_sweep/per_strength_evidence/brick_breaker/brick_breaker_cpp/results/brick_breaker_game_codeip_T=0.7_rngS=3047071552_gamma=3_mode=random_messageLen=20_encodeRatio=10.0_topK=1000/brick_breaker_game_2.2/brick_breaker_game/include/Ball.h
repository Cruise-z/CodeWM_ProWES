#ifndef BALL_H
#define BALL_H

/**
 * @brief Ball class represents the game ball entity.
 * 
 * This class encapsulates the properties and behavior of the ball in the game,
 * including position, velocity, and movement logic.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object
     * 
     * @param x Initial x coordinate of the ball
     * @param y Initial y coordinate of the ball
     * @param dx Horizontal velocity of the ball
     * @param dy Vertical velocity of the ball
     */
    Ball(float x = 0.0f, float y = 0.0f, float dx = 0.0f, float dy = 0.0f);

    /**
     * @brief Destroy the Ball object
     */
    ~Ball() = default;

    /**
     * @brief Get the current x coordinate of the ball
     * 
     * @return float X coordinate of the ball
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate of the ball
     * 
     * @return float Y coordinate of the ball
     */
    float getY() const;

    /**
     * @brief Get the horizontal velocity of the ball
     * 
     * @return float Horizontal velocity
     */
    float getDX() const;

    /**
     * @brief Get the vertical velocity of the ball
     * 
     * @return float Vertical velocity
     */
    float getDY() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the velocity of the ball
     * 
     * @param dx New horizontal velocity
     * @param dy New vertical velocity
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Move the ball according to its velocity
     * 
     * This method updates the ball's position based on its current velocity.
     */
    void move();

private:
    float x_;   ///< Current x coordinate
    float y_;   ///< Current y coordinate
    float dx_;  ///< Horizontal velocity
    float dy_;  ///< Vertical velocity
};

#endif // BALL_H