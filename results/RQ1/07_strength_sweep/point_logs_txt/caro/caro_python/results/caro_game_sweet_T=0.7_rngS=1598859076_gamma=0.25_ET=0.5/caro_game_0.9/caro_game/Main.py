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
    
    # Canonical nine-move sequence that results in a horizontal X win
    # These coordinates form a horizontal line of 5 stones for X
    moves = [
        (7, 4), (6, 4), (7, 5), (6, 5), (7, 6), 
        (6, 6), (7, 7), (6, 7), (7, 8)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")