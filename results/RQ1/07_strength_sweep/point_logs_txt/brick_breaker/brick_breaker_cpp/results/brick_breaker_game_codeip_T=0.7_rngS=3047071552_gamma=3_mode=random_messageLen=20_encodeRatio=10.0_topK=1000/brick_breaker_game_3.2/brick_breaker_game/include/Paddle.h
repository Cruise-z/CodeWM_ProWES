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
     * @brief Move the paddle based on input
     * @return std::string Movement status message
     */
    std::string move();

    /**
     * @brief Get the current X position of the paddle
     * @return float X position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the paddle
     * @return float Y position
     */
    float getY() const;

    /**
     * @brief Get the width of the paddle
     * @return float Width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle
     * @return float Height
     */
    float getHeight() const;

    /**
     * @brief Set the X position of the paddle
     * @param x New X position
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the paddle
     * @param y New Y position
     */
    void setY(float y);

    /**
     * @brief Set the width of the paddle
     * @param width New width
     */
    void setWidth(float width);

    /**
     * @brief Set the height of the paddle
     * @param height New height
     */
    void setHeight(float height);

private:
    // Paddle position
    float x_;
    float y_;

    // Paddle dimensions
    float width_;
    float height_;
};

#endif // PADDLE_H