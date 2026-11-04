#ifndef FOOD_H
#define FOOD_H

#include <cstdint>
#include "Map.h"

// Forward declaration to avoid circular dependency
class Map;

enum class FoodType : uint8_t {
    NORMAL,
    SPECIAL
};

struct Position {
    int x;
    int y;
    
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Food {
public:
    explicit Food(const Map& map);
    ~Food() = default;
    
    /**
     * Generates new food at a random position on the map
     */
    void generate();
    
    /**
     * Consumes the food (removes it from the map)
     */
    void consume();
    
    /**
     * Checks if food exists at the given position
     * @param pos Position to check
     * @return True if food exists at position, false otherwise
     */
    bool isAtPosition(const Position& pos) const;
    
    /**
     * Gets the current position of the food
     * @return Position of the food
     */
    Position getPosition() const;
    
    /**
     * Sets the position of the food
     * @param pos New food position
     */
    void setPosition(const Position& pos);
    
    /**
     * Gets the type of the food
     * @return Food type
     */
    FoodType getType() const;

private:
    Position position_;
    FoodType type_;
    const Map& map_;  // Reference to map for boundary checks
    
    /**
     * Generates a random valid position for food
     * @return Random valid position
     */
    Position generateRandomPosition() const;
};

#endif // FOOD_H