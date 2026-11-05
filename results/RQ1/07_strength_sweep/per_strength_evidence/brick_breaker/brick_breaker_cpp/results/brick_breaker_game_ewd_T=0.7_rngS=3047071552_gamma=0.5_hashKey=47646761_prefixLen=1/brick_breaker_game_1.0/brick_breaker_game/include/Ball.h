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
     * @param x Initial x position
     * @param y Initial y position
     * @param dx Horizontal velocity
     * @param dy Vertical velocity
     */
    Ball(float x, float y, float dx, float dy);

    /**
     * @brief Destroy the Ball object
     */
    ~Ball() = default;

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     */
    void move();

    /**
     * @brief Get the current x position of the ball
     * 
     * @return float The x position
     */
    float get_x() const;

    /**
     * @brief Get the current y position of the ball
     * 
     * @return float The y position
     */
    float get_y() const;

    /**
     * @brief Get the horizontal velocity of the ball
     * 
     * @return float The horizontal velocity
     */
    float get_dx() const;

    /**
     * @brief Get the vertical velocity of the ball
     * 
     * @return float The vertical velocity
     */
    float get_dy() const;

    /**
     * @brief Set the horizontal velocity of the ball
     * 
     * @param dx New horizontal velocity
     */
    void set_dx(float dx);

    /**
     * @brief Set the vertical velocity of the ball
     * 
     * @param dy New vertical velocity
     */
    void set_dy(float dy);

private:
    float x_;     ///< Current x position
    float y_;     ///< Current y position
    float dx_;    ///< Horizontal velocity
    float dy_;    ///< Vertical velocity
};

#endif // BALL_H