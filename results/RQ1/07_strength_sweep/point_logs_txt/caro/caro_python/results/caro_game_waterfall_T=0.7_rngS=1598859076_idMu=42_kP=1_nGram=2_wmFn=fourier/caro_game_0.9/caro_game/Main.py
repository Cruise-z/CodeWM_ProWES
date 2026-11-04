"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and Player.X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    # Positions: (row, col) for Player.X moves
    x_moves = [
        (7, 5), (7, 6), (7, 7), (7, 8), (7, 9),  # 5 in a row
        (6, 5), (8, 5), (6, 6), (8, 6)           # Extend to 9 total
    ]
    
    # Make all moves
    for row, col in x_moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print the status once as required
    print(f"Status: {final_game.status().value}")