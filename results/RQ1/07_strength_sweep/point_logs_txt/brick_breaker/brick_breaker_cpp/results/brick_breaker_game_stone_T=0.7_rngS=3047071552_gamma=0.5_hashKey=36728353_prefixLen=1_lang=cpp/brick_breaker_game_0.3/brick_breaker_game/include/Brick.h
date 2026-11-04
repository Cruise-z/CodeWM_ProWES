#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Represents a brick in the game
 * 
 * This class encapsulates the properties and behavior of a brick,
 * including its position, size, and destruction state.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object
     * 
     * Initializes the brick with default position, size, and alive state.
     * 
     * @param x The initial x coordinate of the brick
     * @param y The initial y coordinate of the brick
     */
    Brick(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Get the current x position of the brick
     * 
     * @return float The x coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the current y position of the brick
     * 
     * @return float The y coordinate of the brick's position
     */
    float getY() const;

    /**
     * @brief Get the width of the brick
     * 
     * @return float The width of the brick
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float The height of the brick
     */
    float getHeight() const;

    /**
     * @brief Check if the brick is currently alive
     * 
     * @return bool True if the brick is alive, false otherwise
     */
    bool isAlive() const;

    /**
     * @brief Mark the brick as destroyed
     * 
     * This method sets the brick's alive status to false.
     */
    void destroy();

    /**
     * @brief Set the position of the brick
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

private:
    // Brick position
    float x_;
    float y_;
    
    // Brick dimensions
    float width_;
    float height_;
    
    // Destruction state
    bool is_alive_;
};

#endif // BRICK_H