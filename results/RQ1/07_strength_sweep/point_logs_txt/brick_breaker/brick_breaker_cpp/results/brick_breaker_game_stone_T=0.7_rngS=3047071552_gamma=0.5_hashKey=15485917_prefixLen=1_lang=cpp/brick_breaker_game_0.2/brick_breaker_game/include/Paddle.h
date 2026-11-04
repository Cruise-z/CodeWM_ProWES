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
    float x_;     ///< X coordinate of the paddle's position
    float y_;     ///< Y coordinate of the paddle's position
    float width_; ///< Width of the paddle
    float height_;///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object with default properties
     * 
     * Creates a paddle with default position at (0, 0), width of 100.0f,
     * and height of 20.0f.
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with custom properties
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Paddle width
     * @param height Paddle height
     */
    Paddle(float x, float y, float width, float height);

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
     * @brief Set the position of the paddle
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the paddle horizontally
     * 
     * Updates the paddle's X position by the specified amount.
     * This method should be called to handle user input or AI movement.
     * 
     * @param deltaX Change in X position
     */
    void move(float deltaX);
};

#endif // PADDLE_H