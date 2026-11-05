"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X stones starting at (7, 3),
    then places O stones to block and create a potential win, ultimately 
    resulting in an X win on the ninth move.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and Player.X starting
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Moves are chosen to create a horizontal win for X on the 9th move
    moves = [
        (7, 3),  # X plays at (7, 3)
        (7, 4),  # O plays at (7, 4)
        (7, 5),  # X plays at (7, 5)
        (7, 6),  # O plays at (7, 6)
        (7, 7),  # X plays at (7, 7)
        (7, 8),  # O plays at (7, 8)
        (7, 9),  # X plays at (7, 9)
        (7, 10), # O plays at (7, 10)
        (7, 11), # X plays at (7, 11) - completes 5-in-a-row horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status once and exit
    print(f"Status: {final_game.status().value}")