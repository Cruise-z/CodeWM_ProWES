#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class handles the paddle's position, movement, and boundary constraints.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle at the bottom center of the screen
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to the left, respecting screen boundaries
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to the right, respecting screen boundaries
     */
    void moveRight();

    /**
     * @brief Get the current x position of the paddle
     * 
     * @return float The x coordinate of the paddle's center
     */
    float getX() const;

    /**
     * @brief Get the current y position of the paddle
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

    /**
     * @brief Set the paddle's width
     * 
     * @param width The new width
     */
    void setWidth(float width);

    /**
     * @brief Set the paddle's height
     * 
     * @param height The new height
     */
    void setHeight(float height);

private:
    // Paddle properties
    float x_;           ///< Current x position
    float y_;           ///< Current y position
    float width_;       ///< Width of the paddle
    float height_;      ///< Height of the paddle
    static constexpr float kDefaultWidth_ = 80.0f;   ///< Default paddle width
    static constexpr float kDefaultHeight_ = 10.0f;  ///< Default paddle height
    static constexpr float kSpeed_ = 5.0f;           ///< Movement speed
};

#endif // PADDLE_H