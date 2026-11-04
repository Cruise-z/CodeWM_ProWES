#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class manages the ball's position, velocity, and movement logic
 */
class Ball {
private:
    float x_;      ///< X coordinate of the ball's position
    float y_;      ///< Y coordinate of the ball's position
    float dx_;     ///< X velocity of the ball
    float dy_;     ///< Y velocity of the ball
    float speed_;  ///< Speed of the ball

public:
    /**
     * @brief Construct a new Ball object with default parameters
     */
    Ball();

    /**
     * @brief Construct a new Ball object with specified initial position and speed
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param speed Initial speed of the ball
     */
    Ball(float x, float y, float speed);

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
     * @brief Get the current X velocity of the ball
     * 
     * @return float X velocity
     */
    float getDx() const;

    /**
     * @brief Get the current Y velocity of the ball
     * 
     * @return float Y velocity
     */
    float getDy() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x New X position
     * @param y New Y position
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
     * @brief Move the ball according to its current velocity
     * 
     * Updates the ball's position based on its velocity
     */
    void move();

    /**
     * @brief Reverse the X velocity of the ball
     * 
     * Used for bouncing off walls or paddles
     */
    void reverseX();

    /**
     * @brief Reverse the Y velocity of the ball
     * 
     * Used for bouncing off walls or bricks
     */
    void reverseY();

    /**
     * @brief Reset the ball to starting position
     * 
     * Resets the ball to center of the screen with random direction
     */
    void reset();
};

#endif // BALL_H