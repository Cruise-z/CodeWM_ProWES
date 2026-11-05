#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

class Food {
public:
    explicit Food();
    ~Food() = default;

    // Delete copy constructor and assignment operator to prevent copying
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;

    void Generate(Position position);
    Position GetPosition() const;
    void Consume();

private:
    Position position_;
    bool is_consumed_;
};

#endif // FOOD_H