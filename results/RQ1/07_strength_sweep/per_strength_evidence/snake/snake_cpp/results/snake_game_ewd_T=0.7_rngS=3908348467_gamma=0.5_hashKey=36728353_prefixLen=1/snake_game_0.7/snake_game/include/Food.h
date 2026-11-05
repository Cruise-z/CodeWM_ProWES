#ifndef FOOD_H
#define FOOD_H

#include <utility>
#include "Map.h"

/// @brief Represents food in the game
class Food {
public:
    /// @brief Construct a new Food object
    Food();

    /// @brief Generate food at a random position on the map
    /// @param map The game map to generate food on
    /// @return The position where food was generated
    std::pair<int, int> Generate(const Map& map);

    /// @brief Consume the food (e.g., remove it from the game)
    void Consume();

    /// @brief Check if food is currently available
    /// @return True if food exists, false otherwise
    bool IsAvailable() const;

    /// @brief Get the current position of the food
    /// @return The position of the food as a coordinate
    std::pair<int, int> GetPosition() const;

private:
    std::pair<int, int> position_; ///< The current position of the food
    bool available_; ///< Whether food is currently available
};

#endif // FOOD_H