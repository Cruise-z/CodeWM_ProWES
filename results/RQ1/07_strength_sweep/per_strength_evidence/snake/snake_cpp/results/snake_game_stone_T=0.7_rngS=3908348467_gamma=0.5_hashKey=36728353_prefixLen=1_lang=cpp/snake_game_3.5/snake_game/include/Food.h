#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include <cstdlib>
#include <ctime>

struct Position;

class Food {
public:
    explicit Food();
    ~Food() = default;
    
    // Deleted copy constructor and assignment operator
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    /**
     * Generates food at a random position on the map
     * @param map The game map where food should be generated
     */
    void generate(const Map& map);
    
    /**
     * Consumes the food (moves it to a new location)
     * @param map The game map
     */
    void consume(const Map& map);
    
    /**
     * Gets the current position of the food
     * @return The food position
     */
    Position getPosition() const;
    
    /**
     * Checks if food is currently active (exists on the map)
     * @return True if food exists, false otherwise
     */
    bool isActive() const;
    
private:
    Position position_;
    bool active_;
};

#endif // FOOD_H