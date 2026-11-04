#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the paddle's position, size, and movement behavior.
 */
class Paddle {
private:
    float x_;     ///< X coordinate of the paddle's position
    float y_;     ///< Y coordinate of the paddle's position
    float width_; ///< Width of the paddle
    float height_;///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object with default values
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with specified parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Paddle width
     * @param height Paddle height
     */
    Paddle(float x, float y, float width, float height);

    /**
     * @brief Get the current X position of the paddle
     * 
     * @return float X position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the paddle
     * 
     * @return float Y position
     */
    float getY() const;

    /**
     * @brief Get the width of the paddle
     * 
     * @return float Width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return float Height
     */
    float getHeight() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the paddle horizontally
     * 
     * @param deltaX Distance to move along X axis
     */
    void moveHorizontal(float deltaX);

    /**
     * @brief Move the paddle vertically
     * 
     * @param deltaY Distance to move along Y axis
     */
    void moveVertical(float deltaY);
};

#endif // PADDLE_H