#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class handles the paddle's position, size, and movement logic.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object
     * 
     * @param x Initial x position
     * @param y Initial y position
     * @param width Width of the paddle
     * @param height Height of the paddle
     */
    Paddle(float x, float y, float width, float height);

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle() = default;

    /**
     * @brief Move the paddle up
     * 
     * Updates the paddle's position to move it upward.
     */
    void move_up();

    /**
     * @brief Move the paddle down
     * 
     * Updates the paddle's position to move it downward.
     */
    void move_down();

    /**
     * @brief Get the current x position of the paddle
     * 
     * @return float The x position
     */
    float get_x() const;

    /**
     * @brief Get the current y position of the paddle
     * 
     * @return float The y position
     */
    float get_y() const;

    /**
     * @brief Get the width of the paddle
     * 
     * @return float The width
     */
    float get_width() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return float The height
     */
    float get_height() const;

private:
    float x_;       ///< Current x position
    float y_;       ///< Current y position
    float width_;   ///< Width of the paddle
    float height_;  ///< Height of the paddle
};

#endif // PADDLE_H