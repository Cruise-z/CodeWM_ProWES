#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class manages the paddle's position and movement behavior
 * within the game environment.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object with default position
     * 
     * Initializes the paddle at position (0, 0) with default width and height
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     * 
     * Cleans up any resources managed by the paddle.
     */
    ~Paddle();

    /**
     * @brief Get the current x-coordinate of the paddle
     * 
     * @return float The x-position of the paddle
     */
    float getX() const;

    /**
     * @brief Get the current y-coordinate of the paddle
     * 
     * @return float The y-position of the paddle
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
     * @brief Set the paddle's position
     * 
     * @param x New x-coordinate
     * @param y New y-coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the paddle horizontally
     * 
     * @param delta_x Change in x-coordinate
     */
    void moveHorizontal(float delta_x);

    /**
     * @brief Move the paddle vertically
     * 
     * @param delta_y Change in y-coordinate
     */
    void moveVertical(float delta_y);

private:
    // Paddle properties
    float x_;       /**< Current x-coordinate */
    float y_;       /**< Current y-coordinate */
    float width_;   /**< Width of the paddle */
    float height_;  /**< Height of the paddle */
};

#endif // PADDLE_H