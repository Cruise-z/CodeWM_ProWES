#ifndef BALL_H
#define BALL_H

/**
 * @brief Represents the ball in the game
 * 
 * This class encapsulates the ball's position, velocity, and size.
 * It provides methods for moving the ball and accessing its properties.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object
     * 
     * @param x Initial x position
     * @param y Initial y position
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
     * @brief Get the current x position
     * 
     * @return float The x position
     */
    float get_x() const;

    /**
     * @brief Get the current y position
     * 
     * @return float The y position
     */
    float get_y() const;

    /**
     * @brief Get the horizontal velocity
     * 
     * @return float The horizontal velocity
     */
    float get_dx() const;

    /**
     * @brief Get the vertical velocity
     * 
     * @return float The vertical velocity
     */
    float get_dy() const;

    /**
     * @brief Get the width of the ball
     * 
     * @return float The width
     */
    float get_width() const;

    /**
     * @brief Get the height of the ball
     * 
     * @return float The height
     */
    float get_height() const;

    /**
     * @brief Set the x position
     * 
     * @param x The new x position
     */
    void set_x(float x);

    /**
     * @brief Set the y position
     * 
     * @param y The new y position
     */
    void set_y(float y);

    /**
     * @brief Set the horizontal velocity
     * 
     * @param dx The new horizontal velocity
     */
    void set_dx(float dx);

    /**
     * @brief Set the vertical velocity
     * 
     * @param dy The new vertical velocity
     */
    void set_dy(float dy);

private:
    float x_;      ///< Current x position
    float y_;      ///< Current y position
    float dx_;     ///< Horizontal velocity
    float dy_;     ///< Vertical velocity
    float width_;  ///< Width of the ball
    float height_; ///< Height of the ball
};

#endif // BALL_H