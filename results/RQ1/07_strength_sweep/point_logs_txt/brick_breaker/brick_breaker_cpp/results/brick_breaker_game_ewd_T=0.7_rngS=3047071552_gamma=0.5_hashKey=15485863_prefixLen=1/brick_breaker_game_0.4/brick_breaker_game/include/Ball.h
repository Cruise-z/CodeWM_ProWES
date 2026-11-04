#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * This class handles the ball's position, velocity, and movement logic.
 */
class Ball {
private:
    float x_;          ///< X coordinate of the ball's position
    float y_;          ///< Y coordinate of the ball's position
    float dx_;         ///< X component of the ball's velocity
    float dy_;         ///< Y component of the ball's velocity
    float speed_;      ///< Speed of the ball movement

public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball with default position, velocity, and speed.
     */
    Ball();

    /**
     * @brief Get the current X position of the ball
     * 
     * @return float The X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the ball
     * 
     * @return float The Y coordinate
     */
    float getY() const;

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
     */
    void move();

    /**
     * @brief Reverse the ball's horizontal direction
     * 
     * Changes the sign of the X velocity component.
     */
    void reverseXDirection();

    /**
     * @brief Reverse the ball's vertical direction
     * 
     * Changes the sign of the Y velocity component.
     */
    void reverseYDirection();

    /**
     * @brief Get the ball's speed
     * 
     * @return float The speed of the ball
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