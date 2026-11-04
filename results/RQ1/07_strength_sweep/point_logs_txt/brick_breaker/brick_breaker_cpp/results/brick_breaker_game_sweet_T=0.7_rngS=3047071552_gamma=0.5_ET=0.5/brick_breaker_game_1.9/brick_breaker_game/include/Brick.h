#ifndef BRICK_H
#define BRICK_H

#include <utility>

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the brick's position, dimensions, and state.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick at the specified position with default dimensions.
     * 
     * @param x The x coordinate of the brick's top-left corner
     * @param y The y coordinate of the brick's top-left corner
     */
    Brick(int x, int y);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Get the current position of the brick
     * 
     * @return std::pair<int, int> The x and y coordinates of the brick's top-left corner
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x The new x coordinate of the top-left corner
     * @param y The new y coordinate of the top-left corner
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the width of the brick
     * 
     * @return int The width of the brick in pixels
     */
    int getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return int The height of the brick in pixels
     */
    int getHeight() const;

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Mark the brick as destroyed
     * 
     * This method should be called when the brick is hit by the ball.
     */
    void destroy();

private:
    // Brick position (top-left corner coordinates)
    std::pair<int, int> position_;
    
    // Brick dimensions
    static constexpr int WIDTH_ = 80;
    static constexpr int HEIGHT_ = 30;
    
    // Brick state
    bool destroyed_;
};

#endif // BRICK_H