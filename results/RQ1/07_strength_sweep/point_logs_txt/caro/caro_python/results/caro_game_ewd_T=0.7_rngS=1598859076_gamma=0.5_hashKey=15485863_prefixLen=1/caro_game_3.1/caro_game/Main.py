"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal win for Player.X on the ninth move.
    This function performs exactly the specified moves without any input,
    randomness, or external dependencies beyond the caro package.
    
    Returns:
        A CaroGame instance in the final state after nine moves.
    """
    # Initialize the game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that leads to X win
    # These positions are chosen to create a horizontal line of 5 X's on the first row
    moves = [
        (0, 0),  # X plays first
        (1, 0),  # O plays second
        (0, 1),  # X plays third
        (1, 1),  # O plays fourth
        (0, 2),  # X plays fifth
        (1, 2),  # O plays sixth
        (0, 3),  # X plays seventh
        (1, 3),  # O plays eighth
        (0, 4),  # X plays ninth - wins horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status exactly once as specified
    print(f"Status: {final_game.status().value}")