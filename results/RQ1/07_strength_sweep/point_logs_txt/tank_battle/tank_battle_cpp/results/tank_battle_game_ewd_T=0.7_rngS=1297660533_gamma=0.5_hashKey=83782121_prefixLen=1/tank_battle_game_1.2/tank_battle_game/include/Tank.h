#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x The x coordinate to move to
     * @param y The y coordinate to move to
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the tank
     * 
     * @return Position The current position of the tank
     */
    struct Position {
        int x;
        int y;
    };
    
    Position get_position() const;

    /**
     * @brief Fire a projectile from the tank
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    // Current position of the tank
    Position position_;
};

#endif // TANK_H