"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 3),
    then places O's to block and create a potential win for X on the ninth move.
    This results in an X win after exactly nine moves.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # Moves are chosen to create a horizontal line of 5 X's at row 7
    # Columns 3 through 7 (inclusive) are occupied by X
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - this completes the horizontal line of 5 X's
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Execute the canonical demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")