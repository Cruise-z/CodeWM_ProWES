"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state."""
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    #Canonical nine-move horizontal win sequence (row 7, columns 0-8):
    # X, O, X, O, X, O, X, O, X
    horizontal_win_moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - winning move
    ]
    
    for row, col in horizontal_win_moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")