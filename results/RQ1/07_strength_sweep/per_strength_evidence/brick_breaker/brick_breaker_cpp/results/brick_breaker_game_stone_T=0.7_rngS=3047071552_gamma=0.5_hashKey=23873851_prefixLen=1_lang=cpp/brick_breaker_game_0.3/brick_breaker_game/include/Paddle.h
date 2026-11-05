#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the paddle's position, size, and movement properties.
 * It provides methods for moving the paddle and retrieving its properties.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object with default parameters
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with specified initial position and size
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param width Width of the paddle
     * @param height Height of the paddle
     */
    Paddle(float x, float y, float width, float height);

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to move it leftward.
     * This method should be called when the player presses the left arrow key.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it rightward.
     * This method should be called when the player presses the right arrow key.
     */
    void moveRight();

    /**
     * @brief Get the current x coordinate of the paddle
     * 
     * @return float The x coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate of the paddle
     * 
     * @return float The y coordinate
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
     * @brief Set the position of the paddle
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(float x, float y);

private:
    // Paddle properties
    float x_;      ///< Current x coordinate
    float y_;      ///< Current y coordinate
    float width_;  ///< Width of the paddle
    float height_; ///< Height of the paddle
    float speed_;  ///< Movement speed of the paddle
};

#endif // PADDLE_H