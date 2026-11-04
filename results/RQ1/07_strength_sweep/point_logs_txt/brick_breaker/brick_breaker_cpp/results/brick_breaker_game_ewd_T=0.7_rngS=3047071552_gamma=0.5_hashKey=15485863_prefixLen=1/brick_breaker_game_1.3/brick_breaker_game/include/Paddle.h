#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the paddle's position, size, and movement
 * and provides methods for moving the paddle and updating its state.
 */
class Paddle {
private:
    int x_;          ///< X coordinate of the paddle's top-left corner
    int y_;          ///< Y coordinate of the paddle's top-left corner
    int width_;      ///< Width of the paddle
    int height_;     ///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object
     * 
     * @param x Initial x coordinate of the top-left corner
     * @param y Initial y coordinate of the top-left corner
     * @param width Width of the paddle (default: 100)
     * @param height Height of the paddle (default: 20)
     */
    Paddle(int x, int y, int width = 100, int height = 20);

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's x position to move it left by a fixed amount.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's x position to move it right by a fixed amount.
     */
    void moveRight();

    /**
     * @brief Get the current x coordinate
     * 
     * @return int The x coordinate of the paddle's top-left corner
     */
    int getX() const;

    /**
     * @brief Get the current y coordinate
     * 
     * @return int The y coordinate of the paddle's top-left corner
     */
    int getY() const;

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

    /**
     * @brief Set the position of the paddle
     * 
     * @param x New x coordinate of the top-left corner
     * @param y New y coordinate of the top-left corner
     */
    void setPosition(int x, int y);
};

#endif // PADDLE_H