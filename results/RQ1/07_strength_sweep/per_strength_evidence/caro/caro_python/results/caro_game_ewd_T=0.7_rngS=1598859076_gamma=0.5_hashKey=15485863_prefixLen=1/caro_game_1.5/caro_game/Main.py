"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    # Positions: (row, col) for each move
    moves = [
        (7, 5),  # X plays at center-left
        (7, 6),  # O plays adjacent to X
        (7, 7),  # X plays next to previous X
        (7, 8),  # O plays adjacent to previous O
        (7, 9),  # X plays next to previous X
        (7, 4),  # O plays left of first X
        (7, 10), # X plays right of last X
        (7, 3),  # O plays left of first X
        (7, 11), # X plays right of last X - completes five in a row!
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")