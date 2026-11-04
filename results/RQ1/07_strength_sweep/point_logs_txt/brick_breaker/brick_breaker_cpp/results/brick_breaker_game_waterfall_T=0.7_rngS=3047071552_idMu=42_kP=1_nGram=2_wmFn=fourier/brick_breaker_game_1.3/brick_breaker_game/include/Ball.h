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
     * Updates the ball's position based on its velocity vector
     */
    void move();

    /**
     * @brief Set the ball's position
     * 
     * @param x X coordinate of the ball's position
     * @param y Y coordinate of the ball's position
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the ball's current X position
     * 
     * @return int Current X position
     */
    int getX() const;

    /**
     * @brief Get the ball's current Y position
     * 
     * @return int Current Y position
     */
    int getY() const;

    /**
     * @brief Set the ball's velocity
     * 
     * @param dx Change in X position per frame
     * @param dy Change in Y position per frame
     */
    void setVelocity(int dx, int dy);

    /**
     * @brief Get the ball's current X velocity
     * 
     * @return int Current X velocity
     */
    int getDx() const;

    /**
     * @brief Get the ball's current Y velocity
     * 
     * @return int Current Y velocity
     */
    int getDy() const;

    /**
     * @brief Reverse the ball's horizontal velocity
     * 
     * Used when the ball hits a wall or paddle
     */
    void reverseX();

    /**
     * @brief Reverse the ball's vertical velocity
     * 
     * Used when the ball hits a wall or ceiling/floor
     */
    void reverseY();

private:
    // Ball position
    int x_;
    int y_;
    
    // Ball velocity
    int dx_;  // change in x per frame
    int dy_;  // change in y per frame
};

#endif // BALL_H