#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * The Paddle class handles the paddle's position, size, and movement
 * within the game environment. It responds to user input to control
 * the paddle's position on the screen.
 */
class Paddle {
private:
    float x_;           ///< X coordinate of the paddle's position
    float y_;           ///< Y coordinate of the paddle's position
    float width_;       ///< Width of the paddle
    float height_;      ///< Height of the paddle
    float speed_;       ///< Speed of the paddle movement

public:
    /**
     * @brief Construct a new Paddle object with default parameters
     * 
     * Initializes the paddle at the bottom center of the screen with
     * default dimensions and speed.
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with custom parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Width of the paddle
     * @param height Height of the paddle
     * @param speed Movement speed
     */
    Paddle(float x, float y, float width, float height, float speed);

    /**
     * @brief Get the current X position of the paddle
     * 
     * @return float X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the paddle
     * 
     * @return float Y coordinate
     */
    float getY() const;

    /**
     * @brief Get the width of the paddle
     * 
     * @return float Width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return float Height
     */
    float getHeight() const;

    /**
     * @brief Get the speed of the paddle
     * 
     * @return float Speed
     */
    float getSpeed() const;

    /**
     * @brief Set the X position of the paddle
     * 
     * @param x New X coordinate
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the paddle
     * 
     * @param y New Y coordinate
     */
    void setY(float y);

    /**
     * @brief Set the position of the paddle
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the paddle up
     * 
     * Moves the paddle upward by its speed amount. This method should be
     * called when the user presses the up key.
     * 
     * @return bool True if movement was successful, false otherwise
     */
    bool moveUp();

    /**
     * @brief Move the paddle down
     * 
     * Moves the paddle downward by its speed amount. This method should be
     * called when the user presses the down key.
     * 
     * @return bool True if movement was successful, false otherwise
     */
    bool moveDown();

    /**
     * @brief Reset the paddle to its starting position
     * 
     * Resets the paddle to the bottom center of the screen.
     */
    void reset();
};

#endif // PADDLE_H