#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * The Ball class handles the ball's position, velocity, and movement logic.
 */
class Ball {
private:
    float x_;     ///< X coordinate of the ball's position
    float y_;     ///< Y coordinate of the ball's position
    float dx_;    ///< X velocity of the ball
    float dy_;    ///< Y velocity of the ball

public:
    /**
     * @brief Construct a new Ball object
     * 
     * Initializes the ball at the center of the screen with zero velocity
     */
    Ball();

    /**
     * @brief Get the current position of the ball
     * 
     * @return Position represented as a struct with x and y coordinates
     */
    struct Position {
        float x;
        float y;
    } getPosition() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity
     */
    void move();
};

#endif // BALL_H