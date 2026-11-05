#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class manages the paddle's position, size, and movement
 * within the game space.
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
     * @brief Construct a new Paddle object with default settings
     * 
     * Initializes the paddle at the bottom center of the screen with
     * default size and speed.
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
     * @brief Reset the paddle to its initial position
     * 
     * Sets the paddle back to the bottom center of the screen.
     */
    void reset();
};

#endif // PADDLE_H