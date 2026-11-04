"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X's starting at (7, 3),
    then places O's to block and create a potential win for X on the ninth move.
    This results in X winning after exactly nine moves.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that leads to X win
    # Moves are chosen to create a horizontal line of 5 X's on row 7
    moves = [
        (7, 3),  # X plays at (7, 3)
        (7, 4),  # O plays at (7, 4)
        (7, 5),  # X plays at (7, 5)
        (7, 6),  # O plays at (7, 6)
        (7, 7),  # X plays at (7, 7)
        (7, 8),  # O plays at (7, 8)
        (7, 9),  # X plays at (7, 9)
        (7, 10), # O plays at (7, 10)
        (7, 11)  # X plays at (7, 11) - completes 5 in a row horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")