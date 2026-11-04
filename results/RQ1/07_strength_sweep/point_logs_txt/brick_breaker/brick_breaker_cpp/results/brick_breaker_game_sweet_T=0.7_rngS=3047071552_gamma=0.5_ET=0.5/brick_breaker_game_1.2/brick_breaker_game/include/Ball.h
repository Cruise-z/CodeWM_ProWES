#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * This class encapsulates the ball's properties and behavior,
 * including its position, movement, and physics.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball with default position (0, 0)
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Move the ball according to its current velocity
     * 
     * Updates the ball's position based on its movement vector.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Get the current X position of the ball
     * 
     * @return float The X coordinate of the ball's position
     */
    float getPositionX() const;

    /**
     * @brief Get the current Y position of the ball
     * 
     * @return float The Y coordinate of the ball's position
     */
    float getPositionY() const;

    /**
     * @brief Set the ball's position
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(float x, float y);

private:
    // Ball position
    float x_;
    float y_;
    
    // Ball velocity (pixels per frame)
    float velocity_x_;
    float velocity_y_;
};

#endif // BALL_H