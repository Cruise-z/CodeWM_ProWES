#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class encapsulates the paddle's position, size, and movement behavior.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle at the bottom center of the screen with default size.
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
     * @brief Get the paddle's current x position
     * 
     * @return float The x coordinate of the paddle's center
     */
    float getX() const;

    /**
     * @brief Get the paddle's current y position
     * 
     * @return float The y coordinate of the paddle's center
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
     * @param x The new x coordinate for the paddle's center
     * @param y The new y coordinate for the paddle's center
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the paddle's left edge position
     * 
     * @return float The x coordinate of the paddle's left edge
     */
    float getLeftEdge() const;

    /**
     * @brief Get the paddle's right edge position
     * 
     * @return float The x coordinate of the paddle's right edge
     */
    float getRightEdge() const;

    /**
     * @brief Get the paddle's top edge position
     * 
     * @return float The y coordinate of the paddle's top edge
     */
    float getTopEdge() const;

    /**
     * @brief Get the paddle's bottom edge position
     * 
     * @return float The y coordinate of the paddle's bottom edge
     */
    float getBottomEdge() const;

private:
    // Paddle properties
    float x_;           //!< Current x position (center)
    float y_;           //!< Current y position (center)
    float width_;       //!< Width of the paddle
    float height_;      //!< Height of the paddle
    static const float kDefaultWidth;   //!< Default width of the paddle
    static const float kDefaultHeight;  //!< Default height of the paddle
    static const float kDefaultSpeed;   //!< Default movement speed
};

#endif // PADDLE_H