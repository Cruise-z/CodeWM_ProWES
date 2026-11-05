#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the properties and behavior of the game paddle,
 * including its position, size, and movement logic.
 */
class Paddle {
private:
    float x_;       ///< X coordinate of the paddle's position
    float y_;       ///< Y coordinate of the paddle's position
    float width_;   ///< Width of the paddle
    float height_;  ///< Height of the paddle
    float speed_;   ///< Movement speed of the paddle

public:
    /**
     * @brief Construct a new Paddle object with default parameters
     * 
     * Creates a paddle with default position at (0, 0), dimensions of 100x20,
     * and a speed of 5.0f.
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with custom parameters
     * 
     * @param x Initial x position
     * @param y Initial y position
     * @param width Paddle width
     * @param height Paddle height
     * @param speed Paddle movement speed
     */
    Paddle(float x, float y, float width, float height, float speed);

    /**
     * @brief Get the current x position of the paddle
     * 
     * @return float The x coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y position of the paddle
     * 
     * @return float The y coordinate
     */
    float getY() const;

    /**
     * @brief Get the width of the paddle
     * 
     * @return float The paddle width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return float The paddle height
     */
    float getHeight() const;

    /**
     * @brief Get the movement speed of the paddle
     * 
     * @return float The paddle speed
     */
    float getSpeed() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x New x position
     * @param y New y position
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
     * @brief Check if the paddle collides with the given x coordinate
     * 
     * @param x The x coordinate to check
     * @return true If the paddle collides with the x coordinate
     * @return false If the paddle does not collide with the x coordinate
     */
    bool collidesWithX(float x) const;

    /**
     * @brief Check if the paddle collides with the given y coordinate
     * 
     * @param y The y coordinate to check
     * @return true If the paddle collides with the y coordinate
     * @return false If the paddle does not collide with the y coordinate
     */
    bool collidesWithY(float y) const;
};

#endif // PADDLE_H