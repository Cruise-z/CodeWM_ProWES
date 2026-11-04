"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Prints the final status once and exits.

    Returns:
        The game state after executing all nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # Moves are chosen to create a horizontal win for X on the 9th move
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)  # This move completes the horizontal line of 5 for X
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()