#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the brick's properties and behavior,
 * including its position and destruction state.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position (0, 0) and active state
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Get the current X position of the brick
     * 
     * @return float The X coordinate of the brick's position
     */
    float getPositionX() const;

    /**
     * @brief Get the current Y position of the brick
     * 
     * @return float The Y coordinate of the brick's position
     */
    float getPositionY() const;

    /**
     * @brief Set the brick's position
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Check if the brick is currently active
     * 
     * @return true if the brick is active and visible
     * @return false if the brick has been destroyed
     */
    bool isActive() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed, making it inactive and invisible.
     */
    void destroy();

private:
    // Brick position
    float x_;
    float y_;
    
    // Brick state - true if active, false if destroyed
    bool is_active_;
};

#endif // BRICK_H