"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to produce a horizontal win for Player X
    on the ninth move. This function performs exactly nine moves and
    returns the resulting game state.

    Returns:
        A CaroGame instance in X_WON state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win by X
    # Positions are chosen to create a line of 5 in a row
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - wins here
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")