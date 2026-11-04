#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class manages the paddle's position, size, and movement logic
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle with default position and dimensions
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle up
     * 
     * Updates the paddle's position to move it upward
     */
    void moveUp();

    /**
     * @brief Move the paddle down
     * 
     * Updates the paddle's position to move it downward
     */
    void moveDown();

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
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

private:
    // Paddle properties
    float x_;           /**< Current x position */
    float y_;           /**< Current y position */
    float width_;       /**< Width of the paddle */
    float height_;      /**< Height of the paddle */
    static const float kDefaultWidth;   /**< Default width of the paddle */
    static const float kDefaultHeight;  /**< Default height of the paddle */
    static const float kDefaultSpeed;   /**< Default speed of the paddle movement */
};

#endif // PADDLE_H