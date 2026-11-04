#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * The Ball class handles the ball's position, velocity, and movement
 * within the game environment.
 */
class Ball {
private:
    float x_;           ///< X coordinate of the ball's position
    float y_;           ///< Y coordinate of the ball's position
    float dx_;          ///< X velocity of the ball
    float dy_;          ///< Y velocity of the ball
    float speed_;       ///< Speed of the ball movement

public:
    /**
     * @brief Construct a new Ball object with default parameters
     * 
     * Initializes the ball at the center of the screen with zero velocity
     * and a default speed.
     */
    Ball();

    /**
     * @brief Construct a new Ball object with custom parameters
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
    float getDX() const;

    /**
     * @brief Get the Y velocity of the ball
     * 
     * @return float Y velocity
     */
    float getDY() const;

    /**
     * @brief Set the X position of the ball
     * 
     * @param x New X coordinate
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the ball
     * 
     * @param y New Y coordinate
     */
    void setY(float y);

    /**
     * @brief Set the position of the ball
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     * This method should be called each frame to animate the ball.
     * 
     * @return bool True if movement was successful, false otherwise
     */
    bool move();

    /**
     * @brief Reverse the X velocity of the ball
     * 
     * Used when the ball hits vertical walls or paddles.
     */
    void reverseDX();

    /**
     * @brief Reverse the Y velocity of the ball
     * 
     * Used when the ball hits horizontal walls or bricks.
     */
    void reverseDY();

    /**
     * @brief Reset the ball to its starting position
     * 
     * Resets the ball to the center of the screen with default velocity.
     */
    void reset();
};

#endif // BALL_H