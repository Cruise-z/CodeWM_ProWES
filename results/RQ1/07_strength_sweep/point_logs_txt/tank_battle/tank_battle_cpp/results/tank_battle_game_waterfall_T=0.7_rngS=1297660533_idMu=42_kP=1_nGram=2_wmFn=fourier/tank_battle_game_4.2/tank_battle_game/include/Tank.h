#ifndef TANK_H
#define TANK_H

#include <utility>

/**
 * Represents a tank entity in the game
 * 
 * This class encapsulates the behavior and state of a tank,
 * including its position and movement capabilities.
 */
class Tank {
private:
    std::pair<int, int> position_;  ///< Current position of the tank (x, y)

public:
    /**
     * Default constructor
     * 
     * Initializes the tank at position (0, 0)
     */
    Tank();

    /**
     * Get the current position of the tank
     * 
     * @return Pair containing (x, y) coordinates
     */
    std::pair<int, int> get_position() const;

    /**
     * Set the position of the tank
     * 
     * @param position New position as (x, y) pair
     */
    void set_position(std::pair<int, int> position);

    /**
     * Move the tank one unit to the right
     */
    void move_right();

    /**
     * Move the tank one unit to the left
     */
    void move_left();

    /**
     * Move the tank one unit up
     */
    void move_up();

    /**
     * Move the tank one unit down
     */
    void move_down();
};

#endif // TANK_H