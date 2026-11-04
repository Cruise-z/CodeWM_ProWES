#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Paddle class represents the paddle in the Pong game.
 * It handles the paddle's position and movement.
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
     * @brief Move the paddle left.
     * 
     * This method updates the paddle's x position to move it left.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right.
     * 
     * This method updates the paddle's x position to move it right.
     */
    void moveRight();

    /**
     * @brief Get the current x position of the paddle.
     * 
     * @return float The x coordinate of the paddle.
     */
    float getX() const;

    /**
     * @brief Get the current y position of the paddle.
     * 
     * @return float The y coordinate of the paddle.
     */
    float getY() const;

    /**
     * @brief Set the position of the paddle.
     * 
     * @param x The new x coordinate.
     * @param y The new y coordinate.
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the width of the paddle.
     * 
     * @return float The width of the paddle.
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle.
     * 
     * @return float The height of the paddle.
     */
    float getHeight() const;

private:
    // Paddle properties
    float x_;      /**< Current x position */
    float y_;      /**< Current y position */
    float width_;  /**< Width of the paddle */
    float height_; /**< Height of the paddle */
};

#endif // PADDLE_H