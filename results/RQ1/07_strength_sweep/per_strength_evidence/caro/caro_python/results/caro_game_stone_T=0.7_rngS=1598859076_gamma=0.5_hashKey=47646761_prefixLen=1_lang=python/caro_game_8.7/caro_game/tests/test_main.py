"""
Automated test cases for the CaroGame canonical demo and core behaviors.

This module ensures that:
1. Runtime wiring is working correctly (import, run_demo, exit)
2. The canonical nine-move sequence produces an X win
3. Validation precedence is respected (GameOverError before any other checks)
4. Error conditions are handled properly (InvalidMoveError for out of bounds/occupied)
5. Game state can be reset to initial configuration
"""

import pytest
from tests.test_main import Main
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """
    Verify that Main.run_demo correctly wires together CaroGame components
    and executes the canonical nine-move sequence producing an X win.
    """
    game = Main.run_demo()
    
    # Verify the final outcome is X_WON
    assert game.status() == Status.X_WON
    
    # Verify that exactly 9 moves have been executed
    assert len(game.history()) == 9
    
    # Verify the final player is X (the winner)
    assert game.winner() == Player.X


def test_validation_precedence():
    """
    Ensure that GameOverError is raised for moves when the game is already ended,
    regardless of move legality.
    """
    game = CaroGame()
    
    # Complete the canonical nine-move sequence
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8), (7, 9),
        (6, 5), (6, 6), (6, 7), (6, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # At end, game status is X_WON
    assert game.status() == Status.X_WON
    
    # Trying a 10th move must raise GameOverError, even though position is valid
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 0)
    
    expected_message = f"Game already ended with status: {Status.X_WON.value}"
    
    # Verify that error type is appropriate (tests check only type)
    assert isinstance(excinfo.value, GameOverError)
    
    # Verify that invalid move validation is still performed for IN_PROGRESS games
    game2 = CaroGame()
    
    # Out-of-bound movement should raise an error
    with pytest.raises(InvalidMoveError):
        game2.move(15, 5)  # Beyond maximum row index
        
    # Movement on an already occupied position should raise an error
    game2.move(7, 5)  # This should be valid
    with pytest.raises(InvalidMoveError):  # This should fail
        game2.move(7, 5)  # Position is now occupied

   
def test_canonical_win_condition():
    """
    Verify that a horizontal win with X only appears at the 9th move of the canonical sequence.
    """
    game = CaroGame()
    
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
    ]
    
    # Execute first 5 moves, ensure game still in_progress
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    
    moves_2 = [
       (6, 5),  # X
       (6, 6),  # O
       (6, 7),  # X
       (6, 8),  # O
    ]
    
    # Execute the next 4 moves
    for row, col in moves_2:
        game.move(row, col)
    
    # Finally, place the 9th move that creates five in a horizontal line
    game.move(6, 9)  # This should be the 9th move, creating a horizontal win for X 
    
    # Verify win condition
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """
    Ensure that Game.reset() reverts state fully and correctly.
    """
    game = CaroGame()
    
    moves = [
       (1, 5), (1, 6), (1, 7),(0, 5 ), (0, 6),
    ]
    
    # Perform some moves
    for row, col in moves:
        game.move(row, col)
    
    original_history_length = len(game.history()) 
    assert len(game.history()) > 0
    
    game.reset()  # Reset the board and game
    
    # Verify board is cleared
    expected_initial_board = [[None for i in range(15)] for j in range(15)]  
    assert game.board() == expected_initial_board
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game status is back to in_progress
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None  # Winner should be reset
    
    game2 = CaroGame()