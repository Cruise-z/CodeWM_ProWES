#ifndef PADDLE_H
#define PADDLE_H

#include <utility>

/**
 * @brief Represents the paddle in the game
 * 
 * This class handles the paddle's position and movement logic.
 */
class Paddle {
private:
    std::pair<int, int> position;  ///< Current position of the paddle (x, y)
    int width;                     ///< Width of the paddle
    int height;                    ///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle at the bottom center of the screen.
     */
    Paddle();

    /**
     * @brief Get the current position of the paddle
     * 
     * @return std::pair<int, int> The (x, y) position of the paddle
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x The x coordinate
     * @param y The y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to move it leftward.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it rightward.
     */
    void moveRight();

    /**
     * @brief Get the width of the paddle
     * 
     * @return int The width of the paddle
     */
    int getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return int The height of the paddle
     */
    int getHeight() const;
};

#endif // PADDLE_H