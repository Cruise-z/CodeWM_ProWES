#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game.
 * 
 * This class encapsulates the ball's position, velocity, and size.
 * It provides methods for moving the ball and accessing its properties.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object with default properties.
     * 
     * Initializes the ball with default position (0, 0), velocity (0, 0),
     * and size (10x10).
     */
    Ball();

    /**
     * @brief Construct a new Ball object with specified properties.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Velocity in x direction
     * @param dy Velocity in y direction
     * @param width Width of the ball
     * @param height Height of the ball
     */
    Ball(float x, float y, float dx, float dy, float width = 10.0f, float height = 10.0f);

    /**
     * @brief Move the ball according to its velocity.
     * 
     * Updates the ball's position based on its current velocity.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Get the current x coordinate of the ball.
     * 
     * @return float The x coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate of the ball.
     * 
     * @return float The y coordinate
     */
    float getY() const;

    /**
     * @brief Get the velocity in x direction.
     * 
     * @return float The x velocity
     */
    float getDX() const;

    /**
     * @brief Get the velocity in y direction.
     * 
     * @return float The y velocity
     */
    float getDY() const;

    /**
     * @brief Get the width of the ball.
     * 
     * @return float The width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the ball.
     * 
     * @return float The height
     */
    float getHeight() const;

    /**
     * @brief Set the position of the ball.
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the velocity of the ball.
     * 
     * @param dx New x velocity
     * @param dy New y velocity
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Reverse the x velocity (bounce off walls or paddles).
     */
    void reverseDX();

    /**
     * @brief Reverse the y velocity (bounce off walls or bricks).
     */
    void reverseDY();

private:
    float x_;      ///< Current x coordinate
    float y_;      ///< Current y coordinate
    float dx_;     ///< Velocity in x direction
    float dy_;     ///< Velocity in y direction
    float width_;  ///< Width of the ball
    float height_; ///< Height of the ball
};

#endif // BALL_H