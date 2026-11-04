"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to produce a horizontal win for Player.X
    on the ninth move. This demonstrates the core gameplay mechanics
    including move validation, win detection, and game state transitions.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize the game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates are chosen to create a scenario where X places
    # five stones in a row on the first row after the first eight moves
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - wins here
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as required by the protocol
    print(f"Status: {final_game.status().value}")