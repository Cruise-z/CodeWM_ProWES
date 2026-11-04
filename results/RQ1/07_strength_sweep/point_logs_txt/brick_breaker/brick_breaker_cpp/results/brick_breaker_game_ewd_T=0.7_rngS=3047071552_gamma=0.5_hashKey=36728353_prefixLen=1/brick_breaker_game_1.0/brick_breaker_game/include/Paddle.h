#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * The Paddle class handles the paddle's position, movement,
 * and related properties within the game.
 */
class Paddle {
private:
    int x_position;    ///< Current X coordinate of the paddle
    int y_position;    ///< Current Y coordinate of the paddle
    int width;         ///< Width of the paddle
    int height;        ///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object with default values
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle to the left
     * 
     * Updates the paddle's X position to move it leftward
     */
    void moveLeft();

    /**
     * @brief Move the paddle to the right
     * 
     * Updates the paddle's X position to move it rightward
     */
    void moveRight();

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