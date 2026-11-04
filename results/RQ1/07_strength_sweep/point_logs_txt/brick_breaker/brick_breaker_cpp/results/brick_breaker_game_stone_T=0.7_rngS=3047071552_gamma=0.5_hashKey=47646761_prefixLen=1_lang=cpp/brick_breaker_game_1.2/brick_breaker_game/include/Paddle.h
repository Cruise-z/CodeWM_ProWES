#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the paddle's position, size, and movement.
 * It provides methods for moving the paddle and accessing its properties.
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
    Paddle(float x = 0.0f, float y = 0.0f, float width = 100.0f, float height = 20.0f);

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle() = default;

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to move it left by a fixed amount.
     */
    void move_left();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it right by a fixed amount.
     */
    void move_right();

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

private:
    float x_;      ///< Current x position
    float y_;      ///< Current y position
    float width_;  ///< Width of the paddle
    float height_; ///< Height of the paddle
};

#endif // PADDLE_H