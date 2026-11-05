"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for X on the ninth move.
    This function makes exactly nine moves: 
    - First five moves by X in a horizontal line
    - Next four moves by O in a horizontal line, blocking the fifth
    - Final move by X completes the five-in-a-row
    
    Returns:
        The final CaroGame instance after all moves have been executed.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # Positions chosen to create horizontal win for X on 9th move
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 4),  # X move 2  
        (7, 7),  # O move 2
        (7, 3),  # X move 3
        (7, 8),  # O move 3
        (7, 2),  # X move 4
        (7, 9),  # O move 4
        (7, 1),  # X move 5 - completes 5-in-a-row for X!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")