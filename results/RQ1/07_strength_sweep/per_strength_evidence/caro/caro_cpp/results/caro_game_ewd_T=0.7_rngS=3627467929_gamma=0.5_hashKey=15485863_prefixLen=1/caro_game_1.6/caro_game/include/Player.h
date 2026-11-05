#ifndef PLAYER_H
#define PLAYER_H

#include <vector>
#include <cstdint>

class Player {
public:
    Player() = default;
    virtual ~Player() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Player(const Player&) = delete;
    Player& operator=(const Player&) = delete;
    
    /**
     * Place a mark at the specified position
     * @param position The position (0-8) where the mark should be placed
     * @return true if the mark was placed successfully, false otherwise
     */
    virtual bool place_mark(std::size_t position) = 0;
};

#endif // PLAYER_H