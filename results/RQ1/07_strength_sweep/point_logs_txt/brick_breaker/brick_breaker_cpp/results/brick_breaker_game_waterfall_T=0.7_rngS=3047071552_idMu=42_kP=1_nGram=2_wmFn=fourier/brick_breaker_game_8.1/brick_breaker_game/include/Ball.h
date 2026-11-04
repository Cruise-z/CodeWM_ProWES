/*
 * Ball.h
 *
 * Header file for the Ball class which represents the game ball.
 * This class handles the ball's position, velocity, and movement.
 */

#ifndef BALL_H
#define BALL_H

/**
 * @brief Class representing the game ball.
 *
 * The Ball class manages the ball's position, velocity, and movement logic
 * within the Pong game.
 */
class Ball {
private:
    float x_;      ///< X coordinate of the ball's position
    float y_;      ///< Y coordinate of the ball's position
    float dx_;     ///< Velocity in X direction
    float dy_;     ///< Velocity in Y direction

public:
    /**
     * @brief Construct a new Ball object at the specified position with zero velocity.
     *
     * @param x Initial X position
     * @param y Initial Y position
     */
    explicit Ball(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Construct a new Ball object at the specified position with specified velocity.
     *
     * @param x Initial X position
     * @param y Initial Y position
     * @param dx Velocity in X direction
     * @param dy Velocity in Y direction
     */
    Ball(float x, float y, float dx, float dy);

    /**
     * @brief Move the ball according to its current velocity.
     *
     * Updates the ball's position based on its velocity.
     */
    void move();

    /**
     * @brief Get the current X position of the ball.
     *
     * @return float X position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the ball.
     *
     * @return float Y position
     */
    float getY() const;

    /**
     * @brief Get the X velocity of the ball.
     *
     * @return float X velocity
     */
    float getDx() const;

    /**
     * @brief Get the Y velocity of the ball.
     *
     * @return float Y velocity
     */
    float getDy() const;

    /**
     * @brief Set the X position of the ball.
     *
     * @param x New X position
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the ball.
     *
     * @param y New Y position
     */
    void setY(float y);

    /**
     * @brief Set the X velocity of the ball.
     *
     * @param dx New X velocity
     */
    void setDx(float dx);

    /**
     * @brief Set the Y velocity of the ball.
     *
     * @param dy New Y velocity
     */
    void setDy(float dy);
};

#endif // BALL_H