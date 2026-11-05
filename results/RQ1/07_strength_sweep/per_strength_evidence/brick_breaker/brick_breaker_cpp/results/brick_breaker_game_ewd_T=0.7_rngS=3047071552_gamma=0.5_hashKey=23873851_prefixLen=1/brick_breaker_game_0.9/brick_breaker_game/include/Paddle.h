#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the paddle's position, velocity, and size.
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
    Paddle(float x = 0.0f, float y = 0.0f, float width = 100.0f, float height = 10.0f);

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle() = default;

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to move it left.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it right.
     */
    void moveRight();

    /**
     * @brief Get the current x coordinate
     * 
     * @return float X coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate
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