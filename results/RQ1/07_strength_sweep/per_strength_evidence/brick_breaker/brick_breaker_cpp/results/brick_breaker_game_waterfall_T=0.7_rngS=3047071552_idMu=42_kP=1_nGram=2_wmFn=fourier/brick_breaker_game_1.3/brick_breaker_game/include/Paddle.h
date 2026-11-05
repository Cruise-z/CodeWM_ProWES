#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class manages the paddle's position and movement logic
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object with default position
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle up
     * 
     * Updates the paddle's position to move it upward
     */
    void moveUp();

    /**
     * @brief Move the paddle down
     * 
     * Updates the paddle's position to move it downward
     */
    void moveDown();

    /**
     * @brief Set the paddle's position
     * 
     * @param x X coordinate of the paddle's position
     * @param y Y coordinate of the paddle's position
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the paddle's current X position
     * 
     * @return int Current X position
     */
    int getX() const;

    /**
     * @brief Get the paddle's current Y position
     * 
     * @return int Current Y position
     */
    int getY() const;

    /**
     * @brief Get the paddle's width
     * 
     * @return int Width of the paddle
     */
    int getWidth() const;

    /**
     * @brief Get the paddle's height
     * 
     * @return int Height of the paddle
     */
    int getHeight() const;

private:
    // Paddle position
    int x_;
    int y_;
    
    // Paddle dimensions
    static constexpr int WIDTH_ = 10;
    static constexpr int HEIGHT_ = 60;
};

#endif // PADDLE_H