#include "GameEngine.h"
#include <iostream>

int main() {
    try {
        GameEngine game_engine;
        game_engine.run();
    } catch (const std::exception& e) {
        std::cerr << "Error: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}