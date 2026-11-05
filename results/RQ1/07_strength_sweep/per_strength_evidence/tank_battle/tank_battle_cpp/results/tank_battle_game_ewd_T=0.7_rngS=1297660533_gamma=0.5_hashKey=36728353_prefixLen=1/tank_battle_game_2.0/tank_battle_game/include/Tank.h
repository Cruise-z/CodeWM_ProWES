#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank, including its position
 * and movement capabilities.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     * 
     * Initializes the tank with a default position of 0.
     */
    Tank();

    /**
     * @brief Moves the tank by a specified distance.
     * 
     * @param distance The distance to move the tank (can be positive or negative).
     */
    void move(int distance);

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return The current position of the tank.
     */
    int get_position() const;

private:
    int position_; ///< The current position of the tank
};

#endif // TANK_H