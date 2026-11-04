#ifndef MAP_H
#define MAP_H

#include <cstdint>

/**
 * Represents a game map with dimensions and boundary checks
 */
class Map {
public:
    /**
     * Constructs a map with specified width and height
     * @param width Width of the map
     * @param height Height of the map
     */
    Map(std::uint32_t width, std::uint32_t height);
    
    /**
     * Destructor
     */
    ~Map() = default;
    
    /**
     * Gets the width of the map
     * @return Width of the map
     */
    std::uint32_t getWidth() const;
    
    /**
     * Gets the height of the map
     * @return Height of the map
     */
    std::uint32_t getHeight() const;
    
    /**
     * Checks if a given position is within the map boundaries
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return True if position is valid, false otherwise
     */
    bool isValidPosition(std::int32_t x, std::int32_t y) const;
    
    /**
     * Checks if a given position struct is within the map boundaries
     * @param pos Position to check
     * @return True if position is valid, false otherwise
     */
    bool isValidPosition(const Position& pos) const;

private:
    std::uint32_t width_;
    std::uint32_t height_;
};

#endif // MAP_H