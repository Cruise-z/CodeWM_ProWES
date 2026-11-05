#ifndef FOOD_H
#define FOOD_H

#include <utility>

class Food {
public:
    // Constructor
    Food();
    
    // Deleted copy constructor and assignment operator
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate food at given position
    void generate(std::pair<int, int> position);
    
    // Consume food (remove it)
    void consume();
    
    // Get food position
    std::pair<int, int> getPosition() const;
    
    // Check if food is currently active
    bool isActive() const;

private:
    // Food position
    std::pair<int, int> position_;
    
    // Whether food is currently active/on the map
    bool active_;
};

#endif // FOOD_H