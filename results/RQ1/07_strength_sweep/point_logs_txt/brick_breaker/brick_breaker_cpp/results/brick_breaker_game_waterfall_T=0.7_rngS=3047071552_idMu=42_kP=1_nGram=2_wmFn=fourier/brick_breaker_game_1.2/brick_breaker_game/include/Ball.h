#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * The Ball class manages the ball's position, velocity, and movement
 * within the game environment.
 */
class Ball {
private:
    float x_;     ///< X coordinate of the ball's position
    float y_;     ///< Y coordinate of the ball's position
    float dx_;    ///< X velocity of the ball
    float dy_;    ///< Y velocity of the ball
    float speed_; ///< Speed of the ball movement

public:
    /**
     * @brief Construct a new Ball object with default parameters
     */
    Ball();

    /**
     * @brief Construct a new Ball object with specified parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param dx Initial X velocity
     * @param dy Initial Y velocity
     * @param speed Movement speed
     */
    Ball(float x, float y, float dx, float dy, float speed);

    /**
     * @brief Get the current X position of the ball
     * 
     * @return float X position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the ball
     * 
     * @return float Y position
     */
    float getY() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     */
    void move();

    /**
     * @brief Reverse the ball's horizontal direction
     * 
     * Changes the sign of the X velocity to bounce the ball horizontally.
     */
    void reverseXDirection();

    /**
     * @brief Reverse the ball's vertical direction
     * 
     * Changes the sign of the Y velocity to bounce the ball vertically.
     */
    void reverseYDirection();

    /**
     * @brief Get the ball's speed
     * 
     * @return float Ball speed
     */
    float getSpeed() const;

    /**
     * @brief Set the ball's speed
     * 
     * @param speed New speed value
     */
    void setSpeed(float speed);
};

#endif // BALL_H