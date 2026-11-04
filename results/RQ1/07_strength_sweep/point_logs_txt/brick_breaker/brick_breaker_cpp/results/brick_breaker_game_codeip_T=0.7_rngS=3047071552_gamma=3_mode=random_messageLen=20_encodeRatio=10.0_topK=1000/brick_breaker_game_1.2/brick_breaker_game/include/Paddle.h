#ifndef PADDLE_H
#define PADDLE_H

#include <utility>

/**
 * @brief Represents the paddle in the game
 * 
 * The Paddle class handles the paddle's position, movement, and related properties.
 */
class Paddle {
private:
    double x_;     ///< X coordinate of the paddle's position
    double y_;     ///< Y coordinate of the paddle's position
    double width_; ///< Width of the paddle
    double height_;///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle with default position (0, 0), width (100), and height (20).
     */
    Paddle();

    /**
     * @brief Get the current position of the paddle
     * 
     * @return std::pair<double, double> The (x, y) position of the paddle
     */
    std::pair<double, double> getPosition() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(double x, double y);

    /**
     * @brief Move the paddle to the right
     * 
     * Updates the paddle's x position to move it right by a fixed amount.
     */
    void moveRight();

    /**
     * @brief Move the paddle to the left
     * 
     * Updates the paddle's x position to move it left by a fixed amount.
     */
    void moveLeft();
};

#endif // PADDLE_H