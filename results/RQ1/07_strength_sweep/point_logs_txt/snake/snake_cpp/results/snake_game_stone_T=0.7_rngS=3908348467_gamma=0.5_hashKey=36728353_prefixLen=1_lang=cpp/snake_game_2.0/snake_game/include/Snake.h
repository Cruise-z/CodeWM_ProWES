#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include "Map.h"

enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

struct Position {
    int x;
    int y;
    
    // Default constructor
    Position() : x(0), y(0) {}
    
    // Parameterized constructor
    Position(int x, int y) : x(x), y(y) {}
};

class Snake {
public:
    // Constructor
    Snake();
    
    // Destructor
    ~Snake() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Getters
    Position getPosition() const;
    std::vector<Position> getBody() const;
    int getLength() const;
    
    // Setters
    void setPosition(const Position& pos);
    
    // Movement
    void move(Direction dir);
    
    // Growth
    void grow();
    
    // Check if snake is at given position
    bool isAtPosition(const Position& pos) const;

private:
    std::vector<Position> body_;
    Direction current_direction_;
    
    // Helper method to calculate new head position based on direction
    Position calculateNewHeadPosition(const Position& current_head, Direction dir) const;
};

#endif // SNAKE_H