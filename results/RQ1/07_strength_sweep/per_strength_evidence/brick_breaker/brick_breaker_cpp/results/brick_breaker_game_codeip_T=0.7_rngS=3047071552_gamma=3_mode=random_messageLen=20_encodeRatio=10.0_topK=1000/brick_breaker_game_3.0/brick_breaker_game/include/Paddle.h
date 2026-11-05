#ifndef PADDLE_H
#define PADDLE_H

#include <string>

/**
 * @brief Paddle class represents the paddle entity in the game.
 *        It handles the paddle's position and movement.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object with default position.
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle based on input direction.
     * @param direction The movement direction (-1 for left, 1 for right, 0 for no movement)
     * @return std::string Status message indicating the result of the movement
     */
    std::string move(int direction);

    /**
     * @brief Get the current x position of the paddle.
     * @return float The x coordinate of the paddle
     */
    float get_x() const;

    /**
     * @brief Get the current y position of the paddle.
     * @return float The y coordinate of the paddle
     */
    float get_y() const;

    /**
     * @brief Set the x position of the paddle.
     * @param x The new x coordinate
     */
    void set_x(float x);

    /**
     * @brief Set the y position of the paddle.
     * @param y The new y coordinate
     */
    void set_y(float y);

    /**
     * @brief Get the width of the paddle.
     * @return float The width of the paddle
     */
    float get_width() const;

    /**
     * @brief Get the height of the paddle.
     * @return float The height of the paddle
     */
    float get_height() const;

private:
    // Paddle position
    float x_;
    float y_;

    // Paddle dimensions
    float width_;
    float height_;
};

#endif // PADDLE_H