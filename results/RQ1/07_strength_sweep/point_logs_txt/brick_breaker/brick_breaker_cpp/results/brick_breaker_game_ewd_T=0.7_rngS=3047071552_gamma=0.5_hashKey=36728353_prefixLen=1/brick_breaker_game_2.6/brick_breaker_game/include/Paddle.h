#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the Pong game
 * 
 * The Paddle class handles the paddle's position, movement, and related properties
 * in the Pong game.
 */
class Paddle {
private:
    int x_;       ///< X coordinate of the paddle's position
    int y_;       ///< Y coordinate of the paddle's position
    int width_;   ///< Width of the paddle
    int height_;  ///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object with default position and size
     * 
     * Initializes the paddle at position (0, 0) with default dimensions
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Get the current X position of the paddle
     * 
     * @return int The X coordinate
     */
    int getPositionX() const;

    /**
     * @brief Get the current Y position of the paddle
     * 
     * @return int The Y coordinate
     */
    int getPositionY() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(int x, int y);

    /**
     * @brief Move the paddle horizontally
     * 
     * Updates the paddle's X position by the specified amount
     * 
     * @param delta_x The change in X position
     */
    void move(int delta_x);
};

#endif // PADDLE_H