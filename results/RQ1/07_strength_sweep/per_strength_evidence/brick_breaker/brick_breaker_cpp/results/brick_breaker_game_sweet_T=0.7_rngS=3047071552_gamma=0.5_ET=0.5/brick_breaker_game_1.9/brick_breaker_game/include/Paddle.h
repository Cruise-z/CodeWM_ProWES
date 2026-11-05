#ifndef PADDLE_H
#define PADDLE_H

#include <utility>

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the paddle's position, width, height, and movement logic.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle at the bottom center of the screen.
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle to the left
     * 
     * Updates the paddle's position to move it leftward.
     * This method should be called each frame when the left arrow key is pressed.
     */
    void moveLeft();

    /**
     * @brief Move the paddle to the right
     * 
     * Updates the paddle's position to move it rightward.
     * This method should be called each frame when the right arrow key is pressed.
     */
    void moveRight();

    /**
     * @brief Get the current position of the paddle
     * 
     * @return std::pair<int, int> The x and y coordinates of the paddle's top-left corner
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x The new x coordinate of the top-left corner
     * @param y The new y coordinate of the top-left corner
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the width of the paddle
     * 
     * @return int The width of the paddle in pixels
     */
    int getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return int The height of the paddle in pixels
     */
    int getHeight() const;

private:
    // Paddle position (top-left corner coordinates)
    std::pair<int, int> position_;
    
    // Paddle dimensions
    static constexpr int WIDTH_ = 100;
    static constexpr int HEIGHT_ = 20;
};

#endif // PADDLE_H