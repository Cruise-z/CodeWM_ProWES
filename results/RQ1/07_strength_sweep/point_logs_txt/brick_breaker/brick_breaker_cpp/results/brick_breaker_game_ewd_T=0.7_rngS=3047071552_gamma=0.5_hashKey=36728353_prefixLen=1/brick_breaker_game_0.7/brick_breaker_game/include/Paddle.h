#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents the paddle in the game
 * 
 * The Paddle class handles the paddle's position, size, and movement logic.
 */
class Paddle {
private:
    float x_;     ///< X coordinate of the paddle's position
    float y_;     ///< Y coordinate of the paddle's position
    float width_; ///< Width of the paddle
    float height_;///< Height of the paddle

public:
    /**
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle at the bottom center of the screen
     */
    Paddle();

    /**
     * @brief Get the current position of the paddle
     * 
     * @return Position represented as a struct with x and y coordinates
     */
    struct Position {
        float x;
        float y;
    } getPosition() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Move the paddle to the right
     * 
     * Updates the paddle's x position to move it right
     */
    void moveRight();

    /**
     * @brief Move the paddle to the left
     * 
     * Updates the paddle's x position to move it left
     */
    void moveLeft();
};

#endif // PADDLE_H