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
    
    # Canonical nine-move sequence for horizontal win by X
    # Positions: (row, col) for each move
    moves = [
        (7, 5),  # X places at center left
        (7, 6),  # O places adjacent to X
        (7, 4),  # X places left of previous X
        (7, 7),  # O places adjacent to first O
        (7, 3),  # X places left of previous X
        (7, 8),  # O places adjacent to first O
        (7, 2),  # X places left of previous X
        (7, 9),  # O places adjacent to first O
        (7, 1),  # X places left of previous X - completes 5 in a row!
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return final game state
    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print the final status once
    print(f"Status: {final_game.status().value}")