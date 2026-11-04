"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state."""
    # Initialize game with default 15x15 board and Player.X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - Should win here
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")