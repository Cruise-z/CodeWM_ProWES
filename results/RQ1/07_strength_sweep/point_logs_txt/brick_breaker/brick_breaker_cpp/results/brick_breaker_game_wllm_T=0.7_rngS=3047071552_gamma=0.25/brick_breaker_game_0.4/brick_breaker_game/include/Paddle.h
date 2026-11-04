#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the paddle's position, size, and movement behavior.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle with default position (0, 0) and size (100, 20).
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to move it leftward.
     * This method should be called each frame when the player presses the left key.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it rightward.
     * This method should be called each frame when the player presses the right key.
     */
    void moveRight();

    /**
     * @brief Get the paddle's x position
     * 
     * @return float The x coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Get the paddle's y position
     * 
     * @return float The y coordinate of the paddle's position
     */
    float getY() const;

    /**
     * @brief Get the paddle's width
     * 
     * @return float The width of the paddle
     */
    float getWidth() const;

    /**
     * @brief Get the paddle's height
     * 
     * @return float The height of the paddle
     */
    float getHeight() const;

    /**
     * @brief Set the paddle's position
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the paddle's dimensions
     * 
     * @param width The new width of the paddle
     * @param height The new height of the paddle
     */
    void setSize(float width, float height);

private:
    // Paddle position
    float x_;
    float y_;
    
    // Paddle dimensions
    float width_;
    float height_;
};

#endif // PADDLE_H