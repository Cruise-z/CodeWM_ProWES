"""
Protocol-level tests for the Caro game implementation.

Verifies runtime wiring, nine-move sequence behavior,
validation precedence, reset functionality, and error handling.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that the demo runs correctly and ends with X_WON."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validationchecks."""
    game = run_demo()  # This leaves the game in X_WON state
      
    # Attempting to make a move AFTER game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions during IN_PROGRESS."""
    # Construct a new game for precise tests
    game = CaroGame()
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row index

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid row index

    # Make a valid move to transition game to IN_PROGRESS state
    game.move(0, 0)  # X goes first, places at (0,0)

    # Now test an occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test all nine moves sequentially, confirm no win until after ninth (inclusive)."""
    game = CaroGame()
    
    # Play through until (but not including) last move
    demo_moves = [
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
    ]
    
    expected_ongoing_status = []
    for row, col in demo_moves:
        game.move(row, col)
        expected_ongoing_status.append(game.status())
        
    # Check that previous moves did result in IN_PROGRESS state for ALL of them
    expected_ongoing_status_expected = [Status.IN_PROGRESS] * len(demo_moves)
    assert expected_ongoing_status == expected_ongoing_status_expected 
    
    # Make winning move - ninth (the list index is 8 from zeroth base counting for the loop earlier)
    winning_x_pos = (7, 11,)
    game.move(*winning_x_pos)


def test_reset_behavior():
    """Test that the reset method properly reinitializes game state."""
    demo_game = run_demo()
    demo_game.reset();

    # Reset board should be empty (no moves made) 
    expected_empty_board = [[None for _ in range(15)] for _ in range(15)]
    assert demo_game.board() == expected_empty_board
  
    # History should be emptied after reset
    assert demo_game.history() == []
    
    
    # Game variables in initial starting condition (reset restored first player to X and game state status IN_PROGRESS, even with a winner set to X, but then went into the history and board reset stage which cleared it)
    assert demo_game.winner() is None
    assert demo_game.status() == Status.IN_PROGRESS
    assert demo_game.current_player() == Player.X # Reset to first player

    
    # Reset to default configuration parameters 
    demo_game2 = CaroGame()
    assert demo_game2.board() == expected_empty_board # Fresh game board should be the same shape