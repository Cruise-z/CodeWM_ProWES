#ifndef BALL_H
#define BALL_H

/**
 * @file Ball.h
 * @brief Header file for the Ball class that represents the ball in the Pong game.
 * 
 * This file declares the Ball class which handles the ball's position, velocity,
 * and movement within the game space.
 */

/**
 * @class Ball
 * @brief Represents the ball entity in the Pong game.
 * 
 * The Ball class manages the ball's properties such as position and velocity,
 * and provides methods for updating its state during gameplay.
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
     * Updates the ball's position based on its velocity components.
     * 
     * @return void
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
     * @param x New X coordinate
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the ball.
     * 
     * @param y New Y coordinate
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
     * @param dx New X velocity
     */
    void setDx(float dx);

    /**
     * @brief Set the velocity in Y direction.
     * 
     * @param dy New Y velocity
     */
    void setDy(float dy);

    /**
     * @brief Get the speed of the ball.
     * 
     * @return float The ball's speed
     */
    float getSpeed() const;

    /**
     * @brief Set the speed of the ball.
     * 
     * @param speed New speed value
     */
    void setSpeed(float speed);
};

#endif // BALL_H