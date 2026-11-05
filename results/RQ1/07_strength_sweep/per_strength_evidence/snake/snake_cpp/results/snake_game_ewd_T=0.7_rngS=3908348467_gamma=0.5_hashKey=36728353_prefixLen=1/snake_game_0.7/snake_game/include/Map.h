#ifndef MAP_H
#define MAP_H

/// @brief Represents the game map and its boundaries
class Map {
public:
    /// @brief Construct a new Map object with specified dimensions
    /// @param width The width of the map
    /// @param height The height of the map
    Map(int width = 20, int height = 20);

    /// @brief Get the width of the map
    /// @return The width of the map
    int GetWidth() const;

    /// @brief Get the height of the map
    /// @return The height of the map
    int GetHeight() const;

    /// @brief Check if a given position is within the map boundaries
    /// @param x The x-coordinate to check
    /// @param y The y-coordinate to check
    /// @return True if the position is within bounds, false otherwise
    bool IsWithinBounds(int x, int y) const;

    /// @brief Draw the map (placeholder for rendering functionality)
    void Draw() const;

private:
    int width_;  ///< The width of the map
    int height_; ///< The height of the map
};

#endif // MAP_H