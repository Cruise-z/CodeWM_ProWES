"""
Tests for the Caro game main entrypoint and core functionalities.
This file contains protocol-level tests that verify:
- Runtime wiring via Main.run_demo()
- Canonical nine-move horizontal win behavior
- Validation precedence (GameOverError before other checks)
- InvalidMoveError for out-of-bounds and occupied cells during IN_PROGRESS
- Reset behavior restoring initial state
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_run_demo_returns_correct_final_state() -> None:
    """Test that run_demo() returns a game with X_WON status after nine moves."""
    # Act
    demo_game = run_demo()
    
    # Assert
    assert demo_game.status() == Status.X_WON
    assert demo_game.winner() == Player.X
    assert len(demo_game.history()) == 9


def test_validation_precedence_game_over_raises_error() -> None:
    """Test that GameOverError is raised before any other validation checks when game is over."""
    # Arrange
    game = run_demo()  # Creates a game that's already won
    
    # Act & Assert
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_out_of_bounds_raises_error() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS game."""
    # Arrange
    game = CaroGame()
    
    # Act & Assert
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col


def test_validation_precedence_occupied_cell_raises_error() -> None:
    """Test that InvalidMoveError is raised for occupied cells during IN_PROGRESS game.""" 
    # Arrange
    game = CaroGame()
    
    # Make first move to occupy a cell
    game.move(0, 0)
    
    # Act & Assert
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact nine-move sequence creates a horizontal win for X."""
    # Arrange
    game = CaroGame()
    
    # These coordinates are chosen such that:
    # - Moves 1-5 place X's horizontally starting at (7, 0)
    # - Moves 6-8 place O's horizontally
    # - Move 9 (7, 8) completes 5 X's horizontally from (7, 0) to (7, 4) 
    #   and then continues the line with (7, 5) to (7, 8) to make 5+ in total
    canonical_moves = [
        (7, 0),  # X move 1
        (7, 1),  # O move 1
        (7, 2),  # X move 2
        (7, 3),  # O move 2
        (7, 4),  # X move 3
        (7, 5),  # O move 3
        (7, 6),  # X move 4
        (7, 7),  # O move 4
        (7, 8),  # X move 5 - this is the winning move
    ]
    
    # Act & Assert: Play moves and verify win occurs exactly on 9th move
    for i, (row, col) in enumerate(canonical_moves):
        # Verify game is still in progress except on last move
        if i < 8:  # Not yet the 9th move
            assert game.status() == Status.IN_PROGRESS
    
        # Perform the actual move
        game.move(row, col)
        
        # Verify game state changes correctly
        if i < 7:  # Not yet the 9th move, so still in progress (7 moves done)
            assert game.status() == Status.IN_PROGRESS
        elif i == 7:  # 8th move, still in progress
            assert game.status() == Status.IN_PROGRESS
        else:  # 9th move, should now have X_WON
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            break
            
    # Final verification after completing all moves
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # Player O was about to make a move, so it was X's turn


def test_game_reset_restores_initial_state() -> None:
    """Test that reset() restores the board to initial empty state with correct settings."""
    # Arrange
    original_game = run_demo()  # Get a game that's won
    
    # Act
    original_game.reset()
    
    # Assert
    # Board state should be clean
    board_state = original_game.board()
    expected_empty_grid = [[None for _ in range(15)] for _ in range(15)]
    assert board_state == expected_empty_grid
    
    # History should be emptied
    assert original_game.history() == []
    
    # Winner should not exist
    assert original_game.winner() is None
    
    # Current Player should reset
    assert original_game.current_player() == Player.X  # Default starts with X
    
    # Status should reset
    assert original_game.status() == Status.IN_PROGRESS
    
    # Size remains 15 (default)
    assert len(board_state) == 15
    assert all(len(row) == 15 for row in board_state)