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
     * @brief Move the ball based on its current velocity
     * @return std::string Movement status message
     */
    std::string move();

    /**
     * @brief Get the current X position of the ball
     * @return float X position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the ball
     * @return float Y position
     */
    float getY() const;

    /**
     * @brief Get the current X velocity of the ball
     * @return float X velocity
     */
    float getVelocityX() const;

    /**
     * @brief Get the current Y velocity of the ball
     * @return float Y velocity
     */
    float getVelocityY() const;

    /**
     * @brief Set the X position of the ball
     * @param x New X position
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the ball
     * @param y New Y position
     */
    void setY(float y);

    /**
     * @brief Set the X velocity of the ball
     * @param vx New X velocity
     */
    void setVelocityX(float vx);

    /**
     * @brief Set the Y velocity of the ball
     * @param vy New Y velocity
     */
    void setVelocityY(float vy);

private:
    // Ball position
    float x_;
    float y_;

    // Ball velocity
    float velocity_x_;
    float velocity_y_;
};

#endif // BALL_H