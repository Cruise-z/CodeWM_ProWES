#ifndef FOOD_H
#define FOOD_H

#include <utility>
#include <random>

/// @brief Represents a point in the game grid
using Point = std::pair<int, int>;

/// @brief Food entity representing the food items in the game
/// This class manages the generation and consumption of food items
class Food {
public:
    /// @brief Construct a new Food object
    Food();

    /// @brief Generate new food at a random position
    /// @param map_width Width of the game map
    /// @param map_height Height of the game map
    /// @param snake_positions Vector of points representing snake positions to avoid
    void generate(int map_width, int map_height, const std::vector<Point>& snake_positions);

    /// @brief Consume the current food item
    /// @return true if food was consumed, false if no food exists
    bool consume();

    /// @brief Get the current position of the food
    /// @return Position of the food as a Point, or (-1,-1) if no food exists
    Point getPosition() const;

    /// @brief Check if there is currently food on the map
    /// @return true if food exists, false otherwise
    bool exists() const;

private:
    /// @brief Position of the current food item
    Point position_;

    /// @brief Flag indicating whether food currently exists on the map
    bool exists_;
};

#endif // FOOD_H