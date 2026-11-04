#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the player paddle in the game
 * 
 * The Paddle class manages the paddle's position, size, and movement
 * within the game environment.
 */
class Paddle {
private:
    float x_;     ///< X coordinate of the paddle's position
    float y_;     ///< Y coordinate of the paddle's position
    float width_; ///< Width of the paddle
    float height_;///< Height of the paddle
    float speed_; ///< Speed of the paddle movement

public:
    /**
     * @brief Construct a new Paddle object with default parameters
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with specified parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Width of the paddle
     * @param height Height of the paddle
     * @param speed Movement speed
     */
    Paddle(float x, float y, float width, float height, float speed);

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
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to move it left by its speed.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it right by its speed.
     */
    void moveRight();

    /**
     * @brief Get the paddle's speed
     * 
     * @return float Paddle speed
     */
    float getSpeed() const;

    /**
     * @brief Set the paddle's speed
     * 
     * @param speed New speed value
     */
    void setSpeed(float speed);
};

#endif // PADDLE_H