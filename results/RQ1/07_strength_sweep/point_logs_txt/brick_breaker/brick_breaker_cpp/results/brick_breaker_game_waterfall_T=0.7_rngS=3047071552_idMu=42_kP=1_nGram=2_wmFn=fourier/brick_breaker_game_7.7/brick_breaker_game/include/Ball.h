#ifndef BALL_H
#define BALL_H

/**
 * @brief Ball class represents the ball in the Pong game.
 * It handles the ball's position, velocity, and movement.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object with default position and velocity.
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Move the ball according to its current velocity.
     * 
     * This method updates the ball's position based on its velocity.
     */
    void move();

    /**
     * @brief Get the current x position of the ball.
     * 
     * @return float The x coordinate of the ball.
     */
    float getX() const;

    /**
     * @brief Get the current y position of the ball.
     * 
     * @return float The y coordinate of the ball.
     */
    float getY() const;

    /**
     * @brief Set the position of the ball.
     * 
     * @param x The new x coordinate.
     * @param y The new y coordinate.
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the current velocity in x direction.
     * 
     * @return float The x velocity.
     */
    float getVelocityX() const;

    /**
     * @brief Get the current velocity in y direction.
     * 
     * @return float The y velocity.
     */
    float getVelocityY() const;

    /**
     * @brief Set the velocity of the ball.
     * 
     * @param vx The new x velocity.
     * @param vy The new y velocity.
     */
    void setVelocity(float vx, float vy);

    /**
     * @brief Reverse the x velocity of the ball (bounce off walls or paddle).
     */
    void reverseXVelocity();

    /**
     * @brief Reverse the y velocity of the ball (bounce off ceiling or bricks).
     */
    void reverseYVelocity();

private:
    // Ball properties
    float x_;          /**< Current x position */
    float y_;          /**< Current y position */
    float velocity_x_; /**< Velocity in x direction */
    float velocity_y_; /**< Velocity in y direction */
};

#endif // BALL_H