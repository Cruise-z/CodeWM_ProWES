#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * This class encapsulates the ball's position, velocity, and size.
 * It provides methods for moving the ball and retrieving its properties.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Horizontal velocity
     * @param dy Vertical velocity
     * @param width Width of the ball
     * @param height Height of the ball
     */
    Ball(float x, float y, float dx, float dy, float width = 10.0f, float height = 10.0f);

    /**
     * @brief Destroy the Ball object
     */
    ~Ball() = default;

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Get the current x coordinate
     * 
     * @return float The x coordinate of the ball's center
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate
     * 
     * @return float The y coordinate of the ball's center
     */
    float getY() const;

    /**
     * @brief Get the horizontal velocity
     * 
     * @return float The horizontal velocity of the ball
     */
    float getDx() const;

    /**
     * @brief Get the vertical velocity
     * 
     * @return float The vertical velocity of the ball
     */
    float getDy() const;

    /**
     * @brief Get the width of the ball
     * 
     * @return float The width of the ball
     */
    float getWidth() const;

    /**
     * @brief Get the height of the ball
     * 
     * @return float The height of the ball
     */
    float getHeight() const;

    /**
     * @brief Set the horizontal velocity
     * 
     * @param dx New horizontal velocity
     */
    void setDx(float dx);

    /**
     * @brief Set the vertical velocity
     * 
     * @param dy New vertical velocity
     */
    void setDy(float dy);

private:
    float x_;      ///< Current x coordinate
    float y_;      ///< Current y coordinate
    float dx_;     ///< Horizontal velocity
    float dy_;     ///< Vertical velocity
    float width_;  ///< Width of the ball
    float height_; ///< Height of the ball
};

#endif // BALL_H