#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank in the game.
 * 
 * This class encapsulates the behavior of a tank including movement
 * and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at position (0, 0).
     */
    Tank();

    /**
     * @brief Moves the tank to a new position.
     * 
     * @param x The new x-coordinate.
     * @param y The new y-coordinate.
     */
    void move(int x, int y);

    /**
     * @brief Fires a projectile from the tank's current position.
     * 
     * @return A pointer to the newly created projectile.
     */
    class Projectile* fire();

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return A struct containing the x and y coordinates.
     */
    struct Position {
        int x = 0;
        int y = 0;
    };
    
    Position get_position() const;

private:
    Position position_;
};

#endif // TANK_H