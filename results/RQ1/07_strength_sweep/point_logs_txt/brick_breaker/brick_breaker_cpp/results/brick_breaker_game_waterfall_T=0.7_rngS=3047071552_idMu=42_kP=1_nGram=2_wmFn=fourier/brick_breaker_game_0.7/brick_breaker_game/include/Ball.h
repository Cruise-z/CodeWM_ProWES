#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class encapsulates the ball's properties and behavior,
 * including position, velocity, and movement logic.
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
     * Updates the ball's position based on its velocity vector.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Set the ball's position
     * 
     * @param x The x coordinate of the ball's position
     * @param y The y coordinate of the ball's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the ball's current x position
     * 
     * @return float The x coordinate of the ball's position
     */
    float getX() const;

    /**
     * @brief Get the ball's current y position
     * 
     * @return float The y coordinate of the ball's position
     */
    float getY() const;

    /**
     * @brief Set the ball's horizontal velocity
     * 
     * @param dx The change in x position per frame
     */
    void setVelocityX(float dx);

    /**
     * @brief Set the ball's vertical velocity
     * 
     * @param dy The change in y position per frame
     */
    void setVelocityY(float dy);

    /**
     * @brief Get the ball's horizontal velocity
     * 
     * @return float The change in x position per frame
     */
    float getVelocityX() const;

    /**
     * @brief Get the ball's vertical velocity
     * 
     * @return float The change in y position per frame
     */
    float getVelocityY() const;

private:
    // Ball position
    float x_;
    float y_;
    
    // Ball velocity (pixels per frame)
    float dx_;
    float dy_;
};

#endif // BALL_H