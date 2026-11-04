#ifndef TANK_H
#define TANK_H

/**
 * @brief Simple structure to represent a 2D position
 */
struct Position {
    int x;
    int y;
};

/**
 * @brief Tank entity class
 * 
 * This class represents a tank in the game with position and movement capabilities.
 * It can move around the game world and fire projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin (0, 0)
     */
    Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the tank
     * 
     * @return Position Current position of the tank
     */
    Position get_position() const;

private:
    Position position_;  ///< Current position of the tank
};

#endif // TANK_H