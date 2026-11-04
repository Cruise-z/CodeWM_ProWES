/*
 * Paddle.h
 *
 * Header file for the Paddle class which represents the player's paddle.
 * This class handles the paddle's position, movement, and dimensions.
 */

#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Class representing the player's paddle.
 *
 * The Paddle class manages the paddle's position, movement, and dimensions
 * within the Pong game.
 */
class Paddle {
private:
    float x_;      ///< X coordinate of the paddle's position
    float y_;      ///< Y coordinate of the paddle's position
    float width_;  ///< Width of the paddle
    float height_; ///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object at the specified position with default dimensions.
     *
     * @param x Initial X position
     * @param y Initial Y position
     */
    explicit Paddle(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Construct a new Paddle object at the specified position with specified dimensions.
     *
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Width of the paddle
     * @param height Height of the paddle
     */
    Paddle(float x, float y, float width, float height);

    /**
     * @brief Move the paddle upward.
     *
     * @param distance Distance to move upward
     */
    void moveUp(float distance);

    /**
     * @brief Move the paddle downward.
     *
     * @param distance Distance to move downward
     */
    void moveDown(float distance);

    /**
     * @brief Get the current X position of the paddle.
     *
     * @return float X position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the paddle.
     *
     * @return float Y position
     */
    float getY() const;

    /**
     * @brief Get the width of the paddle.
     *
     * @return float Width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle.
     *
     * @return float Height
     */
    float getHeight() const;

    /**
     * @brief Set the X position of the paddle.
     *
     * @param x New X position
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the paddle.
     *
     * @param y New Y position
     */
    void setY(float y);
};

#endif // PADDLE_H