#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * This class encapsulates the ball's position, velocity, and movement logic.
 */
class Ball {
private:
    float x_;      ///< X coordinate of the ball's position
    float y_;      ///< Y coordinate of the ball's position
    float dx_;     ///< X velocity of the ball
    float dy_;     ///< Y velocity of the ball
    float radius_; ///< Radius of the ball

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
     * @param radius Ball radius
     */
    Ball(float x, float y, float dx, float dy, float radius);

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
     * @brief Get the radius of the ball
     * 
     * @return float Ball radius
     */
    float getRadius() const;

    /**
     * @brief Set the X position of the ball
     * 
     * @param x New X position
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the ball
     * 
     * @param y New Y position
     */
    void setY(float y);

    /**
     * @brief Set the X velocity of the ball
     * 
     * @param dx New X velocity
     */
    void setDx(float dx);

    /**
     * @brief Set the Y velocity of the ball
     * 
     * @param dy New Y velocity
     */
    void setDy(float dy);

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
     * @brief Reverse the X velocity of the ball
     * 
     * Used for bouncing off walls or paddles.
     */
    void reverseDx();

    /**
     * @brief Reverse the Y velocity of the ball
     * 
     * Used for bouncing off walls or bricks.
     */
    void reverseDy();
};

#endif // BALL_H