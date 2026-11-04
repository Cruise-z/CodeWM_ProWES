#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * This class encapsulates the ball's position, velocity, and size.
 * It provides methods for moving the ball and retrieving its properties.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Horizontal velocity
     * @param dy Vertical velocity
     * @param width Width of the ball
     * @param height Height of the ball
     */
    Ball(float x = 0.0f, float y = 0.0f, float dx = 0.0f, float dy = 0.0f, 
         float width = 10.0f, float height = 10.0f);

    /**
     * @brief Destroy the Ball object
     */
    ~Ball() = default;

    /**
     * @brief Move the ball according to its velocity
     * 
     * Updates the ball's position based on its current velocity.
     */
    void move();

    /**
     * @brief Get the current x coordinate
     * 
     * @return float X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate
     * 
     * @return float Y coordinate
     */
    float getY() const;

    /**
     * @brief Get the horizontal velocity
     * 
     * @return float Horizontal velocity
     */
    float getDX() const;

    /**
     * @brief Get the vertical velocity
     * 
     * @return float Vertical velocity
     */
    float getDY() const;

    /**
     * @brief Get the width of the ball
     * 
     * @return float Width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the ball
     * 
     * @return float Height
     */
    float getHeight() const;

    /**
     * @brief Set the x coordinate
     * 
     * @param x New x coordinate
     */
    void setX(float x);

    /**
     * @brief Set the y coordinate
     * 
     * @param y New y coordinate
     */
    void setY(float y);

    /**
     * @brief Set the horizontal velocity
     * 
     * @param dx New horizontal velocity
     */
    void setDX(float dx);

    /**
     * @brief Set the vertical velocity
     * 
     * @param dy New vertical velocity
     */
    void setDY(float dy);

private:
    float x_;      ///< Current x coordinate
    float y_;      ///< Current y coordinate
    float dx_;     ///< Horizontal velocity
    float dy_;     ///< Vertical velocity
    float width_;  ///< Width of the ball
    float height_; ///< Height of the ball
};

#endif // BALL_H