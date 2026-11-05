#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * This class encapsulates the ball's properties and behavior,
 * including its position, movement, and rendering.
 */
class Ball {
private:
    int x_;          ///< X coordinate of the ball's position
    int y_;          ///< Y coordinate of the ball's position
    int dx_;         ///< X velocity of the ball
    int dy_;         ///< Y velocity of the ball
    int radius_;     ///< Radius of the ball

public:
    /**
     * @brief Construct a new Ball object with default parameters
     * 
     * Creates a ball with default position at (0, 0), zero velocity,
     * and a radius of 5 units.
     */
    Ball();

    /**
     * @brief Construct a new Ball object with specified parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param dx Initial X velocity
     * @param dy Initial Y velocity
     * @param radius Ball radius
     */
    Ball(int x, int y, int dx, int dy, int radius);

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Get the current X position of the ball
     * 
     * @return int X coordinate
     */
    int getX() const;

    /**
     * @brief Get the current Y position of the ball
     * 
     * @return int Y coordinate
     */
    int getY() const;

    /**
     * @brief Set the ball's position
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the ball's radius
     * 
     * @return int Radius of the ball
     */
    int getRadius() const;

    /**
     * @brief Reverse the ball's horizontal direction
     * 
     * Changes the sign of the X velocity to bounce the ball horizontally.
     */
    void reverseHorizontalDirection();

    /**
     * @brief Reverse the ball's vertical direction
     * 
     * Changes the sign of the Y velocity to bounce the ball vertically.
     */
    void reverseVerticalDirection();
};

#endif // BALL_H