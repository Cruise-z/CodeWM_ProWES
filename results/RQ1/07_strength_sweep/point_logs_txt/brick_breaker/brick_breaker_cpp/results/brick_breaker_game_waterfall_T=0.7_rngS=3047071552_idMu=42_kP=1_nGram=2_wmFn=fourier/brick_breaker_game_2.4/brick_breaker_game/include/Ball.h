#ifndef BALL_H
#define BALL_H

/**
 * @brief Ball entity class
 * 
 * Represents the ball in the game with position, velocity, and movement behavior.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     * 
     * @return void
     */
    void move();

    /**
     * @brief Set the ball's position
     * 
     * @param x X coordinate of the ball's position
     * @param y Y coordinate of the ball's position
     * @return void
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the ball's x position
     * 
     * @return float X coordinate of the ball's position
     */
    float getX() const;

    /**
     * @brief Get the ball's y position
     * 
     * @return float Y coordinate of the ball's position
     */
    float getY() const;

    /**
     * @brief Set the ball's velocity
     * 
     * @param dx Change in x position per frame
     * @param dy Change in y position per frame
     * @return void
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Get the ball's x velocity
     * 
     * @return float Change in x position per frame
     */
    float getDx() const;

    /**
     * @brief Get the ball's y velocity
     * 
     * @return float Change in y position per frame
     */
    float getDy() const;

private:
    // Ball position
    float x_;
    float y_;

    // Ball velocity
    float dx_;
    float dy_;
};

#endif // BALL_H