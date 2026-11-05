#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * This class encapsulates the properties and behaviors of the game paddle,
 * including its position, size, and movement logic.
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
     * 
     * Initializes the paddle with default position (0, 0), 
     * default dimensions (100.0f, 20.0f), and default speed (5.0f).
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with specified parameters
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     * @param width Paddle width
     * @param height Paddle height
     * @param speed Paddle movement speed
     */
    Paddle(float x, float y, float width, float height, float speed);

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
     * @brief Set the position of the paddle
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the paddle left
     * 
     * Moves the paddle horizontally to the left by its speed amount.
     * 
     * @return bool True if the paddle was moved successfully
     */
    bool moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Moves the paddle horizontally to the right by its speed amount.
     * 
     * @return bool True if the paddle was moved successfully
     */
    bool moveRight();
};

#endif // PADDLE_H