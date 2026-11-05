"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # Moves are designed to create a horizontal line of 5 stones for X
    moves = [
        (7, 6),  # X places at (7,6)
        (7, 5),  # O places at (7,5)
        (7, 7),  # X places at (7,7)
        (7, 4),  # O places at (7,4)
        (7, 8),  # X places at (7,8)
        (7, 3),  # O places at (7,3)
        (7, 9),  # X places at (7,9)
        (7, 2),  # O places at (7,2)
        (7, 10)  # X places at (7,10) - this completes 5 in a row horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final game state
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status once as required
    print(f"Status: {final_game.status().value}")