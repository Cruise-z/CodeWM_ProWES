#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing capabilities. It maintains its position and provides methods
 * to control its actions.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the origin (0, 0)
     */
    Tank();

    /**
     * @brief Construct a new Tank object at specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Tank(int x, int y);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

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
     * @return Position represented as a struct with x and y coordinates
     */
    struct Position {
        int x;
        int y;
    };
    
    Position get_position() const;

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @return Pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    // Current position of the tank
    Position position_;
};

#endif // TANK_H