#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class manages the ball's position, velocity, and movement
 * within the game space.
 */
class Ball {
private:
    float x_;          ///< X coordinate of the ball's position
    float y_;          ///< Y coordinate of the ball's position
    float dx_;         ///< X component of the ball's velocity
    float dy_;         ///< Y component of the ball's velocity
    float speed_;      ///< Speed of the ball movement

public:
    /**
     * @brief Construct a new Ball object with default settings
     * 
     * Initializes the ball at the center of the screen with
     * zero velocity and default speed.
     */
    Ball();

    /**
     * @brief Get the current X position of the ball
     * 
     * @return float The X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the ball
     * 
     * @return float The Y coordinate
     */
    float getY() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the X component of the ball's velocity
     * 
     * @return float The X velocity
     */
    float getDX() const;

    /**
     * @brief Get the Y component of the ball's velocity
     * 
     * @return float The Y velocity
     */
    float getDY() const;

    /**
     * @brief Set the velocity of the ball
     * 
     * @param dx New X velocity
     * @param dy New Y velocity
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Reverse the X velocity (bounce off vertical surfaces)
     * 
     * Changes the direction of the ball along the X axis.
     */
    void bounceX();

    /**
     * @brief Reverse the Y velocity (bounce off horizontal surfaces)
     * 
     * Changes the direction of the ball along the Y axis.
     */
    void bounceY();

    /**
     * @brief Reset the ball to its initial position and velocity
     * 
     * Sets the ball back to the center of the screen with
     * random initial velocity.
     */
    void reset();
};

#endif // BALL_H