#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class manages the ball's position, velocity, and movement logic
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball with default position and velocity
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
     * @brief Get the ball's current x position
     * 
     * @return float The x coordinate of the ball's center
     */
    float getX() const;

    /**
     * @brief Get the ball's current y position
     * 
     * @return float The y coordinate of the ball's center
     */
    float getY() const;

    /**
     * @brief Set the ball's position
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the ball's horizontal velocity
     * 
     * @return float The velocity in the x direction
     */
    float getVelocityX() const;

    /**
     * @brief Get the ball's vertical velocity
     * 
     * @return float The velocity in the y direction
     */
    float getVelocityY() const;

    /**
     * @brief Set the ball's velocity
     * 
     * @param vx The new velocity in the x direction
     * @param vy The new velocity in the y direction
     */
    void setVelocity(float vx, float vy);

    /**
     * @brief Reverse the ball's horizontal velocity
     * 
     * This is typically called when the ball hits a wall or paddle
     */
    void reverseVelocityX();

    /**
     * @brief Reverse the ball's vertical velocity
     * 
     * This is typically called when the ball hits a wall or paddle
     */
    void reverseVelocityY();

private:
    // Ball properties
    float x_;           /**< Current x position */
    float y_;           /**< Current y position */
    float velocity_x_;  /**< Horizontal velocity */
    float velocity_y_;  /**< Vertical velocity */
    static const float kDefaultRadius;  /**< Default radius of the ball */
    static const float kDefaultSpeed;   /**< Default speed of the ball */
};

#endif // BALL_H