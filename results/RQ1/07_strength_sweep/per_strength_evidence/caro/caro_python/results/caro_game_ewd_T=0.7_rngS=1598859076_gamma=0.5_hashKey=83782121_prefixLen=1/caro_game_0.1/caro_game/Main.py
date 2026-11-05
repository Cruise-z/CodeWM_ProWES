"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal X win
    # Positions: (row, col) for X to win on the ninth move
    moves = [
        (7, 0), (8, 0),  # O places at (8, 0) - block
        (7, 1), (8, 1),  # O places at (8, 1) - block  
        (7, 2), (8, 2),  # O places at (8, 2) - block
        (7, 3), (8, 3),  # O places at (8, 3) - block
        (7, 4),          # X wins here (horizontal line of 5)
    ]
    
    # Execute the moves
    for move in moves:
        row, col = move
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status
    print(f"Status: {final_game.status().value}")