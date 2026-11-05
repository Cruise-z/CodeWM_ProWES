#ifndef BALL_H
#define BALL_H

#include <utility>

/**
 * @brief Represents the ball in the game
 * 
 * This class encapsulates the ball's position, velocity, and movement logic.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball at the center of the screen with zero velocity.
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Move the ball according to its current velocity
     * 
     * Updates the ball's position based on its velocity vector.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Get the current position of the ball
     * 
     * @return std::pair<int, int> The x and y coordinates of the ball's center
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the velocity of the ball
     * 
     * @return std::pair<int, int> The velocity vector (dx, dy)
     */
    std::pair<int, int> getVelocity() const;

    /**
     * @brief Set the velocity of the ball
     * 
     * @param dx The change in x position per frame
     * @param dy The change in y position per frame
     */
    void setVelocity(int dx, int dy);

    /**
     * @brief Reverse the horizontal velocity of the ball
     * 
     * Used when the ball hits a vertical wall or paddle.
     */
    void reverseHorizontalVelocity();

    /**
     * @brief Reverse the vertical velocity of the ball
     * 
     * Used when the ball hits a horizontal wall or brick.
     */
    void reverseVerticalVelocity();

private:
    // Ball position (center coordinates)
    std::pair<int, int> position_;
    
    // Ball velocity (pixels per frame)
    std::pair<int, int> velocity_;
};

#endif // BALL_H