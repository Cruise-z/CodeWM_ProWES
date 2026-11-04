#ifndef BALL_H
#define BALL_H

/**
 * @file Ball.h
 * @brief Header file for the Ball class that represents the ball in the Pong game.
 */

/**
 * @class Ball
 * @brief Represents the ball entity in the Pong game.
 * 
 * This class encapsulates the state and behavior of the ball,
 * including its position, velocity, and movement logic.
 */
class Ball {
private:
    float x_;          ///< X coordinate of the ball's position
    float y_;          ///< Y coordinate of the ball's position
    float dx_;         ///< Velocity in X direction
    float dy_;         ///< Velocity in Y direction
    float speed_;      ///< Speed of the ball movement

public:
    /**
     * @brief Construct a new Ball object with default parameters.
     */
    Ball();

    /**
     * @brief Destroy the Ball object.
     */
    ~Ball() = default;

    /**
     * @brief Move the ball according to its current velocity.
     * 
     * Updates the ball's position based on its velocity.
     */
    void move();

    /**
     * @brief Get the current X position of the ball.
     * 
     * @return float The X coordinate of the ball
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the ball.
     * 
     * @return float The Y coordinate of the ball
     */
    float getY() const;

    /**
     * @brief Set the X position of the ball.
     * 
     * @param x The new X coordinate
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the ball.
     * 
     * @param y The new Y coordinate
     */
    void setY(float y);

    /**
     * @brief Get the velocity in X direction.
     * 
     * @return float The X velocity
     */
    float getDx() const;

    /**
     * @brief Get the velocity in Y direction.
     * 
     * @return float The Y velocity
     */
    float getDy() const;

    /**
     * @brief Set the velocity in X direction.
     * 
     * @param dx The new X velocity
     */
    void setDx(float dx);

    /**
     * @brief Set the velocity in Y direction.
     * 
     * @param dy The new Y velocity
     */
    void setDy(float dy);

    /**
     * @brief Reset the ball to its initial position and velocity.
     */
    void reset();
};

#endif // BALL_H