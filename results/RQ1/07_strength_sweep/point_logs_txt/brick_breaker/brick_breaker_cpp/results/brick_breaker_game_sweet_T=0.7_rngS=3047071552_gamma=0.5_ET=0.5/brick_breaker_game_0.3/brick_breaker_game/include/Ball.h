#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents a ball in the game
 * 
 * This class encapsulates the properties and behaviors of the ball,
 * including its position, velocity, and movement logic.
 */
class Ball {
private:
    float x_;     ///< X coordinate of the ball's position
    float y_;     ///< Y coordinate of the ball's position
    float dx_;    ///< X component of the ball's velocity
    float dy_;    ///< Y component of the ball's velocity

public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball at the origin (0, 0) with zero velocity.
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Get the current position of the ball
     * 
     * @return Position as a pair of floats (x, y)
     */
    struct Position {
        float x;
        float y;
    };
    
    Position getPosition() const;

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Set the velocity of the ball
     * 
     * @param dx Change in x position per frame
     * @param dy Change in y position per frame
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Get the current velocity of the ball
     * 
     * @return Velocity as a pair of floats (dx, dy)
     */
    struct Velocity {
        float dx;
        float dy;
    };
    
    Velocity getVelocity() const;
};

#endif // BALL_H