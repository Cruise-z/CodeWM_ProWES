#ifndef PLAYER_H
#define PLAYER_H

class Player {
public:
    // Default constructor
    Player();
    
    // Destructor
    ~Player();
    
    // Place a mark at the specified position
    // Parameters:
    //   position: the position where the mark should be placed (1-9 for a standard board)
    void place_mark(int position);
};

#endif // PLAYER_H