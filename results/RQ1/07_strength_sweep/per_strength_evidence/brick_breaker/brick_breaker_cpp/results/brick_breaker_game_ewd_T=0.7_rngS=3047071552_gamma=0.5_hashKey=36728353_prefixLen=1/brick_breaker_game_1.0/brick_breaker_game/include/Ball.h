#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * The Ball class handles the ball's position, movement,
 * and related properties within the game.
 */
class Ball {
private:
    int x_position;    ///< Current X coordinate of the ball
    int y_position;    ///< Current Y coordinate of the ball
    int x_velocity;    ///< Velocity of the ball along X axis
    int y_velocity;    ///< Velocity of the ball along Y axis

public:
    /**
     * @brief Construct a new Ball object with default values
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity
     */
    void move();

    /**
     * @brief Get the current X position of the ball
     * 
     * @return int The X coordinate
     */
    int getPositionX() const;

    /**
     * @brief Get the current Y position of the ball
     * 
     * @return int The Y coordinate
     */
    int getPositionY() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the X velocity of the ball
     * 
     * @return int The velocity along X axis
     */
    int getVelocityX() const;

    /**
     * @brief Get the Y velocity of the ball
     * 
     * @return int The velocity along Y axis
     */
    int getVelocityY() const;

    /**
     * @brief Set the velocity of the ball
     * 
     * @param x_velocity New velocity along X axis
     * @param y_velocity New velocity along Y axis
     */
    void setVelocity(int x_velocity, int y_velocity);
};

#endif // BALL_H