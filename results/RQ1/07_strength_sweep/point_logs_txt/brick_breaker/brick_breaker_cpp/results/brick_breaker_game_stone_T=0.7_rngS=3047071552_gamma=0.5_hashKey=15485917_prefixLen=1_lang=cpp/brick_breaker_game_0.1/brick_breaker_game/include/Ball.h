#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class manages the ball's position, velocity, and movement
 * within the game space.
 */
class Ball {
private:
    float x_;      ///< X coordinate of the ball's position
    float y_;      ///< Y coordinate of the ball's position
    float dx_;     ///< X velocity of the ball
    float dy_;     ///< Y velocity of the ball
    float speed_;  ///< Speed of the ball movement

public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball with default position at center (0, 0)
     * and default velocity (1, 1) with speed 5.0f.
     */
    Ball();

    /**
     * @brief Get the current X position of the ball
     * 
     * @return float X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the ball
     * 
     * @return float Y coordinate
     */
    float getY() const;

    /**
     * @brief Get the X velocity of the ball
     * 
     * @return float X velocity
     */
    float getDx() const;

    /**
     * @brief Get the Y velocity of the ball
     * 
     * @return float Y velocity
     */
    float getDy() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the velocity of the ball
     * 
     * @param dx New X velocity
     * @param dy New Y velocity
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     */
    void move();

    /**
     * @brief Reverse the X velocity of the ball
     * 
     * Used when the ball collides with vertical boundaries or paddles.
     */
    void reverseX();

    /**
     * @brief Reverse the Y velocity of the ball
     * 
     * Used when the ball collides with horizontal boundaries or bricks.
     */
    void reverseY();
};

#endif // BALL_H