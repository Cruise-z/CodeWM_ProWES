#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class handles the paddle's position, movement, and boundary checking.
 */
class Paddle {
private:
    float x_;          ///< X coordinate of the paddle's position
    float y_;          ///< Y coordinate of the paddle's position
    float width_;      ///< Width of the paddle
    float height_;     ///< Height of the paddle
    float speed_;      ///< Speed of the paddle movement

public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle with default position, size, and speed.
     */
    Paddle();

    /**
     * @brief Get the current X position of the paddle
     * 
     * @return float The X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the paddle
     * 
     * @return float The Y coordinate
     */
    float getY() const;

    /**
     * @brief Get the width of the paddle
     * 
     * @return float The width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return float The height
     */
    float getHeight() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to the left by its speed.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to the right by its speed.
     */
    void moveRight();

    /**
     * @brief Get the paddle's speed
     * 
     * @return float The speed of the paddle
     */
    float getSpeed() const;

    /**
     * @brief Set the paddle's speed
     * 
     * @param speed New speed value
     */
    void setSpeed(float speed);
};

#endif // PADDLE_H