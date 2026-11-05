#ifndef PADDLE_H
#define PADDLE_H

/**
 * @file Paddle.h
 * @brief Header file for the Paddle class that represents the paddle in the Pong game.
 * 
 * This file declares the Paddle class which handles the paddle's position,
 * size, and movement within the game space.
 */

/**
 * @class Paddle
 * @brief Represents the paddle entity in the Pong game.
 * 
 * The Paddle class manages the paddle's properties such as position and dimensions,
 * and provides methods for updating its state during gameplay.
 */
class Paddle {
private:
    float x_;          ///< X coordinate of the paddle's position
    float y_;          ///< Y coordinate of the paddle's position
    float width_;      ///< Width of the paddle
    float height_;     ///< Height of the paddle
    float speed_;      ///< Movement speed of the paddle

public:
    /**
     * @brief Construct a new Paddle object with default parameters.
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object.
     */
    ~Paddle() = default;

    /**
     * @brief Move the paddle up.
     * 
     * Updates the paddle's Y position to move it upwards,
     * respecting boundary constraints.
     * 
     * @return void
     */
    void move_up();

    /**
     * @brief Move the paddle down.
     * 
     * Updates the paddle's Y position to move it downwards,
     * respecting boundary constraints.
     * 
     * @return void
     */
    void move_down();

    /**
     * @brief Get the current X position of the paddle.
     * 
     * @return float The X coordinate of the paddle
     */
    float get_x() const;

    /**
     * @brief Get the current Y position of the paddle.
     * 
     * @return float The Y coordinate of the paddle
     */
    float get_y() const;

    /**
     * @brief Get the width of the paddle.
     * 
     * @return float The width of the paddle
     */
    float get_width() const;

    /**
     * @brief Get the height of the paddle.
     * 
     * @return float The height of the paddle
     */
    float get_height() const;

    /**
     * @brief Set the position of the paddle.
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void set_position(float x, float y);
};

#endif // PADDLE_H