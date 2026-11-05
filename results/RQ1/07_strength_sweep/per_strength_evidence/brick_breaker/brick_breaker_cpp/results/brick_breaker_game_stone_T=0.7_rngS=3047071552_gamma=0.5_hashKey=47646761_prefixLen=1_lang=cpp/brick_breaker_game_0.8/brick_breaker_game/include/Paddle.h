#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * The Paddle class handles the paddle's position, size, and movement
 * within the game environment.
 */
class Paddle {
private:
    float x_;     ///< X coordinate of the paddle's position
    float y_;     ///< Y coordinate of the paddle's position
    float width_; ///< Width of the paddle
    float height_;///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Paddle width
     * @param height Paddle height
     */
    Paddle(float x = 0.0f, float y = 0.0f, float width = 100.0f, float height = 20.0f);

    /**
     * @brief Get the current X position
     * 
     * @return float X position
     */
    float getX() const;

    /**
     * @brief Get the current Y position
     * 
     * @return float Y position
     */
    float getY() const;

    /**
     * @brief Get the paddle width
     * 
     * @return float Paddle width
     */
    float getWidth() const;

    /**
     * @brief Get the paddle height
     * 
     * @return float Paddle height
     */
    float getHeight() const;

    /**
     * @brief Set the paddle's position
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the paddle horizontally
     * 
     * Updates the paddle's X position by the specified delta.
     * This method should be called each frame to handle user input.
     * 
     * @param deltaX Change in X position
     */
    void move(float deltaX);
};

#endif // PADDLE_H