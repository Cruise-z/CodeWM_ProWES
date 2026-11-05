#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * This class encapsulates the properties and behavior of the game ball,
 * including its position, movement, and related functionalities.
 */
class Ball {
private:
    int x_;      ///< X coordinate of the ball's position
    int y_;      ///< Y coordinate of the ball's position
    int dx_;     ///< X direction velocity
    int dy_;     ///< Y direction velocity

public:
    /**
     * @brief Construct a new Ball object with default position and velocity
     */
    Ball();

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
     * @brief Set the position of the ball
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Move the ball according to its velocity
     * 
     * This function updates the ball's position based on its current velocity
     * and should be called each frame to animate the ball's movement.
     */
    void move();
};

#endif // BALL_H