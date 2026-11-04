#ifndef BALL_H
#define BALL_H

#include <utility>

/**
 * @brief Represents the ball in the game
 * 
 * This class handles the ball's position and movement logic.
 */
class Ball {
private:
    std::pair<int, int> position;  ///< Current position of the ball (x, y)
    std::pair<int, int> velocity;  ///< Movement velocity of the ball (dx, dy)

public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball at the center of the screen with zero velocity.
     */
    Ball();

    /**
     * @brief Get the current position of the ball
     * 
     * @return std::pair<int, int> The (x, y) position of the ball
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x The x coordinate
     * @param y The y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     */
    void move();

    /**
     * @brief Reverse the ball's horizontal velocity
     * 
     * Changes the direction of the ball horizontally.
     */
    void reverseHorizontalVelocity();

    /**
     * @brief Reverse the ball's vertical velocity
     * 
     * Changes the direction of the ball vertically.
     */
    void reverseVerticalVelocity();

    /**
     * @brief Set the ball's velocity
     * 
     * @param dx The horizontal velocity
     * @param dy The vertical velocity
     */
    void setVelocity(int dx, int dy);
};

#endif // BALL_H