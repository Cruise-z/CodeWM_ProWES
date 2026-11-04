#ifndef PADDLE_H
#define PADDLE_H

#include <string>

/**
 * @brief Paddle class represents the paddle entity in the game.
 *        It handles the paddle's position, movement, and related properties.
 */
class Paddle {
private:
    double x_;      ///< X coordinate of the paddle's position
    double y_;      ///< Y coordinate of the paddle's position
    double width_;  ///< Width of the paddle
    double height_; ///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object with default parameters
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle() = default;

    /**
     * @brief Get the current X position of the paddle
     * @return double X coordinate
     */
    double getX() const;

    /**
     * @brief Get the current Y position of the paddle
     * @return double Y coordinate
     */
    double getY() const;

    /**
     * @brief Set the position of the paddle
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(double x, double y);

    /**
     * @brief Move the paddle horizontally
     * @param deltaX Change in X position
     * @return std::string Status message
     */
    std::string move(double deltaX);

    /**
     * @brief Get the width of the paddle
     * @return double Width
     */
    double getWidth() const;

    /**
     * @brief Set the width of the paddle
     * @param width New width value
     */
    void setWidth(double width);

    /**
     * @brief Get the height of the paddle
     * @return double Height
     */
    double getHeight() const;

    /**
     * @brief Set the height of the paddle
     * @param height New height value
     */
    void setHeight(double height);
};

#endif // PADDLE_H