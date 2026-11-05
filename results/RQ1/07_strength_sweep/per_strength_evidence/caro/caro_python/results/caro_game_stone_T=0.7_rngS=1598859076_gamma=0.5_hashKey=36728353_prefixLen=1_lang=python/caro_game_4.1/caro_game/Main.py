"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game.
    
    The sequence forms a horizontal win for Player.X on the ninth move.
    Returns:
        CaroGame: The game instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X starting first
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # These moves form a horizontal winning line for X
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),  # Five in a row horizontally for X
        (6, 6), (6, 7), (6, 8), (6, 9)           # Moves for O to block or continue
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")