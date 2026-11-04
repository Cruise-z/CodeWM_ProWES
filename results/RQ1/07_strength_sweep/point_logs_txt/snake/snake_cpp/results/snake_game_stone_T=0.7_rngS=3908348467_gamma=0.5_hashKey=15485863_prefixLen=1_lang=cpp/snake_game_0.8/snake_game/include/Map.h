#ifndef MAP_H
#define MAP_H

#include <utility>

/// @brief Represents a point in the game grid
using Point = std::pair<int, int>;

/// @brief Map entity representing the game board boundaries
/// This class manages the game map dimensions and provides boundary checking
class Map {
public:
    /// @brief Construct a new Map object with specified dimensions
    /// @param width Width of the game map
    /// @param height Height of the game map
    Map(int width = 20, int height = 20);

    /// @brief Get the width of the game map
    /// @return Width of the game map
    int getWidth() const;

    /// @brief Get the height of the game map
    /// @return Height of the game map
    int getHeight() const;

    /// @brief Check if a given position is within the map boundaries
    /// @param position Position to check
    /// @return true if position is within map boundaries, false otherwise
    bool isInBounds(const Point& position) const;

    /// @brief Check if a given position collides with the map boundaries
    /// @param position Position to check
    /// @return true if position is outside map boundaries, false otherwise
    bool isCollision(const Point& position) const;

    /// @brief Draw the game map (placeholder for UI rendering)
    void draw() const;

private:
    /// @brief Width of the game map
    int width_;

    /// @brief Height of the game map
    int height_;
};

#endif // MAP_H