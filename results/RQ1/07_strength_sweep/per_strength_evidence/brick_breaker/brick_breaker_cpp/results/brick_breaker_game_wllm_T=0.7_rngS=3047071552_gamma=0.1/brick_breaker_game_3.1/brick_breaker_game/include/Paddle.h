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
     * Initializes the paddle at the specified position with default dimensions.
     * 
     * @param x The initial x coordinate of the paddle's center
     * @param y The initial y coordinate of the paddle's center
     */
    Paddle(float x = 400.0f, float y = 550.0f);

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to move it leftward by the specified distance.
     * 
     * @param distance The distance to move left
     */
    void moveLeft(float distance = 10.0f);

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it rightward by the specified distance.
     * 
     * @param distance The distance to move right
     */
    void moveRight(float distance = 10.0f);

    /**
     * @brief Get the paddle's x position
     * 
     * @return float The x coordinate of the paddle's center
     */
    float getX() const;

    /**
     * @brief Get the paddle's y position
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
     * @brief Check if the paddle is at the left edge
     * 
     * @return true If the paddle is at or beyond the left edge
     * @return false Otherwise
     */
    bool isAtLeftEdge() const;

    /**
     * @brief Check if the paddle is at the right edge
     * 
     * @return true If the paddle is at or beyond the right edge
     * @return false Otherwise
     */
    bool isAtRightEdge() const;

private:
    // Paddle properties
    float x_;           ///< X coordinate of the paddle's center
    float y_;           ///< Y coordinate of the paddle's center
    float width_;       ///< Width of the paddle
    float height_;      ///< Height of the paddle
    static constexpr float default_width_ = 100.0f;   ///< Default paddle width
    static constexpr float default_height_ = 20.0f;   ///< Default paddle height
    static constexpr float left_edge_limit_ = 0.0f;   ///< Left edge boundary
    static constexpr float right_edge_limit_ = 800.0f;///< Right edge boundary
};

#endif // PADDLE_H