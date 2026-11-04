#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the player paddle in the Pong game
 * 
 * The Paddle class handles the paddle's position, size, and movement
 * within the game environment.
 */
class Paddle {
private:
    float x_;       ///< X coordinate of the paddle's left edge
    float y_;       ///< Y coordinate of the paddle's top edge
    float width_;   ///< Width of the paddle
    float height_;  ///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object
     * 
     * @param x Initial x coordinate of the paddle's left edge
     * @param y Initial y coordinate of the paddle's top edge
     * @param width Width of the paddle (default: 100.0f)
     * @param height Height of the paddle (default: 20.0f)
     */
    Paddle(float x, float y, float width = 100.0f, float height = 20.0f);

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's x position to move it leftward.
     * This method should be called each frame when the player presses the left key.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's x position to move it rightward.
     * This method should be called each frame when the player presses the right key.
     */
    void moveRight();

    /**
     * @brief Get the current x coordinate
     * 
     * @return float X coordinate of the paddle's left edge
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate
     * 
     * @return float Y coordinate of the paddle's top edge
     */
    float getY() const;

    /**
     * @brief Get the paddle width
     * 
     * @return float Width of the paddle
     */
    float getWidth() const;

    /**
     * @brief Get the paddle height
     * 
     * @return float Height of the paddle
     */
    float getHeight() const;

    /**
     * @brief Get the center x coordinate
     * 
     * @return float X coordinate of the paddle's center
     */
    float getCenterX() const;

    /**
     * @brief Get the center y coordinate
     * 
     * @return float Y coordinate of the paddle's center
     */
    float getCenterY() const;
};

#endif // PADDLE_H