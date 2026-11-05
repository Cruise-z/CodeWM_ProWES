#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the paddle's position, size, and movement logic.
 */
class Paddle {
private:
    float x_;      ///< X coordinate of the paddle's position
    float y_;      ///< Y coordinate of the paddle's position
    float width_;  ///< Width of the paddle
    float height_; ///< Height of the paddle
    float speed_;  ///< Movement speed of the paddle

public:
    /**
     * @brief Construct a new Paddle object with default properties
     * 
     * Initializes the paddle at the bottom center of the screen with 
     * default dimensions and speed.
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with custom properties
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Paddle width
     * @param height Paddle height
     * @param speed Movement speed
     */
    Paddle(float x, float y, float width, float height, float speed);

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to move it left by its speed.
     * This method should be called when the left key is pressed.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it right by its speed.
     * This method should be called when the right key is pressed.
     */
    void moveRight();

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
     * @brief Get the paddle's width
     * 
     * @return float Width
     */
    float getWidth() const;

    /**
     * @brief Get the paddle's height
     * 
     * @return float Height
     */
    float getHeight() const;

    /**
     * @brief Set the paddle's position
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the paddle's width
     * 
     * @param width New width
     */
    void setWidth(float width);

    /**
     * @brief Set the paddle's height
     * 
     * @param height New height
     */
    void setHeight(float height);

    /**
     * @brief Set the paddle's speed
     * 
     * @param speed New speed
     */
    void setSpeed(float speed);
};

#endif // PADDLE_H