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
    float vx_;         ///< Velocity in X direction
    float vy_;         ///< Velocity in Y direction
    float speed_;      ///< Current speed of the ball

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
     * 
     * @return void
     */
    void move();

    /**
     * @brief Get the current X position of the ball.
     * 
     * @return float The X coordinate of the ball
     */
    float get_x() const;

    /**
     * @brief Get the current Y position of the ball.
     * 
     * @return float The Y coordinate of the ball
     */
    float get_y() const;

    /**
     * @brief Set the position of the ball.
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void set_position(float x, float y);

    /**
     * @brief Set the velocity of the ball.
     * 
     * @param vx New velocity in X direction
     * @param vy New velocity in Y direction
     */
    void set_velocity(float vx, float vy);

    /**
     * @brief Reverse the X velocity of the ball.
     * 
     * Used when the ball hits a wall or paddle.
     * 
     * @return void
     */
    void reverse_x_velocity();

    /**
     * @brief Reverse the Y velocity of the ball.
     * 
     * Used when the ball hits a wall or paddle.
     * 
     * @return void
     */
    void reverse_y_velocity();
};

#endif // BALL_H