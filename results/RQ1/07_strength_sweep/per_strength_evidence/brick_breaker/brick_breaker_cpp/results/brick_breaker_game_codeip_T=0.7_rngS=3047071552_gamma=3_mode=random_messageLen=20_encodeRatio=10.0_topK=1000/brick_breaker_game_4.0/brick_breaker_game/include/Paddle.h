#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Paddle entity class
 * 
 * This class represents the paddle in the game, handling its position
 * and movement logic.
 */
class Paddle {
private:
    float x_;     ///< X coordinate of the paddle's position
    float y_;     ///< Y coordinate of the paddle's position
    float width_; ///< Width of the paddle
    float height_;///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle with default position (0, 0) and size (100, 20).
     */
    Paddle();

    /**
     * @brief Get the current X position of the paddle
     * 
     * @return float X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the paddle
     * 
     * @return float Y coordinate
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
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the paddle horizontally
     * 
     * Updates the paddle's X position by the specified amount.
     * 
     * @param deltaX Change in X position
     */
    void moveHorizontal(float deltaX);

    /**
     * @brief Move the paddle vertically
     * 
     * Updates the paddle's Y position by the specified amount.
     * 
     * @param deltaY Change in Y position
     */
    void moveVertical(float deltaY);
};

#endif // PADDLE_H