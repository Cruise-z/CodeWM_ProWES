#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * The Ball class handles the ball's position, movement, and related properties
 * in the Pong game.
 */
class Ball {
private:
    int x_;       ///< X coordinate of the ball's position
    int y_;       ///< Y coordinate of the ball's position
    int dx_;      ///< X velocity/delta of the ball
    int dy_;      ///< Y velocity/delta of the ball

public:
    /**
     * @brief Construct a new Ball object with default position and velocity
     * 
     * Initializes the ball at position (0, 0) with no velocity
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Get the current X position of the ball
     * 
     * @return int The X coordinate
     */
    int getPositionX() const;

    /**
     * @brief Get the current Y position of the ball
     * 
     * @return int The Y coordinate
     */
    int getPositionY() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity (dx, dy)
     */
    void move();
};

#endif // BALL_H