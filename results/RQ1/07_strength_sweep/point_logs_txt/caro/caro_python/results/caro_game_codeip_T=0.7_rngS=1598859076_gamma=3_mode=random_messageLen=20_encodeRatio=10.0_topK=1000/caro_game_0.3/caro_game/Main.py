"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Prints the final game status and exits.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    # Positions: (0,0) through (0,8) for X, (0,9) through (0,10) for O
    moves = [
        (0, 0),  # X
        (0, 9),  # O
        (0, 1),  # X
        (0, 10), # O
        (0, 2),  # X
        (0, 11), # O
        (0, 3),  # X
        (0, 12), # O
        (0, 4),  # X - Win on 9th move
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()