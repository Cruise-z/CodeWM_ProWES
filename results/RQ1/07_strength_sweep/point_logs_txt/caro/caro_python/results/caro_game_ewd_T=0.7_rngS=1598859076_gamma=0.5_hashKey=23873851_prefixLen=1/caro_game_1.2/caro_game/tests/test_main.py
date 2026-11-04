"""Automated tests for the Caro game main module and core functionality."""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Import and run the demo function
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board shows the correct pattern
    board_state = final_game.board()
    expected_row = 7
    expected_cols = [3, 4, 5, 6, 7, 8, 9, 10, 11]
    
    # Check that the winning sequence is present
    for col in expected_cols:
        assert board_state[expected_row][col] == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError takes precedence over other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    for row, col in moves:
        game.move(row, col)
    
    # Make the winning move
    game.move(7, 11)
    
    # Verify game is won
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the game state hasn't changed
    assert game.status() == Status.X_WON


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately for invalid moves."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Execute the exact canonical moves
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify no win after first 8 moves
        assert game.status() == Status.IN_PROGRESS
    
    # Make the winning move
    game.move(7, 11)
    
    # Verify win
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 7)
    game.move(8, 8)
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify current player is restored to first player
    assert game.current_player() == Player.X
    
    # Verify winner is None
    assert game.winner() is None