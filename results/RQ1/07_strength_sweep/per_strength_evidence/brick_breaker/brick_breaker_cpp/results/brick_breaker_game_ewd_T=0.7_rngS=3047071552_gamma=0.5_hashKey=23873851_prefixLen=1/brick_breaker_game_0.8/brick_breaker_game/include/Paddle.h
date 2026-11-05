#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the paddle's position, size, and movement.
 * It provides methods for moving the paddle and retrieving its properties.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param width Width of the paddle
     * @param height Height of the paddle
     */
    Paddle(float x, float y, float width = 100.0f, float height = 10.0f);

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle() = default;

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's x coordinate to move it leftward.
     * This method should be called each frame when left key is pressed.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's x coordinate to move it rightward.
     * This method should be called each frame when right key is pressed.
     */
    void moveRight();

    /**
     * @brief Get the current x coordinate
     * 
     * @return float The x coordinate of the paddle's center
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate
     * 
     * @return float The y coordinate of the paddle's center
     */
    float getY() const;

    /**
     * @brief Get the width of the paddle
     * 
     * @return float The width of the paddle
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return float The height of the paddle
     */
    float getHeight() const;

    /**
     * @brief Set the x coordinate
     * 
     * @param x New x coordinate
     */
    void setX(float x);

    /**
     * @brief Set the y coordinate
     * 
     * @param y New y coordinate
     */
    void setY(float y);

private:
    float x_;      ///< Current x coordinate
    float y_;      ///< Current y coordinate
    float width_;  ///< Width of the paddle
    float height_; ///< Height of the paddle
};

#endif // PADDLE_H