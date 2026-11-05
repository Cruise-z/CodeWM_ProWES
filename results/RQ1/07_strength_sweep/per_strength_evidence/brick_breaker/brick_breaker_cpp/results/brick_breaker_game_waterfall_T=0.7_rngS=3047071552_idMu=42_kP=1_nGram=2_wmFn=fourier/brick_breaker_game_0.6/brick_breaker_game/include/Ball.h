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
     * @return float The horizontal velocity component
     */
    float getVelocityX() const;

    /**
     * @brief Get the Y velocity of the ball
     * 
     * @return float The vertical velocity component
     */
    float getVelocityY() const;

    /**
     * @brief Set the velocity of the ball
     * 
     * @param vx The new horizontal velocity
     * @param vy The new vertical velocity
     */
    void setVelocity(float vx, float vy);

    /**
     * @brief Reverse the horizontal velocity (bounce off walls or paddle)
     */
    void reverseVelocityX();

    /**
     * @brief Reverse the vertical velocity (bounce off ceiling/floor or bricks)
     */
    void reverseVelocityY();

private:
    // Ball properties
    float x_;       ///< Current X position
    float y_;       ///< Current Y position
    float vx_;      ///< Horizontal velocity
    float vy_;      ///< Vertical velocity
    float radius_;  ///< Ball radius for collision detection
};

#endif // BALL_H