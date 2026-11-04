#include "GameEngine.h"
#include <iostream>

int main() {
    GameEngine game_engine;
    
    try {
        game_engine.run();
    } catch (const std::exception& e) {
        std::cerr << "Error running game: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}