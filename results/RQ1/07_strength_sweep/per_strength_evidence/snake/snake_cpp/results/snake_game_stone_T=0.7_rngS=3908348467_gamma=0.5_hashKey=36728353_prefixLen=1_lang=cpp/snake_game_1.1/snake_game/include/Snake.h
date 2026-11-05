#ifndef SNAKE_H
#define SNAKE_H

#include "Map.h"
#include <vector>
#include <utility>

enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

class Snake {
public:
    Snake();
    ~Snake() = default;
    
    // Deleted copy constructor and assignment operator
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    void move(Direction dir);
    void grow();
    void setPosition(const std::pair<int, int>& pos);
    std::pair<int, int> getPosition() const;
    std::vector<std::pair<int, int>> getBody() const;
    int getLength() const;

private:
    std::vector<std::pair<int, int>> body_;
    Direction current_direction_;
    static constexpr int initial_length_ = 3;
};

#endif // SNAKE_H