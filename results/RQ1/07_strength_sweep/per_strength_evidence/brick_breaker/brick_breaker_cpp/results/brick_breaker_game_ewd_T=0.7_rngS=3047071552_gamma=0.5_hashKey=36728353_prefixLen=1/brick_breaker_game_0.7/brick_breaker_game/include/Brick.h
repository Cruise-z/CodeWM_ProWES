#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * The Brick class handles the brick's position, size, and state (destroyed or not).
 */
class Brick {
private:
    float x_;     ///< X coordinate of the brick's position
    float y_;     ///< Y coordinate of the brick's position
    float width_; ///< Width of the brick
    float height_;///< Height of the brick
    bool destroyed_; ///< State indicating if the brick is destroyed

public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick at the specified position with default size
     * and sets it as not destroyed
     * 
     * @param x X coordinate of the brick's position
     * @param y Y coordinate of the brick's position
     */
    Brick(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Get the current position of the brick
     * 
     * @return Position represented as a struct with x and y coordinates
     */
    struct Position {
        float x;
        float y;
    } getPosition() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the dimensions of the brick
     * 
     * @return Dimensions represented as a struct with width and height
     */
    struct Dimensions {
        float width;
        float height;
    } getDimensions() const;

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed
     */
    void destroy();
};

#endif // BRICK_H