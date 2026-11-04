#ifndef BALL_H
#define BALL_H

#include <string>

/**
 * @brief Ball class represents the ball entity in the game.
 *        It handles the ball's position, velocity, and movement.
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
     * @brief Move the ball based on its current velocity.
     * @return std::string Status message indicating the result of the movement
     */
    std::string move();

    /**
     * @brief Get the current x position of the ball.
     * @return float The x coordinate of the ball
     */
    float get_x() const;

    /**
     * @brief Get the current y position of the ball.
     * @return float The y coordinate of the ball
     */
    float get_y() const;

    /**
     * @brief Set the x position of the ball.
     * @param x The new x coordinate
     */
    void set_x(float x);

    /**
     * @brief Set the y position of the ball.
     * @param y The new y coordinate
     */
    void set_y(float y);

    /**
     * @brief Get the x velocity of the ball.
     * @return float The x velocity component
     */
    float get_velocity_x() const;

    /**
     * @brief Get the y velocity of the ball.
     * @return float The y velocity component
     */
    float get_velocity_y() const;

    /**
     * @brief Set the x velocity of the ball.
     * @param vx The new x velocity component
     */
    void set_velocity_x(float vx);

    /**
     * @brief Set the y velocity of the ball.
     * @param vy The new y velocity component
     */
    void set_velocity_y(float vy);

private:
    // Ball position
    float x_;
    float y_;

    // Ball velocity
    float velocity_x_;
    float velocity_y_;
};

#endif // BALL_H