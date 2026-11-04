#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include <cstdint>

/**
 * Represents a food item in the Snake game.
 * Handles generation and consumption of food items.
 */
class Food {
public:
    /**
     * Constructs a new Food instance.
     * Initializes the food at a default position.
     */
    Food();

    /**
     * Generates a new food position.
     * Places the food at a random location on the game map.
     * 
     * @param map_width  The width of the game map
     * @param map_height The height of the game map
     */
    void generate(uint32_t map_width, uint32_t map_height);

    /**
     * Consumes the food item.
     * This method is called when the snake eats the food.
     * After consumption, the food should be regenerated.
     */
    void consume();

    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food
     */
    Position getPosition() const;

    /**
     * Sets the position of the food.
     * 
     * @param position The new food position
     */
    void setPosition(const Position& position);

    /**
     * Checks if the food is currently consumed.
     * 
     * @return True if the food has been consumed, false otherwise
     */
    bool isConsumed() const;

private:
    /**
     * The current position of the food on the game map.
     */
    Position position_;

    /**
     * Flag indicating whether the food has been consumed.
     */
    bool consumed_;
};

#endif // FOOD_H