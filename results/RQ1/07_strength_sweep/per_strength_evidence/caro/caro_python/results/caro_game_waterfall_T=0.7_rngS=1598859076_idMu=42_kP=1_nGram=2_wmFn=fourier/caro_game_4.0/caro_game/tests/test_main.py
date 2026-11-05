"""Automated tests for the Caro game implementation.

These tests verify:
- Runtime wiring and the canonical nine-move demo
- Core game rules and validation precedence
- Reset behavior and error handling
"""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_demo():
    """Verify the demo execution produces expected final state."""
    final_game = run_demo()
    
    # Check that the game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Check the history has exactly 9 moves
    hist = final_game.history()
    assert len(hist) == 9
    
    # Verify all moves were made by Player.X
    for move in hist:
        assert move.player == Player.X
    
    # Check the specific sequence of moves that should lead to a win
    expected_moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
                     (7, 5), (7, 6), (7, 7), (7, 8)]
    
    actual_moves = [(m.row, m.col) for m in hist]
    assert actual_moves == expected_moves


def test_validation_precedence():
    """Verify validation order: GameOverError before any other checks."""
    game = CaroGame()
    
    # Make moves to get close to a win
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7)]
    
    for row, col in moves:
        game.move(row, col)
    
    # At this stage, game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Now make a move that would cause X to win
    game.move(7, 8)
    assert game.status() == Status.X_WON
    
    # Trying to make another move after game ends should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Even if the position were valid and in bounds, game_over should take precedence
    # Make sure subsequent move attempts still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)


def test_invalid_move_validation():
    """Verify InvalidMoveError for out-of-bounds and occupied positions in IN_PROGRESS state."""
    game = CaroGame()
    
    # Trying to move outside board bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(20, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 20)
    
    # Make a legal move so we're in a good state
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    
    # Trying to place on an occupied spot should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # If 7,7 was just played, this should be OK, but make sure it is
    # But actually, try to make a second legal move:
    game.move(7, 6)
    # Now try to take 7,6 again
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)

    # Make sure state did not change
    assert game.status() == Status.IN_PROGRESS
    hist_len = len(game.history())
    # Make sure only two moves have been recorded
    assert hist_len == 2

    
def test_canonical_nine_move_horizontal_win():
    """Verify canonical nine-move sequence leads to X winning on the 9th move."""
    game = CaroGame()
    
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    
    # Check that no win happens until the 9th move
    for i, (r, c) in enumerate(moves[:-1]):
        previous_status = game.status()
        
        game.move(r, c)
        current_status = game.status()
        
        # All moves up to the 8th one should keep game in progress
        if i < 8:
            # Make sure no win occurred
            assert current_status == Status.IN_PROGRESS
    
    # Make last move that causes win
    last_row, last_col = moves[-1]
    
    # Before the last move is even played, game must be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Play the last winning move  
    game.move(last_row, last_col)
    
    # After playing last winning move game must be X_WON
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Verify reset() properly reinitializes game to clean state."""
    game = CaroGame()
    
    # Make several moves to get some history and status
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5)]
    
    expected_history_size = 0
    for r, c in moves:
        game.move(r, c)
        expected_history_size += 1
        
    # Make sure state updated accordingly
    assert len(game.history()) == expected_history_size
    assert game.status() == Status.IN_PROGRESS
    
    # Reset game
    game.reset()
    
    # Check board is clean and full of None values
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None

    # Check that history has been cleared    
    assert len(game.history()) == 0
    
    # Check that winner is reset
    assert game.winner() is None

    # Check that status is reset
    assert game.status() == Status.IN_PROGRESS
    
    # Check that current player is reset
    assert game.current_player() == Player.X
    
    # Check the size is preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15