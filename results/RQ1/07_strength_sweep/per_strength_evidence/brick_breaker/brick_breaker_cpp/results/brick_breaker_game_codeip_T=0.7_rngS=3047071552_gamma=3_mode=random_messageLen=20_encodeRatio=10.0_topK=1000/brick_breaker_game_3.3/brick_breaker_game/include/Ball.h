#ifndef BALL_H
#define BALL_H

#include <string>

/**
 * @brief Ball class represents the ball entity in the game.
 *        It handles the ball's position, movement, and related properties.
 */
class Ball {
private:
    double x_;      ///< X coordinate of the ball's position
    double y_;      ///< Y coordinate of the ball's position
    double dx_;     ///< X velocity of the ball
    double dy_;     ///< Y velocity of the ball
    double radius_; ///< Radius of the ball

public:
    /**
     * @brief Construct a new Ball object with default parameters
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball() = default;

    /**
     * @brief Get the current X position of the ball
     * @return double X coordinate
     */
    double getX() const;

    /**
     * @brief Get the current Y position of the ball
     * @return double Y coordinate
     */
    double getY() const;

    /**
     * @brief Set the position of the ball
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(double x, double y);

    /**
     * @brief Move the ball according to its velocity
     * @return std::string Status message
     */
    std::string move();

    /**
     * @brief Get the radius of the ball
     * @return double Radius
     */
    double getRadius() const;

    /**
     * @brief Set the radius of the ball
     * @param radius New radius value
     */
    void setRadius(double radius);

    /**
     * @brief Get the X velocity of the ball
     * @return double X velocity
     */
    double getDX() const;

    /**
     * @brief Get the Y velocity of the ball
     * @return double Y velocity
     */
    double getDY() const;

    /**
     * @brief Set the velocity of the ball
     * @param dx New X velocity
     * @param dy New Y velocity
     */
    void setVelocity(double dx, double dy);
};

#endif // BALL_H