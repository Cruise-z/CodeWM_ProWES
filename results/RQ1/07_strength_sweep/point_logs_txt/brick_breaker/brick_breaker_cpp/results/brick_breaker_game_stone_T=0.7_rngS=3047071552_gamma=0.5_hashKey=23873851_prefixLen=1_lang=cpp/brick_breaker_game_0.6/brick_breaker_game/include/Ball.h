#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class manages the ball's position, velocity, and movement logic.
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
     * @brief Get the current X position of the ball
     * 
     * @return float The X coordinate of the ball's center
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the ball
     * 
     * @return float The Y coordinate of the ball's center
     */
    float getY() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the X velocity of the ball
     * 
     * @return float The velocity in the X direction
     */
    float getVelocityX() const;

    /**
     * @brief Get the Y velocity of the ball
     * 
     * @return float The velocity in the Y direction
     */
    float getVelocityY() const;

    /**
     * @brief Set the velocity of the ball
     * 
     * @param vx The new velocity in the X direction
     * @param vy The new velocity in the Y direction
     */
    void setVelocity(float vx, float vy);

    /**
     * @brief Reverse the X velocity (bounce off vertical surface)
     */
    void reverseVelocityX();

    /**
     * @brief Reverse the Y velocity (bounce off horizontal surface)
     */
    void reverseVelocityY();

private:
    // Ball properties
    float x_;           /**< Current X position */
    float y_;           /**< Current Y position */
    float velocity_x_;  /**< Velocity in X direction */
    float velocity_y_;  /**< Velocity in Y direction */
    static const float kDefaultSpeed;   /**< Default ball speed */
    static const float kRadius;         /**< Ball radius for collision detection */
};

#endif // BALL_H