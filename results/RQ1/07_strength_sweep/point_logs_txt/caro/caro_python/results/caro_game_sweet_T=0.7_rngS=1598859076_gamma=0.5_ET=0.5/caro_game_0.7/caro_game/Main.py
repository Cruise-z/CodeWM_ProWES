"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Prints the final game status and exits.

    Returns:
        The CaroGame instance in its final state.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    # Positions: (row, col) for each move
    moves = [
        (7, 4), (6, 4), (7, 5), (6, 5), (7, 6), 
        (6, 6), (7, 7), (6, 7), (7, 8)
    ]
    
    # Execute each move
    for row, col in moves:
        game.move(row, col)
    
    # Print final status as required
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()