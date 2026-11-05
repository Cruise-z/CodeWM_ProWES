"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This is a deterministic demonstration of the game
    mechanics.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates are chosen to create a horizontal line of 5 stones
    # for Player X on the 9th move
    moves = [
        (7, 6), (8, 6),  # O places at (8,6) to block
        (7, 7), (8, 7),  # O places at (8,7) to block  
        (7, 8), (8, 8),  # O places at (8,8) to block
        (7, 9), (8, 9),  # O places at (8,9) to block
        (7, 10),         # X wins here (horizontal line: 7,6 to 7,10)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")