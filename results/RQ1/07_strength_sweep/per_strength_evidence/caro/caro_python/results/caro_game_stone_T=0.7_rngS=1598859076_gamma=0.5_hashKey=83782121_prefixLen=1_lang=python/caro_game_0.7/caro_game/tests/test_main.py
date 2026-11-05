"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level testing. It ensures runtime wiring, validation precedence,
canonical win detection, reset behavior, and error handling.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected final state."""
    # Run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board has the correct pattern
    board_state = final_game.board()
    # Check that positions (0,0) through (0,8) are all X
    for col in range(9):
        assert board_state[0][col] == Player.X
    # Check that other positions are empty
    for row in range(15):
        for col in range(15):
            if row != 0 or col not in range(9):
                assert board_state[row][col] is None


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play until win
    game = CaroGame(first_player=Player.X)
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2), 
             (1, 2), (0, 3), (1, 3), (0, 4)]
    
    # Play until X wins
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Verify the game state hasn't changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specific canonical nine-move horizontal win sequence."""
    # Create a game
    game = CaroGame(first_player=Player.X)
    
    # Play the sequence step by step
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4), 
             (0, 5), (0, 6), (0, 7), (0, 8)]
    
    # Make first 8 moves - no win expected
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make 9th move - should result in win for X
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the board state reflects the win
    board_state = game.board()
    for col in range(9):
        assert board_state[0][col] == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Create and play a game
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    moves = [(0, 0), (1, 1), (2, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify reset behavior
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should be first player
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None