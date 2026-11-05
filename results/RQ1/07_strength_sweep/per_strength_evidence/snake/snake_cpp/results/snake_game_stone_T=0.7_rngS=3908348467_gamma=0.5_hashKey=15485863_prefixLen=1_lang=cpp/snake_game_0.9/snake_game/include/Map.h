#ifndef MAP_H
#define MAP_H

#include <utility>
#include <vector>

/// @brief Represents a point in the game grid
using Point = std::pair<int, int>;

/// @brief Map entity representing the game board boundaries
/// This class manages the game map dimensions and drawing functionality
class Map {
public:
    /// @brief Construct a new Map object with default dimensions
    Map();

    /// @brief Construct a new Map object with specified dimensions
    /// @param width Width of the game map
    /// @param height Height of the game map
    Map(int width, int height);

    /// @brief Get the width of the game map
    /// @return Width of the map
    int getWidth() const;

    /// @brief Get the height of the game map
    /// @return Height of the map
    int getHeight() const;

    /// @brief Draw the game map
    /// This method would typically handle rendering the map boundaries
    void draw() const;

    /// @brief Check if a given point is within the map boundaries
    /// @param point Point to check
    /// @return true if point is within boundaries, false otherwise
    bool isInBounds(const Point& point) const;

    /// @brief Get all valid boundary points for the map
    /// @return Vector of Points representing all boundary positions
    std::vector<Point> getBoundaryPoints() const;

private:
    /// @brief Width of the game map
    int width_;

    /// @brief Height of the game map
    int height_;

    /// @brief Default width for the game map
    static const int kDefaultWidth_;

    /// @brief Default height for the game map
    static const int kDefaultHeight_;
};

#endif // MAP_H