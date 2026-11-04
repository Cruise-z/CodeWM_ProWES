#ifndef BALL_H
#define BALL_H

/**
 * @brief Ball class represents the game ball entity
 * 
 * This class handles the ball's position, velocity, and movement logic
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object with default position and velocity
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Move the ball according to its current velocity
     * 
     * Updates the ball's position based on its velocity
     */
    void move();

    /**
     * @brief Set the ball's position
     * 
     * @param x X coordinate of the ball's position
     * @param y Y coordinate of the ball's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the ball's current X position
     * 
     * @return float X coordinate of the ball's position
     */
    float getX() const;

    /**
     * @brief Get the ball's current Y position
     * 
     * @return float Y coordinate of the ball's position
     */
    float getY() const;

    /**
     * @brief Set the ball's velocity
     * 
     * @param dx Change in X position per frame
     * @param dy Change in Y position per frame
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Get the ball's current X velocity
     * 
     * @return float Change in X position per frame
     */
    float getDx() const;

    /**
     * @brief Get the ball's current Y velocity
     * 
     * @return float Change in Y position per frame
     */
    float getDy() const;

    /**
     * @brief Reverse the ball's horizontal velocity
     */
    void reverseX();

    /**
     * @brief Reverse the ball's vertical velocity
     */
    void reverseY();

private:
    // Ball properties
    float x_;      /**< Current X position */
    float y_;      /**< Current Y position */
    float dx_;     /**< Horizontal velocity */
    float dy_;     /**< Vertical velocity */
};

#endif // BALL_H