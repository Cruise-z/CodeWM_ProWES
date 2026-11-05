#include "Food.h"

/**
 * @brief Constructs a new Food instance.
 */
Food::Food() : is_present_(false) {
    // Food is initially not present on the map
}

/**
 * @brief Generates food at the specified position.
 * @param position Position where food should be generated
 */
void Food::Generate(Position position) {
    position_ = position;
    is_present_ = true;
}

/**
 * @brief Consumes the food, making it disappear.
 */
void Food::Consume() {
    is_present_ = false;
}

/**
 * @brief Gets the current position of the food.
 * @return Position of the food
 */
Position Food::GetPosition() const {
    return position_;
}

/**
 * @brief Checks if food is currently present on the map.
 * @return True if food exists, false otherwise
 */
bool Food::IsPresent() const {
    return is_present_;
}