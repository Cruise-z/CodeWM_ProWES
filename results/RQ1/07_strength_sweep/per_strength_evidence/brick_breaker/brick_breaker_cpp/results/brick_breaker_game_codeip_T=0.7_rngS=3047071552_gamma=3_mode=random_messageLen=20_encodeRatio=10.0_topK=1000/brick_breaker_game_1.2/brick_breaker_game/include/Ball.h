#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * The Ball class handles the ball's position, movement, and related properties.
 */
class Ball {
private:
    double x_;     ///< X coordinate of the ball's position
    double y_;     ///< Y coordinate of the ball's position
    double dx_;    ///< X velocity of the ball
    double dy_;    ///< Y velocity of the ball

public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball with default position (0, 0) and default velocity (1, 1).
     */
    Ball();

    /**
     * @brief Get the current position of the ball
     * 
     * @return std::pair<double, double> The (x, y) position of the ball
     */
    std::pair<double, double> getPosition() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(double x, double y);

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     */
    void move();
};

#endif // BALL_H