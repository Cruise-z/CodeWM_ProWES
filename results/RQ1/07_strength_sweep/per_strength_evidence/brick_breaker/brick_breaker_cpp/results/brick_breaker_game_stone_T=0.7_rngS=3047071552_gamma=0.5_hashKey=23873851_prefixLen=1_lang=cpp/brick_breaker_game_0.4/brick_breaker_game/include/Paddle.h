#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class manages the paddle's position, size, and movement logic.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle with default position and dimensions.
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
     * This method should be called when the player presses the left arrow key.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it rightward.
     * This method should be called when the player presses the right arrow key.
     */
    void moveRight();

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
     * @param x The new X coordinate for the paddle's center
     * @param y The new Y coordinate for the paddle's center
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the left edge of the paddle
     * 
     * @return float The X coordinate of the left edge of the paddle
     */
    float getLeftEdge() const;

    /**
     * @brief Get the right edge of the paddle
     * 
     * @return float The X coordinate of the right edge of the paddle
     */
    float getRightEdge() const;

    /**
     * @brief Get the top edge of the paddle
     * 
     * @return float The Y coordinate of the top edge of the paddle
     */
    float getTopEdge() const;

    /**
     * @brief Get the bottom edge of the paddle
     * 
     * @return float The Y coordinate of the bottom edge of the paddle
     */
    float getBottomEdge() const;

private:
    // Paddle properties
    float x_;           /**< Current X position of the paddle's center */
    float y_;           /**< Current Y position of the paddle's center */
    float width_;       /**< Width of the paddle */
    float height_;      /**< Height of the paddle */
    static const float kDefaultWidth;   /**< Default paddle width */
    static const float kDefaultHeight;  /**< Default paddle height */
    static const float kMoveDistance;   /**< Distance to move per key press */
};

#endif // PADDLE_H