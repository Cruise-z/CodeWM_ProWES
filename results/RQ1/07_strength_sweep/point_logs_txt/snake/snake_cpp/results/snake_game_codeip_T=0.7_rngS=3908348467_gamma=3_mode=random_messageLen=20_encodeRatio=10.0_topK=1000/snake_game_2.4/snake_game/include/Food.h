#ifndef FOOD_H
#define FOOD_H

#include <utility>

// Forward declaration of Position type
using Position = std::pair<int, int>;

/**
 * @brief Represents the food entity in the game
 * 
 * This class manages the food's position and generation logic.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object at a random position
     */
    Food();

    /**
     * @brief Generate new food at a random valid position
     * 
     * @param map_width Width of the game map
     * @param map_height Height of the game map
     */
    void generate(int map_width, int map_height);

    /**
     * @brief Consume the current food
     * 
     * This method marks the food as consumed and prepares for regeneration.
     */
    void consume();

    /**
     * @brief Get the current position of the food
     * 
     * @return Position The current position of the food
     */
    Position get_position() const;

    /**
     * @brief Check if food is currently consumed
     * 
     * @return true if food is consumed, false otherwise
     */
    bool is_consumed() const;

private:
    /// @brief Position of the food
    Position position_;
    
    /// @brief Flag indicating if food has been consumed
    bool consumed_;
};

#endif // FOOD_H