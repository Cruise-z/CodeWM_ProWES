#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * This class encapsulates the ball's position, velocity, and movement logic.
 */
class Ball {
private:
    float x_;          ///< X coordinate of the ball's position
    float y_;          ///< Y coordinate of the ball's position
    float velocity_x_; ///< X component of the ball's velocity
    float velocity_y_; ///< Y component of the ball's velocity
    float radius_;     ///< Radius of the ball

public:
    /**
     * @brief Construct a new Ball object with default properties
     * 
     * Initializes the ball at the center of the screen with zero velocity
     * and a default radius.
     */
    Ball();

    /**
     * @brief Construct a new Ball object with custom properties
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param velocity_x Initial X velocity
     * @param velocity_y Initial Y velocity
     * @param radius Ball radius
     */
    Ball(float x, float y, float velocity_x, float velocity_y, float radius);

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     * This method should be called each frame to animate the ball.
     */
    void move();

    /**
     * @brief Get the current X position of the ball
     * 
     * @return float X position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the ball
     * 
     * @return float Y position
     */
    float getY() const;

    /**
     * @brief Get the ball's radius
     * 
     * @return float Radius
     */
    float getRadius() const;

    /**
     * @brief Set the ball's X position
     * 
     * @param x New X position
     */
    void setX(float x);

    /**
     * @brief Set the ball's Y position
     * 
     * @param y New Y position
     */
    void setY(float y);

    /**
     * @brief Set the ball's position
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the X velocity of the ball
     * 
     * @return float X velocity
     */
    float getVelocityX() const;

    /**
     * @brief Get the Y velocity of the ball
     * 
     * @return float Y velocity
     */
    float getVelocityY() const;

    /**
     * @brief Set the X velocity of the ball
     * 
     * @param velocity_x New X velocity
     */
    void setVelocityX(float velocity_x);

    /**
     * @brief Set the Y velocity of the ball
     * 
     * @param velocity_y New Y velocity
     */
    void setVelocityY(float velocity_y);

    /**
     * @brief Set the ball's velocity
     * 
     * @param velocity_x New X velocity
     * @param velocity_y New Y velocity
     */
    void setVelocity(float velocity_x, float velocity_y);

    /**
     * @brief Reverse the X velocity (bounce off vertical surface)
     */
    void reverseVelocityX();

    /**
     * @brief Reverse the Y velocity (bounce off horizontal surface)
     */
    void reverseVelocityY();
};

#endif // BALL_H