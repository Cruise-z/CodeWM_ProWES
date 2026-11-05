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
     * Initializes the paddle with default position and dimensions.
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle vertically
     * 
     * Updates the paddle's position based on the given delta y.
     * This method should be called each frame to animate the paddle.
     * 
     * @param dy The change in y-position
     */
    void move(float dy);

    /**
     * @brief Set the paddle's position
     * 
     * @param x The x-coordinate of the paddle's position
     * @param y The y-coordinate of the paddle's position
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the paddle's current x-position
     * 
     * @return float The x-coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Get the paddle's current y-position
     * 
     * @return float The y-coordinate of the paddle's position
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
     * @brief Set the paddle's width
     * 
     * @param width The new width of the paddle
     */
    void setWidth(float width);

    /**
     * @brief Set the paddle's height
     * 
     * @param height The new height of the paddle
     */
    void setHeight(float height);

private:
    // Paddle properties
    float x_;         ///< Current x-coordinate of the paddle
    float y_;         ///< Current y-coordinate of the paddle
    float width_;     ///< Width of the paddle
    float height_;    ///< Height of the paddle
    
    // Default values
    static const float kDefaultX;
    static const float kDefaultY;
    static const float kDefaultWidth;
    static const float kDefaultHeight;
};

#endif // PADDLE_H