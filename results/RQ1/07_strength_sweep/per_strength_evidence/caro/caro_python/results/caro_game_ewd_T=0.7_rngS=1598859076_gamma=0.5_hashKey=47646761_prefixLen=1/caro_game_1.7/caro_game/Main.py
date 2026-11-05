"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence produces a horizontal win for Player X on the ninth move.
    Prints a single status line and exits.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create game with default 15x15 board and X starting
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal X win
    # Positions: (row, col) for each move
    moves = [
        (7, 5),  # X
        (7, 6),  # O  
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
        (7, 11), # X - wins here
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")
    
    return game

if __name__ == "__main__":
    run_demo()