"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game is played on a 15x15 board starting with
    Player X as the first player.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Construct game with default 15x15 board and Player X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for Player X
    # Positions chosen to create a horizontal line of 5 stones on the 9th move
    moves = [
        (7, 5), (8, 5), (7, 6), (8, 6), 
        (7, 7), (8, 7), (7, 8), (8, 8), 
        (7, 9)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")