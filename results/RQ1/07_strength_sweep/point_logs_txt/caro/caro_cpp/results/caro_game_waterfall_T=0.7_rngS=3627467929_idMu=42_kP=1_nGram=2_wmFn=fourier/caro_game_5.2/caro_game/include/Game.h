#ifndef GAME_H
#define GAME_H

#include "Player.h"
#include "Rules.h"
#include <vector>
#include <array>

class Game {
public:
    // Constructor
    Game();
    
    // Destructor
    ~Game();
    
    // Start the game
    void start_game();
    
    // End the game
    void end_game();
    
private:
    // Player objects for the two players
    Player player1_;
    Player player2_;
    
    // Rules object for checking win conditions
    Rules rules_;
    
    // Game board represented as a 3x3 grid
    std::array<std::array<int, 3>, 3> board_;
    
    // Current player turn (1 or 2)
    int current_player_;
    
    // Initialize the game board
    void initialize_board();
    
    // Display the current game board
    void display_board() const;
    
    // Get player's move and validate it
    bool get_player_move(int player_id);
    
    // Process a player's move
    bool process_move(int row, int col, int player_id);
    
    // Check if the game has ended (win or draw)
    bool is_game_over() const;
    
    // Determine the winner
    int get_winner() const;
};

#endif // GAME_H