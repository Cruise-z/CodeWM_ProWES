#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game.
 * 
 * This class encapsulates the paddle's position, size, and movement capabilities.
 * It provides methods for moving the paddle and accessing its properties.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object with default properties.
     * 
     * Initializes the paddle with default position (0, 0), width (100), and height (20).
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with specified properties.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param width Width of the paddle
     * @param height Height of the paddle
     */
    Paddle(float x, float y, float width = 100.0f, float height = 20.0f);

    /**
     * @brief Move the paddle up.
     * 
     * Updates the paddle's position to move it upward by a fixed amount.
     * This method should be called when the player presses the up arrow key.
     */
    void moveUp();

    /**
     * @brief Move the paddle down.
     * 
     * Updates the paddle's position to move it downward by a fixed amount.
     * This method should be called when the player presses the down arrow key.
     */
    void moveDown();

    /**
     * @brief Get the current x coordinate of the paddle.
     * 
     * @return float The x coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate of the paddle.
     * 
     * @return float The y coordinate
     */
    float getY() const;

    /**
     * @brief Get the width of the paddle.
     * 
     * @return float The width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle.
     * 
     * @return float The height
     */
    float getHeight() const;

    /**
     * @brief Set the position of the paddle.
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(float x, float y);

private:
    float x_;      ///< Current x coordinate
    float y_;      ///< Current y coordinate
    float width_;  ///< Width of the paddle
    float height_; ///< Height of the paddle
    static constexpr float kMoveStep_ = 10.0f; ///< Movement step for paddle
};

#endif // PADDLE_H