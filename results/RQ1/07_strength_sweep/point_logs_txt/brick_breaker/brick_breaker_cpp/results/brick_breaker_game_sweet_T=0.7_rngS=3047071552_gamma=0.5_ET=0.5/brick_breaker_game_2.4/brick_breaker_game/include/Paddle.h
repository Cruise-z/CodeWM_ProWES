#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the paddle's properties and behavior,
 * including its position, movement, and rendering.
 */
class Paddle {
private:
    int x_;          ///< X coordinate of the paddle's position
    int y_;          ///< Y coordinate of the paddle's position
    int width_;      ///< Width of the paddle
    int height_;     ///< Height of the paddle
    int speed_;      ///< Movement speed of the paddle

public:
    /**
     * @brief Construct a new Paddle object with default parameters
     * 
     * Creates a paddle with default position at (0, 0), 
     * dimensions of 80x10, and a speed of 5.
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with specified parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Paddle width
     * @param height Paddle height
     * @param speed Movement speed
     */
    Paddle(int x, int y, int width, int height, int speed);

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to move it leftward
     * based on its speed.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it rightward
     * based on its speed.
     */
    void moveRight();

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
     * @brief Get the width of the paddle
     * 
     * @return int Width
     */
    int getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return int Height
     */
    int getHeight() const;

    /**
     * @brief Set the paddle's position
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the paddle's speed
     * 
     * @return int Speed
     */
    int getSpeed() const;
};

#endif // PADDLE_H