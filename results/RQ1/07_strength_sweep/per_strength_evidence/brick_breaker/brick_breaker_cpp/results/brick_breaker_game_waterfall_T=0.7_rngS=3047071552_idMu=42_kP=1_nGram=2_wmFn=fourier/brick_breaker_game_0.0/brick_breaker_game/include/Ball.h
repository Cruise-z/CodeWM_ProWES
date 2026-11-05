#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * This class encapsulates the properties and behavior of the ball,
 * including its position, velocity, and movement logic.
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
     * @brief Get the ball's x position
     * 
     * @return float The x coordinate of the ball's position
     */
    float getX() const;

    /**
     * @brief Get the ball's y position
     * 
     * @return float The y coordinate of the ball's position
     */
    float getY() const;

    /**
     * @brief Set the ball's velocity
     * 
     * @param dx The change in x position per frame
     * @param dy The change in y position per frame
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Get the ball's velocity in x direction
     * 
     * @return float The change in x position per frame
     */
    float getDx() const;

    /**
     * @brief Get the ball's velocity in y direction
     * 
     * @return float The change in y position per frame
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