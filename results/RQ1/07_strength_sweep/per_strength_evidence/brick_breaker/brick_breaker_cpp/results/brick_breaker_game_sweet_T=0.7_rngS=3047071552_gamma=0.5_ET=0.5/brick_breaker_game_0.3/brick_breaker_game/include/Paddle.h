#ifndef PADDLE_H
#define PADDLE_H

/**
 * @brief Represents a paddle in the game
 * 
 * This class encapsulates the properties and behaviors of the paddle,
 * including its position and movement logic.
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
     * Initializes the paddle at the origin (0, 0) with default size.
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Get the current position of the paddle
     * 
     * @return Position as a pair of floats (x, y)
     */
    struct Position {
        float x;
        float y;
    };
    
    Position getPosition() const;

    /**
     * @brief Move the paddle up
     * 
     * Updates the paddle's position to move it upwards.
     * This method should be called when the player wants to move the paddle up.
     */
    void moveUp();

    /**
     * @brief Move the paddle down
     * 
     * Updates the paddle's position to move it downwards.
     * This method should be called when the player wants to move the paddle down.
     */
    void moveDown();

    /**
     * @brief Get the dimensions of the paddle
     * 
     * @return Dimensions as a pair of floats (width, height)
     */
    struct Dimensions {
        float width;
        float height;
    };
    
    Dimensions getDimensions() const;
};

#endif // PADDLE_H