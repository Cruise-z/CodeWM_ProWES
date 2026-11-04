"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Prints the final game status and exits.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    # Positions: (row, col) for horizontal line
    moves = [
        (7, 5),  # X plays at center-left
        (8, 5),  # O plays below X
        (7, 6),  # X plays to the right
        (8, 6),  # O plays below X
        (7, 7),  # X plays further right
        (8, 7),  # O plays below X
        (7, 8),  # X plays even further right
        (8, 8),  # O plays below X
        (7, 9),  # X plays at the end of the line (wins)
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()