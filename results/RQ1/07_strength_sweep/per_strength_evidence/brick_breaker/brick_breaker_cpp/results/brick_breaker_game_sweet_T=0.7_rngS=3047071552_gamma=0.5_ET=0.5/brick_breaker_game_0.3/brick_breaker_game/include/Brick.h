#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the properties and behaviors of a brick,
 * including its position, size, and destruction state.
 */
class Brick {
private:
    float x_;          ///< X coordinate of the brick's position
    float y_;          ///< Y coordinate of the brick's position
    float width_;      ///< Width of the brick
    float height_;     ///< Height of the brick
    bool active_;      ///< Whether the brick is currently active (visible and collidable)

public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick at the specified position with default size.
     * The brick is initially active.
     * 
     * @param x X coordinate of the brick's position
     * @param y Y coordinate of the brick's position
     */
    Brick(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Get the current position of the brick
     * 
     * @return Position as a pair of floats (x, y)
     */
    struct Position {
        float x;
        float y;
    };
    
    Position getPosition() const;

    /**
     * @brief Get the dimensions of the brick
     * 
     * @return Dimensions as a pair of floats (width, height)
     */
    struct Dimensions {
        float width;
        float height;
    };
    
    Dimensions getDimensions() const;

    /**
     * @brief Check if the brick is currently active
     * 
     * @return true if the brick is active, false otherwise
     */
    bool isActive() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as inactive, making it disappear from the game.
     */
    void destroy();
};

#endif // BRICK_H