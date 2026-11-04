#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include <utility>

class Food {
public:
    Food();
    ~Food() = default;
    
    // Deleted copy constructor and assignment operator
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    void generate(const Map& map);
    void consume();
    std::pair<int, int> getPosition() const;
    bool isConsumed() const;

private:
    std::pair<int, int> position_;
    bool consumed_;
};

#endif // FOOD_H