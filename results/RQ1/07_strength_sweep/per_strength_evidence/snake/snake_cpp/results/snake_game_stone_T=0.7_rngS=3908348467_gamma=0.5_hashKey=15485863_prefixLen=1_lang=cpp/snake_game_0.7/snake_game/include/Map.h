#ifndef MAP_H
#define MAP_H

#include <vector>
#include <utility>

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

    /// @brief Draw the game map with borders and content
    /// This method renders the map to the console or output stream
    void draw() const;

    /// @brief Get the width of the game map
    /// @return Width of the map
    int getWidth() const;

    /// @brief Get the height of the game map
    /// @return Height of the map
    int getHeight() const;

    /// @brief Check if a given position is within the map boundaries
    /// @param position Position to check
    /// @return true if position is within map boundaries, false otherwise
    bool isInBounds(const Point& position) const;

    /// @brief Check if a given position is on the map border
    /// @param position Position to check
    /// @return true if position is on the border, false otherwise
    bool isOnBorder(const Point& position) const;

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