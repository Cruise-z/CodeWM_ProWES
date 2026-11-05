#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class manages the ball's position, velocity, and movement behavior
 * within the game environment.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object with default position and velocity
     * 
     * Initializes the ball at position (0, 0) with zero velocity
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Move the ball according to its current velocity
     * 
     * Updates the ball's position based on its velocity vector
     */
    void move();

    /**
     * @brief Set the ball's position
     * 
     * @param x New x-coordinate position
     * @param y New y-coordinate position
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the ball's current x-position
     * 
     * @return int Current x-coordinate
     */
    int getX() const;

    /**
     * @brief Get the ball's current y-position
     * 
     * @return int Current y-coordinate
     */
    int getY() const;

    /**
     * @brief Set the ball's horizontal velocity
     * 
     * @param dx Change in x-position per update
     */
    void setVelocityX(int dx);

    /**
     * @brief Set the ball's vertical velocity
     * 
     * @param dy Change in y-position per update
     */
    void setVelocityY(int dy);

    /**
     * @brief Get the ball's horizontal velocity
     * 
     * @return int Horizontal velocity
     */
    int getVelocityX() const;

    /**
     * @brief Get the ball's vertical velocity
     * 
     * @return int Vertical velocity
     */
    int getVelocityY() const;

private:
    // Ball position
    int x_;
    int y_;
    
    // Ball velocity
    int dx_;  // Change in x per move
    int dy_;  // Change in y per move
};

#endif // BALL_H