#ifndef PADDLE_H
#define PADDLE_H

/**
 * @file Paddle.h
 * @brief Header file for the Paddle class that represents the paddle in the Pong game.
 * 
 * This file declares the Paddle class which handles the paddle's position,
 * movement, and boundaries within the game space.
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
    float speed_;      ///< Speed of the paddle movement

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
     * @brief Move the paddle up or down based on input.
     * 
     * Updates the paddle's Y position based on its speed and direction.
     * 
     * @param direction Direction of movement: positive for up, negative for down
     * @return void
     */
    void move(float direction);

    /**
     * @brief Get the current X position of the paddle.
     * 
     * @return float The X coordinate of the paddle
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the paddle.
     * 
     * @return float The Y coordinate of the paddle
     */
    float getY() const;

    /**
     * @brief Get the width of the paddle.
     * 
     * @return float The width of the paddle
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle.
     * 
     * @return float The height of the paddle
     */
    float getHeight() const;

    /**
     * @brief Set the X position of the paddle.
     * 
     * @param x New X coordinate
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the paddle.
     * 
     * @param y New Y coordinate
     */
    void setY(float y);

    /**
     * @brief Set the width of the paddle.
     * 
     * @param width New width value
     */
    void setWidth(float width);

    /**
     * @brief Set the height of the paddle.
     * 
     * @param height New height value
     */
    void setHeight(float height);

    /**
     * @brief Set the speed of the paddle.
     * 
     * @param speed New speed value
     */
    void setSpeed(float speed);
};

#endif // PADDLE_H