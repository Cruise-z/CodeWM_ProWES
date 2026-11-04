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
     * @brief Construct a new Ball object with default parameters
     */
    Ball();

    /**
     * @brief Construct a new Ball object with specified initial position and velocity
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Velocity in x direction
     * @param dy Velocity in y direction
     */
    Ball(float x, float y, float dx, float dy);

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Get the current x coordinate of the ball
     * 
     * @return float The x coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate of the ball
     * 
     * @return float The y coordinate
     */
    float getY() const;

    /**
     * @brief Get the x velocity of the ball
     * 
     * @return float The velocity in x direction
     */
    float getDx() const;

    /**
     * @brief Get the y velocity of the ball
     * 
     * @return float The velocity in y direction
     */
    float getDy() const;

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
     * @param dx New velocity in x direction
     * @param dy New velocity in y direction
     */
    void setVelocity(float dx, float dy);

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

private:
    // Ball properties
    float x_;      ///< Current x coordinate
    float y_;      ///< Current y coordinate
    float dx_;     ///< Velocity in x direction
    float dy_;     ///< Velocity in y direction
    float width_;  ///< Width of the ball
    float height_; ///< Height of the ball
};

#endif // BALL_H