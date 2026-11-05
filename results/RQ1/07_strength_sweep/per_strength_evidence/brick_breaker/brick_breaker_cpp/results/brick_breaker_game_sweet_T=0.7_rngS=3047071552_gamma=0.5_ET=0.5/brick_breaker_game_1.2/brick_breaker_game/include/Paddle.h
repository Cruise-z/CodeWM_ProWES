#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the paddle's properties and behavior,
 * including its position and movement controls.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle with default position (0, 0)
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle according to its current direction
     * 
     * Updates the paddle's position based on its movement direction.
     * This method should be called each frame to animate the paddle.
     */
    void move();

    /**
     * @brief Get the current X position of the paddle
     * 
     * @return float The X coordinate of the paddle's position
     */
    float getPositionX() const;

    /**
     * @brief Get the current Y position of the paddle
     * 
     * @return float The Y coordinate of the paddle's position
     */
    float getPositionY() const;

    /**
     * @brief Set the paddle's position
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(float x, float y);

private:
    // Paddle position
    float x_;
    float y_;
    
    // Paddle movement direction (-1 for left, 0 for no movement, 1 for right)
    int direction_;
    
    // Paddle speed (pixels per frame)
    float speed_;
};

#endif // PADDLE_H