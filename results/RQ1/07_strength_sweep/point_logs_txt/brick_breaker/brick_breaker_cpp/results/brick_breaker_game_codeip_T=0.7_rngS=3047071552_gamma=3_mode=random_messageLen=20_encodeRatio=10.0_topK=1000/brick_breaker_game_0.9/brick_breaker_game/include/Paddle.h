#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * The Paddle class handles the paddle's position, movement, and related properties.
 */
class Paddle {
private:
    int x_;      ///< X coordinate of the paddle's position
    int y_;      ///< Y coordinate of the paddle's position
    int width_;  ///< Width of the paddle
    int height_; ///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle at the bottom center of the screen.
     */
    Paddle();

    /**
     * @brief Move the paddle to the right
     * 
     * Updates the paddle's X position to move it right.
     */
    void moveRight();

    /**
     * @brief Move the paddle to the left
     * 
     * Updates the paddle's X position to move it left.
     */
    void moveLeft();

    /**
     * @brief Get the current X position of the paddle
     * 
     * @return int The X coordinate
     */
    int getPositionX() const;

    /**
     * @brief Get the current Y position of the paddle
     * 
     * @return int The Y coordinate
     */
    int getPositionY() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the width of the paddle
     * 
     * @return int The width
     */
    int getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return int The height
     */
    int getHeight() const;
};

#endif // PADDLE_H