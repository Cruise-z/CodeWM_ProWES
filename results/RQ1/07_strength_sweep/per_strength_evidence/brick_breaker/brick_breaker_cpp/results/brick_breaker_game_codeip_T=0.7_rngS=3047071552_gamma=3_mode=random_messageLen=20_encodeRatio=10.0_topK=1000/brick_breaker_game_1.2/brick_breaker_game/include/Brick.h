#ifndef BRICK_H
#define BRICK_H

#include <utility>

/**
 * @brief Represents a brick in the game
 * 
 * The Brick class handles the brick's position, state, and related properties.
 * A brick can be destroyed when hit by the ball.
 */
class Brick {
private:
    double x_;     ///< X coordinate of the brick's position
    double y_;     ///< Y coordinate of the brick's position
    double width_; ///< Width of the brick
    double height_;///< Height of the brick
    bool destroyed_; ///< State indicating if the brick is destroyed

public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position (0, 0), width (50), height (20),
     * and sets it as not destroyed.
     */
    Brick();

    /**
     * @brief Get the current position of the brick
     * 
     * @return std::pair<double, double> The (x, y) position of the brick
     */
    std::pair<double, double> getPosition() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(double x, double y);

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true if the brick is destroyed
     * @return false if the brick is intact
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     */
    void destroy();
};

#endif // BRICK_H