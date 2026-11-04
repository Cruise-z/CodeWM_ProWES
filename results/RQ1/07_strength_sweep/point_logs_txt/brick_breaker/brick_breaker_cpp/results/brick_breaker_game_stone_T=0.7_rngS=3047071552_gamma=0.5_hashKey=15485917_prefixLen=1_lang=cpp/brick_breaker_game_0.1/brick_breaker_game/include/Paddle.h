#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class manages the paddle's position and movement
 * within the game space.
 */
class Paddle {
private:
    float x_;      ///< X coordinate of the paddle's position
    float y_;      ///< Y coordinate of the paddle's position
    float width_;  ///< Width of the paddle
    float height_; ///< Height of the paddle
    float speed_;  ///< Speed of the paddle movement

public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle with default position at bottom center (0, 0)
     * and default dimensions (width: 100, height: 20) with speed 5.0f.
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
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to the left by its speed.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to the right by its speed.
     */
    void moveRight();

    /**
     * @brief Get the left edge of the paddle
     * 
     * @return float X coordinate of the left edge
     */
    float getLeftEdge() const;

    /**
     * @brief Get the right edge of the paddle
     * 
     * @return float X coordinate of the right edge
     */
    float getRightEdge() const;

    /**
     * @brief Get the top edge of the paddle
     * 
     * @return float Y coordinate of the top edge
     */
    float getTopEdge() const;

    /**
     * @brief Get the bottom edge of the paddle
     * 
     * @return float Y coordinate of the bottom edge
     */
    float getBottomEdge() const;
};

#endif // PADDLE_H