#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * The Ball class handles the ball's position, movement, and related properties.
 */
class Ball {
private:
    int x_;      ///< X coordinate of the ball's position
    int y_;      ///< Y coordinate of the ball's position
    int dx_;     ///< X velocity/direction of the ball
    int dy_;     ///< Y velocity/direction of the ball

public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball at the center of the screen with default velocity.
     */
    Ball();

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     */
    void move();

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
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Reverse the ball's horizontal direction
     * 
     * Changes the sign of the X velocity.
     */
    void reverseDirectionX();

    /**
     * @brief Reverse the ball's vertical direction
     * 
     * Changes the sign of the Y velocity.
     */
    void reverseDirectionY();
};

#endif // BALL_H