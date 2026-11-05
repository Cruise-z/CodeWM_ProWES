#ifndef PADDLE_H
#define PADDLE_H

#include <utility>

/**
 * @file Paddle.h
 * @brief Header file for the Paddle class.
 * 
 * This file declares the Paddle class which represents the paddle entity in the game.
 * It handles the paddle's position and movement logic.
 */

/**
 * @class Paddle
 * @brief Represents the paddle entity in the game.
 * 
 * The Paddle class manages the paddle's position and provides methods for moving
 * the paddle up and down within the game space.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object at the origin (0, 0).
     */
    Paddle();

    /**
     * @brief Move the paddle up by one unit.
     * 
     * This method updates the paddle's position by decreasing its y-coordinate.
     */
    void moveUp();

    /**
     * @brief Move the paddle down by one unit.
     * 
     * This method updates the paddle's position by increasing its y-coordinate.
     */
    void moveDown();

    /**
     * @brief Get the current position of the paddle.
     * 
     * @return std::pair<int, int> The x and y coordinates of the paddle's position.
     */
    std::pair<int, int> getPosition() const;

private:
    // Private member variables to store the paddle's position
    std::pair<int, int> position_;
    
    // Private member variables to store the paddle's dimensions
    static constexpr int width_ = 10;
    static constexpr int height_ = 50;
};

#endif // PADDLE_H