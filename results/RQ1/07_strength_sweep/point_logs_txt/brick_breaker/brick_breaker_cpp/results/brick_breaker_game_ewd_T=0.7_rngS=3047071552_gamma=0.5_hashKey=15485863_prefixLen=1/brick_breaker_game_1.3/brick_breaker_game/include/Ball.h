#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * This class encapsulates the ball's position, velocity, and size
 * and provides methods for moving the ball and updating its state.
 */
class Ball {
private:
    int x_;          ///< X coordinate of the ball's center
    int y_;          ///< Y coordinate of the ball's center
    int dx_;         ///< Horizontal velocity (pixels per frame)
    int dy_;         ///< Vertical velocity (pixels per frame)
    int width_;      ///< Width of the ball
    int height_;     ///< Height of the ball

public:
    /**
     * @brief Construct a new Ball object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Horizontal velocity
     * @param dy Vertical velocity
     * @param width Width of the ball (default: 10)
     * @param height Height of the ball (default: 10)
     */
    Ball(int x, int y, int dx, int dy, int width = 10, int height = 10);

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     */
    void move();

    /**
     * @brief Get the current x coordinate
     * 
     * @return int The x coordinate of the ball's center
     */
    int getX() const;

    /**
     * @brief Get the current y coordinate
     * 
     * @return int The y coordinate of the ball's center
     */
    int getY() const;

    /**
     * @brief Get the width of the ball
     * 
     * @return int The width of the ball
     */
    int getWidth() const;

    /**
     * @brief Get the height of the ball
     * 
     * @return int The height of the ball
     */
    int getHeight() const;

    /**
     * @brief Get the horizontal velocity
     * 
     * @return int The horizontal velocity
     */
    int getDX() const;

    /**
     * @brief Get the vertical velocity
     * 
     * @return int The vertical velocity
     */
    int getDY() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Set the velocity of the ball
     * 
     * @param dx New horizontal velocity
     * @param dy New vertical velocity
     */
    void setVelocity(int dx, int dy);

    /**
     * @brief Reverse the horizontal velocity
     * 
     * This is typically used when the ball hits a wall or paddle.
     */
    void reverseDX();

    /**
     * @brief Reverse the vertical velocity
     * 
     * This is typically used when the ball hits a wall or the ceiling.
     */
    void reverseDY();
};

#endif // BALL_H