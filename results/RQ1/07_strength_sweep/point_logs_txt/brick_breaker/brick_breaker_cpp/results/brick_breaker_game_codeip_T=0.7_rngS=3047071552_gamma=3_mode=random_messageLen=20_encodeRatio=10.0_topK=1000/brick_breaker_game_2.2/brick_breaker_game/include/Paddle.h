#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Paddle class represents the player paddle entity.
 * 
 * This class encapsulates the properties and behavior of the paddle in the game,
 * including position, size, and movement logic.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object
     * 
     * @param x Initial x coordinate of the paddle
     * @param y Initial y coordinate of the paddle
     * @param width Width of the paddle
     * @param height Height of the paddle
     */
    Paddle(float x = 0.0f, float y = 0.0f, float width = 0.0f, float height = 0.0f);

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle() = default;

    /**
     * @brief Get the current x coordinate of the paddle
     * 
     * @return float X coordinate of the paddle
     */
    float getX() const;

    /**
     * @brief Get the current y coordinate of the paddle
     * 
     * @return float Y coordinate of the paddle
     */
    float getY() const;

    /**
     * @brief Get the width of the paddle
     * 
     * @return float Width of the paddle
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return float Height of the paddle
     */
    float getHeight() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the paddle horizontally
     * 
     * This method updates the paddle's x position based on the given delta.
     * 
     * @param deltaX Change in x position
     */
    void move(float deltaX);

private:
    float x_;       ///< Current x coordinate
    float y_;       ///< Current y coordinate
    float width_;   ///< Width of the paddle
    float height_;  ///< Height of the paddle
};

#endif // PADDLE_H