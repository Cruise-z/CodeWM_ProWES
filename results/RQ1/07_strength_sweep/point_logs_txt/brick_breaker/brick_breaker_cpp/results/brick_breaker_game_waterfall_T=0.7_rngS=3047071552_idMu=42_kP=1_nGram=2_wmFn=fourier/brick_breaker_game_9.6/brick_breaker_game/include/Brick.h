#ifndef BRICK_H
#define BRICK_H

#include <utility>

/**
 * @file Brick.h
 * @brief Header file for the Brick class.
 * 
 * This file declares the Brick class which represents a brick entity in the game.
 * It handles the brick's state and destruction logic.
 */

/**
 * @class Brick
 * @brief Represents a brick entity in the game.
 * 
 * The Brick class manages the brick's state (alive/dead) and provides methods
 * for destroying the brick when hit by the ball.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object at the specified position.
     * 
     * @param position The x and y coordinates of the brick's position.
     */
    explicit Brick(std::pair<int, int> position = {0, 0});

    /**
     * @brief Destroy the brick.
     * 
     * This method marks the brick as destroyed. After calling this method,
     * isAlive() will return false.
     */
    void destroy();

    /**
     * @brief Check if the brick is still alive.
     * 
     * @return true If the brick has not been destroyed.
     * @return false If the brick has been destroyed.
     */
    bool isAlive() const;

    /**
     * @brief Get the current position of the brick.
     * 
     * @return std::pair<int, int> The x and y coordinates of the brick's position.
     */
    std::pair<int, int> getPosition() const;

private:
    // Private member variable to store the brick's position
    std::pair<int, int> position_;
    
    // Private member variable to track the brick's alive status
    bool is_alive_;
    
    // Private member variables to store the brick's dimensions
    static constexpr int width_ = 60;
    static constexpr int height_ = 20;
};

#endif // BRICK_H