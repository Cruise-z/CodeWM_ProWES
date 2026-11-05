#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the properties and behavior of the game paddle,
 * including its position, movement, and related functionalities.
 */
class Paddle {
private:
    int x_;      ///< X coordinate of the paddle's position
    int y_;      ///< Y coordinate of the paddle's position
    int width_;  ///< Width of the paddle
    int height_; ///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object with default position and size
     */
    Paddle();

    /**
     * @brief Get the current X position of the paddle
     * 
     * @return int X coordinate
     */
    int getX() const;

    /**
     * @brief Get the current Y position of the paddle
     * 
     * @return int Y coordinate
     */
    int getY() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Move the paddle to the left
     * 
     * This function updates the paddle's X position to move it leftward.
     */
    void moveLeft();

    /**
     * @brief Move the paddle to the right
     * 
     * This function updates the paddle's X position to move it rightward.
     */
    void moveRight();
};

#endif // PADDLE_H