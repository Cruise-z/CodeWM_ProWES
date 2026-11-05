#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle entity in the game
 * 
 * The Paddle class manages the paddle's position, size, and movement
 * within the game space. It encapsulates the paddle's physical properties
 * and provides methods for updating its state based on player input.
 */
class Paddle {
private:
    float x_;         ///< X coordinate of the paddle's position
    float y_;         ///< Y coordinate of the paddle's position
    float width_;     ///< Width of the paddle
    float height_;    ///< Height of the paddle
    float speed_;     ///< Movement speed of the paddle

public:
    /**
     * @brief Construct a new Paddle object with default parameters
     * 
     * Initializes the paddle with default position at (0, 0),
     * size 100x20 units, and speed 5 units per move.
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with specified parameters
     * 
     * @param x Initial X position
     * @param y Initial Y position
     * @param width Width of the paddle
     * @param height Height of the paddle
     * @param speed Movement speed of the paddle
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
     * @param x New X position
     * @param y New Y position
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the paddle left
     * 
     * Moves the paddle horizontally to the left by its speed amount.
     */
    void moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Moves the paddle horizontally to the right by its speed amount.
     */
    void moveRight();

    /**
     * @brief Move the paddle up
     * 
     * Moves the paddle vertically upward by its speed amount.
     */
    void moveUp();

    /**
     * @brief Move the paddle down
     * 
     * Moves the paddle vertically downward by its speed amount.
     */
    void moveDown();
};

#endif // PADDLE_H