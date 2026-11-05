#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class encapsulates the state and behavior of the game paddle,
 * including its position, size, and movement logic.
 */
class Paddle {
private:
    float x_;         ///< X coordinate of the paddle's position
    float y_;         ///< Y coordinate of the paddle's position
    float width_;     ///< Width of the paddle
    float height_;    ///< Height of the paddle
    float speed_;     ///< Movement speed of the paddle

public:
    /**
     * @brief Construct a new Paddle object with default parameters
     * 
     * Initializes the paddle with default position at (0, 0),
     * size 100x20, and speed 5.0f.
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with custom parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Width of the paddle
     * @param height Height of the paddle
     * @param speed Movement speed of the paddle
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
     * @return float Paddle width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return float Paddle height
     */
    float getHeight() const;

    /**
     * @brief Get the movement speed of the paddle
     * 
     * @return float Paddle speed
     */
    float getSpeed() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the paddle up
     * 
     * Moves the paddle upward by its speed amount.
     */
    void moveUp();

    /**
     * @brief Move the paddle down
     * 
     * Moves the paddle downward by its speed amount.
     */
    void moveDown();
};

#endif // PADDLE_H