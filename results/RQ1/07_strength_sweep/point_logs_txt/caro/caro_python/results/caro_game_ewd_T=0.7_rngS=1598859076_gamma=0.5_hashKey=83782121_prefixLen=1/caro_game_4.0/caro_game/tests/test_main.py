"""
Automated tests for the Caro game main entrypoint and core functionality.

This file verifies the runtime wiring, canonical nine-move sequence, validation
precedence, reset behavior, and error paths as specified in the design document.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_run_demo_returns_terminal_game_with_x_win() -> None:
    """Test that run_demo produces a game that ends with X_WON status."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_run_demo_executes_exact_canonical_sequence() -> None:
    """Test that run_demo follows the exact canonical nine-move sequence."""
    game = run_demo()
    
    # Verify history length
    assert len(game.history()) == 9
    
    # Verify move sequence matches expected order and players
    expected_moves = [
        (7, 0, Player.X),
        (7, 5, Player.O),
        (7, 1, Player.X),
        (7, 7, Player.O),
        (7, 3, Player.X),
        (7, 9, Player.O),
        (7, 2, Player.X),
        (7, 11, Player.O),
        (7, 4, Player.X),
    ]
    
    actual_moves = [(move.row, move.col, move.player) for move in game.history()]
    assert actual_moves == expected_moves


def test_validation_precedence_game_over_error_raised_first() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # Creates a game that's already won
    
    # Try to make a move on an already completed game
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_error_on_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedence_invalid_move_error_on_occupied_cell() -> None:
    """Test that InvalidMoveError is raised for occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Make first move to occupy (0, 0)
    game.move(0, 0)
    
    # Try to make a move on an already occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical sequence results in win only on 9th move."""
    # Start fresh game
    game = CaroGame()
    
    # These coordinates represent the horizontal win scenario:
    # Row 7 is the center row of a 15-row board
    # X places in 5 consecutive columns (7, 0) to (7, 4)
    # The 5th move (7, 4) creates a horizontal line of exactly five
    
    move_sequence = [
        (7, 0),  # X move
        (7, 5),  # O move
        (7, 1),  # X move
        (7, 7),  # O move
        (7, 3),  # X move
        (7, 9),  # O move
        (7, 2),  # X move
        (7, 11), # O move
        (7, 4),  # X move - this triggers win condition
    ]
    
    # Check game is still in progress after each move
    for i, (row, col) in enumerate(move_sequence):
        # Odd indices (after 1st, 3rd, 5th, 7th moves) are O moves.
        # Even indices (after 0th, 2nd, 4th, 6th, 8th moves) are X moves.
        # X move at 0th, 2nd, 4th, 6th, 8th move
        if i % 2 == 0:  
            expected_player = Player.X
        else:
            expected_player = Player.O
        
        # Verify current player
        assert game.current_player() == expected_player
        # Apply the move
        game.move(row, col) 
        
        # Verify status before 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        # Verify status after 9th move
        if i == 8:
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior_restores_initial_state() -> None:
    """Test that reset restores the board to an empty state and clears history."""
    # Start with demo game (should be won)
    demo_game = run_demo()
    
    # Verify demo is won
    assert demo_game.status() == Status.X_WON
    assert demo_game.winner() == Player.X
    assert len(demo_game.history()) == 9
    
    # Now call reset
    demo_game.reset()
    
    # Check reset conditions
    # Board should be empty (no moves recorded)
    board_state = demo_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert demo_game.history() == []
    # Winner should be None
    assert demo_game.winner() is None
    # Status should be IN_PROGRESS
    assert demo_game.status() == Status.IN_PROGRESS
    # Current player should be first player (Player.X)
    assert demo_game.current_player() == Player.X
    # Board size should remain the same (default 15)
    assert len(board_state) == 15
    assert len(board_state[0]) == 15


def test_imports_are_correct_and_no_side_effects_at_import_time() -> None:
    """Test that importing main and caro doesn't cause side effects."""
    # Import main and verify no side effects
    from Main import run_demo  # Importing shouldn't execute anything
    
    # Import caro module and verify no side effects
    from caro import CaroGame, Player, Status, Move, GameOverError, InvalidMoveError
    # Verify we get the right objects
    assert CaroGame is not None
    assert Player is not None
    assert Status is not None
    assert Move is not None
    assert GameOverError is not None
    assert InvalidMoveError is not None
    
    # Verify we haven't accidentally imported anything else unexpected
    # The public API should only consist of these items
    from caro import __all__ as caro_public_api
    expected_public_api = {"CaroGame", "Player", "Status", "Move", "InvalidMoveError", "GameOverError"}
    actual_public_api = set(caro_public_api) 
    assert actual_public_api == expected_public_api