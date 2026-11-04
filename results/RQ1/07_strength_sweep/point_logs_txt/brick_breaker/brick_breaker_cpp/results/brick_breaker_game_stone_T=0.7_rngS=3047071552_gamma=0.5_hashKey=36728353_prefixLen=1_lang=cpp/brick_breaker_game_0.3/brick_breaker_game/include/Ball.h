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
     * @brief Construct a new Ball object
     * 
     * Initializes the ball with default position and velocity.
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
     * @brief Get the current x position of the ball
     * 
     * @return float The x coordinate of the ball's position
     */
    float getX() const;

    /**
     * @brief Get the current y position of the ball
     * 
     * @return float The y coordinate of the ball's position
     */
    float getY() const;

    /**
     * @brief Get the current x velocity of the ball
     * 
     * @return float The x component of the ball's velocity
     */
    float getVelocityX() const;

    /**
     * @brief Get the current y velocity of the ball
     * 
     * @return float The y component of the ball's velocity
     */
    float getVelocityY() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the velocity of the ball
     * 
     * @param vx The new x velocity
     * @param vy The new y velocity
     */
    void setVelocity(float vx, float vy);

    /**
     * @brief Reverse the x velocity of the ball
     * 
     * Used for bouncing off walls or paddles
     */
    void reverseXVelocity();

    /**
     * @brief Reverse the y velocity of the ball
     * 
     * Used for bouncing off walls or bricks
     */
    void reverseYVelocity();

private:
    // Ball position
    float x_;
    float y_;
    
    // Ball velocity
    float velocity_x_;
    float velocity_y_;
};

#endif // BALL_H