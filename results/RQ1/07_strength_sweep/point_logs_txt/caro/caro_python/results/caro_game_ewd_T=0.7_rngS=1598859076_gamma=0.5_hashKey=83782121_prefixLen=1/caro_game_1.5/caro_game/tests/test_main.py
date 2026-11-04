"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the expected configuration
    board = final_game.board()
    # Check that the winning move was made
    assert board[7][9] == Player.X
    # Check that the board is not full (since game ended early)
    assert not final_game.board().is_full() if hasattr(final_game.board(), 'is_full') else True


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to create a win for X
    moves = [
        (7, 5), (6, 5),
        (7, 6), (6, 6),
        (7, 7), (6, 7),
        (7, 8), (6, 8),
        (7, 9),  # X wins here
    ]
    
    # Execute moves until game ends
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is over and status is X_WON
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state is unchanged
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Should still be O's turn before game started


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately for invalid moves."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test move on occupied cell
    game.move(0, 0)  # First move OK
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite
    
    # Test out-of-bounds again
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # The sequence to achieve a horizontal win for X on the 9th move
    moves = [
        (7, 5), (6, 5),  # X, O
        (7, 6), (6, 6),  # X, O
        (7, 7), (6, 7),  # X, O
        (7, 8), (6, 8),  # X, O
        (7, 9),          # X wins
    ]
    
    # Execute moves one by one
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that game is still in progress except on the 9th move
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS
        else:
            # The 9th move should result in X winning
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Verify final board state
    board = game.board()
    # Check positions of X's stones in the winning line
    for col in range(5, 10):
        assert board[7][col] == Player.X
    # Check positions of O's stones
    for col in range(5, 9):
        assert board[6][col] == Player.O


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame()
    
    # Make some moves to put game in non-initial state
    original_game.move(0, 0)
    original_game.move(1, 1)
    
    # Verify game is in progress with moves recorded
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 2
    assert original_game.current_player() == Player.O  # Since X went first
    
    # Reset the game
    original_game.reset()
    
    # Verify reset brings back initial state
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X  # First player restored
    assert original_game.winner() is None
    # Verify board is empty
    board = original_game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify we can continue playing after reset
    original_game.move(5, 5)
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 1