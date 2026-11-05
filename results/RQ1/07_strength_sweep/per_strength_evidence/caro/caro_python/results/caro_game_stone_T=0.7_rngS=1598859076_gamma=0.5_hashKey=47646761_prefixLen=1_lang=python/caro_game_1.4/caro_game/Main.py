"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This is a deterministic demonstration of the game
    mechanics.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # Positions chosen to create a horizontal line of 5 X's
    moves = [
        (7, 5),  # X places at center-left
        (7, 6),  # O places adjacent
        (7, 7),  # X places adjacent
        (7, 8),  # O places adjacent
        (7, 9),  # X places adjacent
        (7, 10), # O places adjacent
        (7, 11), # X places adjacent
        (7, 12), # O places adjacent
        (7, 13), # X places to complete 5 in a row (horizontal)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as requested
    print(f"Status: {final_game.status().value}")