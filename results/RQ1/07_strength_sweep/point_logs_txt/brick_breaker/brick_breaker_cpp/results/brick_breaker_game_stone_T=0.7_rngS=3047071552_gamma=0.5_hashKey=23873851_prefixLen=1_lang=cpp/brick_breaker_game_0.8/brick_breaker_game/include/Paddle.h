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
     * This method should be called when the left arrow key is pressed.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it rightward.
     * This method should be called when the right arrow key is pressed.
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
     * @brief Set the position of the paddle
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(float x, float y);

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

private:
    // Paddle properties
    float x_;           /**< Current X position */
    float y_;           /**< Current Y position */
    float width_;       /**< Width of the paddle */
    float height_;      /**< Height of the paddle */
    static const float kDefaultWidth;   /**< Default paddle width */
    static const float kDefaultHeight;  /**< Default paddle height */
    static const float kSpeed;          /**< Movement speed of the paddle */
};

#endif // PADDLE_H