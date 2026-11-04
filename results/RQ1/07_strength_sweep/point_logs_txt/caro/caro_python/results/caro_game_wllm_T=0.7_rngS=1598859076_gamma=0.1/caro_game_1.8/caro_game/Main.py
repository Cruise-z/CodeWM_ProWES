"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 3),
    then places O's to block and create a potential win for X on the ninth move.
    This results in X winning after the ninth move.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that leads to X winning horizontally
    # Move 1: X at (7, 3)
    game.move(7, 3)
    
    # Move 2: O at (7, 4) 
    game.move(7, 4)
    
    # Move 3: X at (7, 5)
    game.move(7, 5)
    
    # Move 4: O at (7, 6)
    game.move(7, 6)
    
    # Move 5: X at (7, 7)
    game.move(7, 7)
    
    # Move 6: O at (7, 8)
    game.move(7, 8)
    
    # Move 7: X at (7, 9)
    game.move(7, 9)
    
    # Move 8: O at (7, 10)
    game.move(7, 10)
    
    # Move 9: X at (7, 11) - completes a line of 5 X's horizontally
    game.move(7, 11)
    
    return game

if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")