#ifndef PADDLE_H
#define PADDLE_H

/**
 * @file Paddle.h
 * @brief Header file for the Paddle class that represents the paddle in the Pong game.
 */

/**
 * @class Paddle
 * @brief Represents the paddle entity in the Pong game.
 * 
 * This class encapsulates the state and behavior of the paddle,
 * including its position, size, and movement logic.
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
     * @brief Move the paddle up.
     * 
     * Updates the paddle's position by moving it upwards.
     */
    void moveUp();

    /**
     * @brief Move the paddle down.
     * 
     * Updates the paddle's position by moving it downwards.
     */
    void moveDown();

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
     * @param x The new X coordinate
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the paddle.
     * 
     * @param y The new Y coordinate
     */
    void setY(float y);

    /**
     * @brief Reset the paddle to its initial position.
     */
    void reset();
};

#endif // PADDLE_H