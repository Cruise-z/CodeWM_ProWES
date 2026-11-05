#ifndef BALL_H
#define BALL_H

/**
 * @brief Ball entity class
 * 
 * This class represents the ball in the game, handling its position
 * and movement logic.
 */
class Ball {
private:
    float x_;     ///< X coordinate of the ball's position
    float y_;     ///< Y coordinate of the ball's position
    float dx_;    ///< Horizontal velocity of the ball
    float dy_;    ///< Vertical velocity of the ball

public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball with default position (0, 0) and zero velocity.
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
     * @brief Set the position of the ball
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the ball based on its velocity
     * 
     * Updates the ball's position according to its current velocity.
     */
    void move();

    /**
     * @brief Reverse the horizontal direction of the ball
     * 
     * Changes the sign of the horizontal velocity.
     */
    void reverseDX();

    /**
     * @brief Reverse the vertical direction of the ball
     * 
     * Changes the sign of the vertical velocity.
     */
    void reverseDY();
};

#endif // BALL_H