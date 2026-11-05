"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game prints its final status and exits.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize game with default 15x15 board and Player X starting
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for Player X
    # Positions chosen to create a horizontal line of 5 stones
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - should win here
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")
    
    return game

if __name__ == "__main__":
    run_demo()