#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include "Map.h"

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class handles the snake's movement, growth, and position tracking.
 * It maintains the snake's body segments and provides methods to control its behavior.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance with default initial position.
     * 
     * Creates a snake with a single segment at the center of the map.
     */
    Snake();

    /**
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the snake's position by adding a new head segment and removing the tail segment.
     * The snake moves according to its current direction.
     */
    void move();

    /**
     * @brief Increases the snake's length by adding a new segment.
     * 
     * Called when the snake consumes food. The new segment is added at the tail position.
     */
    void grow();

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return The number of segments in the snake's body.
     */
    int get_length() const;

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return A vector containing the x and y coordinates of the head segment.
     */
    std::vector<int> get_head_position() const;

    /**
     * @brief Sets the direction the snake will move in the next step.
     * 
     * @param direction The new direction for the snake (UP, DOWN, LEFT, RIGHT).
     */
    void set_direction(int direction);

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @return True if the snake's head has intersected with any of its body segments; false otherwise.
     */
    bool check_self_collision() const;

private:
    std::vector<std::vector<int>> body_;    ///< Vector storing the positions of all snake segments
    int direction_;                         ///< Current direction of movement (UP=0, DOWN=1, LEFT=2, RIGHT=3)
    static constexpr int INITIAL_LENGTH = 1;///< Default initial length of the snake
    static constexpr int INITIAL_X = 10;    ///< Default initial X coordinate
    static constexpr int INITIAL_Y = 10;    ///< Default initial Y coordinate
    static constexpr int UP = 0;            ///< Direction constant for up
    static constexpr int DOWN = 1;          ///< Direction constant for down
    static constexpr int LEFT = 2;          ///< Direction constant for left
    static constexpr int RIGHT = 3;         ///< Direction constant for right
};

#endif // SNAKE_H