#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class encapsulates the paddle's properties and behavior,
 * including position, size, and movement logic.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object with default position and size
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle up
     * 
     * Updates the paddle's Y position to move it upward.
     * This method should be called when the player presses the up key.
     */
    void moveUp();

    /**
     * @brief Move the paddle down
     * 
     * Updates the paddle's Y position to move it downward.
     * This method should be called when the player presses the down key.
     */
    void moveDown();

    /**
     * @brief Get the current X position of the paddle
     * 
     * @return float The X coordinate of the paddle's center
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the paddle
     * 
     * @return float The Y coordinate of the paddle's center
     */
    float getY() const;

    /**
     * @brief Get the width of the paddle
     * 
     * @return float The width of the paddle
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return float The height of the paddle
     */
    float getHeight() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(float x, float y);

private:
    // Paddle properties
    float x_;       ///< Current X position
    float y_;       ///< Current Y position
    float width_;   ///< Paddle width
    float height_;  ///< Paddle height
    float speed_;   ///< Movement speed
};

#endif // PADDLE_H