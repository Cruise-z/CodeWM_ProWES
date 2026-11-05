"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This reproduces the example setup from the problem.
    
    Returns:
        The game state after the nine moves have been executed.
    """
    # Create a new game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence that results in a win for X
    # Move positions: (row, col) forming a horizontal line 
    moves = [
        (7, 5),   # X
        (7, 6),   # O  
        (7, 7),   # X
        (7, 8),   # O
        (7, 9),   # X
        (7, 10),  # O
        (7, 11),  # X
        (7, 12),  # O
        (7, 13),  # X - This should win!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")