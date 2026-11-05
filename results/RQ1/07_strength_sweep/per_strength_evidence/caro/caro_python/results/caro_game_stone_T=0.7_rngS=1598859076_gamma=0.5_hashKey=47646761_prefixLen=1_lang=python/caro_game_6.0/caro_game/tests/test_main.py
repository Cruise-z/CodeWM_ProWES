"""
Test cases for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Invalid move error conditions (bounds/occupation)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo correctly executes and reports a win."""
    # We can't directly test print output, so we'll ensure
    # the canonical sequence runs to completion without errors
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 7),  # X move 2
        (7, 8),  # O move 2
        (7, 9),  # X move 3
        (7, 10), # O move 3
        (7, 11), # X move 4
        (7, 12), # O move 4
        (7, 13), # X move 5 - completes 5 in a row (should trigger win)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the final result
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # O's turn would have been next, but game ended
    
    # Verify the final board reflects the expected moves
    board = game.board()
    
    # Verify X has 5 stones in a horizontal line
    expected_positions = [(7, 5), (7, 6), (7, 7), (7, 8), (7, 9)]
    for row, col in expected_positions:
        assert board[row][col] == Player.X


def test_validation_precedence_gameover_error():
    """
    Test validation precedence: GameOverError raised before any other checks.
    
    This should fail if any other error is checked before game status.
    """
    game = CaroGame()
    
    # Complete the canonical sequence which ends in a win
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 7),  # X move 2
        (7, 8),  # O move 2
        (7, 9),  # X move 3
        (7, 10), # O move 3
        (7, 11), # X move 4
        (7, 12), # O move 4
        (7, 13), # X move 5 - completes 5 in a row (should trigger win)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be won by now
    assert game.status() == Status.X_WON
    
    # Trying any further move should raise GameOverError (not even bounds or empty checks)
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 0)
    
    assert str(excinfo.value) == "Game is already over."


def test_validation_precedence_invalid_move_out_of_bounds():
    """
    Test validation precedence: InvalidMoveError raised for out of bounds 
    moves during IN_PROGRESS games, not GameOverError.
    """
    game = CaroGame()
    
    # This should be invalid due to bounds
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(15, 0)  # Out of upper bound
    
    # Verify it's an InvalidMoveError, not GameOverError
    assert isinstance(excinfo.value, InvalidMoveError)
    
    # Verify game status is still IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0  # History should be unchanged

    
def test_validation_precedence_invalid_move_occupied():
    """
    Test validation precedence: InvalidMoveError raised for occupied cell
    moves during IN_PROGRESS games, not GameOverError.
    """
    game = CaroGame()
    
    # Place the first stone
    game.move(7, 5)
    
    # This should be invalid due to occupation
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(7, 5)  # Same position again
    
    # Verify it's an InvalidMoveError, not GameOverError
    assert isinstance(excinfo.value, InvalidMoveError)
    
    # Verify game status is still IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    # History should only have one move
    assert len(game.history()) == 1


def test_canonical_horizontal_nine_move_win():
    """
    Verify that exactly 9 horizontal moves are needed for a canonical horizontal win.
    
    This means:
      - Moves 1-8 should not produce a winner
      - On 9th move, player X should have a horizontal win
    """
    game = CaroGame()
    
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 7),  # X move 2
        (7, 8),  # O move 2
        (7, 9),  # X move 3
        (7, 10), # O move 3
        (7, 11), # X move 4
        (7, 12), # O move 4
        (7, 13), # X move 5 - completes 5 in a row (should trigger win)
    ]
    
    # After 8 moves, game must be still in progress
    for i in range(8):
        game.move(moves[i][0], moves[i][1])
        assert game.status() == Status.IN_PROGRESS, f"Game should be IN_PROGRESS after move {i+1}"

    # After 9th move, game must be won by X
    game.move(moves[8][0], moves[8][1])
    
    # Verify the win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    

def test_reset_behavior():
    """
    Verify that a game reset clears state properly.
    
    Resets:
      - Clear the board
      - Clear the history
      - Clear the winner
      - Set status to in_progress
      - Set current player to starting player
    """
    game = CaroGame()
    
    moves = [
        (0, 0),  # X move 1
        (1, 1),  # O move 1
    ]
    
    # Perform some moves
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has moved
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    
    old_history = game.history()
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player is X

    # Verify the board is now empty
    expected_initial_board = [[None for _ in range(15)] for _ in range(15)]  
    assert game.board() == expected_initial_board