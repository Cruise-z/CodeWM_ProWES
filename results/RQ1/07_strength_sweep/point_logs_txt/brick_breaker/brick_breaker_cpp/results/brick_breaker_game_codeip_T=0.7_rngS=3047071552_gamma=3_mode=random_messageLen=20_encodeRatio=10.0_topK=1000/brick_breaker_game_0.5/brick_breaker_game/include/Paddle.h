#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the paddle's position, size, and movement logic.
 */
class Paddle {
private:
    float x_;     ///< X coordinate of the paddle's position
    float y_;     ///< Y coordinate of the paddle's position
    float width_; ///< Width of the paddle
    float height_;///< Height of the paddle
    float speed_; ///< Movement speed of the paddle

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
     * @param width Paddle width
     * @param height Paddle height
     * @param speed Paddle movement speed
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
     * @return float Paddle width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return float Paddle height
     */
    float getHeight() const;

    /**
     * @brief Get the movement speed of the paddle
     * 
     * @return float Paddle speed
     */
    float getSpeed() const;

    /**
     * @brief Set the X position of the paddle
     * 
     * @param x New X position
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the paddle
     * 
     * @param y New Y position
     */
    void setY(float y);

    /**
     * @brief Set the position of the paddle
     * 
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the paddle up
     * 
     * Updates the paddle's Y position upwards by its speed.
     */
    void moveUp();

    /**
     * @brief Move the paddle down
     * 
     * Updates the paddle's Y position downwards by its speed.
     */
    void moveDown();

    /**
     * @brief Check if the paddle collides with the given ball
     * 
     * @param ball The ball to check collision with
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool collidesWith(const Ball& ball) const;
};

#endif // PADDLE_H