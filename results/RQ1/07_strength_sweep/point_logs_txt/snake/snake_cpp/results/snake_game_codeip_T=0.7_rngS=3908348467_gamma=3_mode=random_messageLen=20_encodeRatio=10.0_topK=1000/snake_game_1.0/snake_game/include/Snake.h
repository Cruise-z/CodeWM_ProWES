#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

class Snake {
public:
    // Constructor initializes snake with default position
    Snake();
    
    // Deleted copy constructor and assignment operator
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Move snake in given direction
    void move(std::pair<int, int> direction);
    
    // Grow snake by one unit
    void grow();
    
    // Get current snake position
    std::pair<int, int> getPosition() const;
    
    // Set snake position
    void setPosition(std::pair<int, int> position);
    
    // Get snake length
    int getLength() const;

private:
    // Snake body represented as vector of positions
    std::vector<std::pair<int, int>> body_;
    
    // Current snake head position
    std::pair<int, int> head_position_;
    
    // Snake length
    int length_;
};

#endif // SNAKE_H