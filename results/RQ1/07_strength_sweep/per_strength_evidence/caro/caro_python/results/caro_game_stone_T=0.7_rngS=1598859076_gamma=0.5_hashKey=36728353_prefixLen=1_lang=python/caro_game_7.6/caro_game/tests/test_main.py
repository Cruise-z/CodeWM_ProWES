"""Tests for the Caro game demo and core functionality.

These tests validate:
- Runtime wiring and demo execution
- Validation precedence (GameOver before other checks)
- Canonical九 move sequence leading to X win
- Reset behavior restoring initial state
- Proper exception raising for error conditions
"""

import sys
from typing import List

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test the demo runtime wiring: import, construct, run, assert final state."""
    # Capture print output
    from io import StringIO
    import contextlib
    
    f = StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    # Verify single output line matches expectation
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before other validation checks if game is finished."""
    game = CaroGame()
    
    # First make a few valid moves
    game.move(7, 7)
    game.move(8, 8)
    
    # Complete the win
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 4)
    game.move(7, 3)
    
    # Now game is won, next move raises GameOverError before other checks
    try:
        game.move(7, 2)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected
    except Exception as e:
        assert False, f"Wrong exception type: {type(e)}, expected GameOverError"

    # State should be unchanged
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Still last player
    assert len(game.history()) == 6


def test_validation_precedence_invalid_moves() -> None:
    """Test InvalidMoveError for out of bounds and occupied positions on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Test Out of Bounds
    try:
        game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
    except Exception as e:
        assert False, f"Wrong exception type: {type(e)}, expected InvalidMoveError"
    
    try:
        game.move(15, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
    except Exception as e:
        assert False, f"Wrong exception type: {type(e)}, expected InvalidMoveError"
    
    try:
        game.move(7, 15)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
    except Exception as e:
        assert False, f"Wrong exception type: {type(e)}, expected InvalidMoveError"

    # Test occupied position
    game.move(7, 7)
    try:
        game.move(7, 7)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
    except Exception as e:
        assert False, f"Wrong exception type: {type(e)}, expected InvalidMoveError"

    # Verify that the board and state haven't changed
    assert game.status() == Status.IN_PROGRESS
    assert game.history() == [Move(7, 7, Player.X)]
    assert game.current_player() == Player.O
    assert game.winner() is None


def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test the nine canonical move sequence results in an X win on ninth move."""
    moves = [
        (7, 6),
        (7, 7),  # Second move by X
        (7, 5),  # Third: second O
        (7, 8),
        (7, 4),
        (7, 9),  # Sixth: second X
        (7, 3),  # Seventh: second O
        (7, 10),
        (7, 2)   # Ninth: winning move for X
    ]
    
    game = CaroGame(first_player=Player.X)
    
    for i, (r, c) in enumerate(moves[:-1]):
        game.move(r, c)
        if i == 7:  # After eight moves, check that status is not won yet
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
    
    last_move = moves[-1]
    try:
        game.move(*last_move)
    except GameOverError:
        assert False, "Should have completed successfully, not throw a GameOverException"

    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.history()[-1].player == Player.X
    assert game.history()[-1].row == last_move[0]
    assert game.history()[-1].col == last_move[1]


def test_reset_behavior() -> None:
    """Test the reset method properly resets game to initial state."""
    moves = [
        (7, 6),
        (7, 7), 
        (7, 5),
        (7, 8),
        (7, 4)  # Let's say we stop before win
    ]
    
    original_size = 15
    original_first_player = Player.O
    
    game = CaroGame(size=original_size, first_player=original_first_player)
    
    for r, c in moves:
        game.move(r, c)
    
    initial_status = game.status()  # Not IN_PROGRESS now
    initial_history_length = len(game.history())
    initial_player = game.current_player()
    initial_winner = game.winner()
    

    board_before_reset = game.board()

    game.reset()

    board_after_reset = game.board()

    expected_empty_matrix = [[None for _ in range(original_size)] for _ in range(original_size)]
    
    # Verify that the board became empty and identical
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.history() == [], f"Histories don't equal: {len(game.history())} != 0 "
    
    if board_before_reset != expected_empty_matrix:
        assert False, f"After reset, Board contents were not cleared: {repr(board_before_reset[:3][:3])}"
        
    if board_after_reset != expected_empty_matrix:
        assert False, f"After reset, Board contents were not cleared: {repr(board_after_reset[:3][:3])}"

    assert game.current_player() == original_first_player
    assert game._first_player == original_first_player
    assert game._board.size ==  original_size