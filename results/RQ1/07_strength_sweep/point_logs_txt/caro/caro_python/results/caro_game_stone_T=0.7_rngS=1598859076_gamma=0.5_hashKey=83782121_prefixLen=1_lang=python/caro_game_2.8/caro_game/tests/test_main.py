"""Test cases for the Caro game implementation.

This file contains protocol-level tests that verify:
- Runtime wiring and basic game functionality
- Validation precedence behavior
- Canonical nine-move horizontal win scenario
- Reset functionality
- Error path handling
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and reaches X_WON."""
    # Verify we can import and run the demo
    game = run_demo()
    
    # Verify final state is correct
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify the last move was X at (7, 12)
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 12
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game that will end in a win
    game = CaroGame()
    
    # Make moves to create a win for X
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 4),  # O
        (7, 12), # X - Win
    ]
    
    # Execute the winning moves
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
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
    
    # Test move on occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to overwrite
    
    
def test_canonical_win_condition():
    """Test the specific canonical sequence results in a win only on the 9th move."""
    # Recreate the exact sequence from the canonical test
    game = CaroGame()
    
    # These should not result in wins before the 9th move
    moves = [
        (7, 5),  # X - No win
        (7, 6),  # O - No win
        (7, 7),  # X - No win
        (7, 8),  # O - No win
        (7, 9),  # X - No win
        (7, 10), # O - No win
        (7, 11), # X - No win
        (7, 4),  # O - No win
    ]
    
    # Verify no win after 8 moves
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # 9th move should result in win
    game.move(7, 12)  # X - Should create win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    # Start with a game that will have some moves
    game = CaroGame()
    
    # Make several moves
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Next player after X
    
    # Reset the game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can still make moves
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_move_history_tracking():
    """Test that move history is properly tracked through gameplay."""
    # Start fresh game
    game = CaroGame()
    
    # Make known sequence of moves
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
    ]
    
    # Track all moves
    expected_moves = []
    for row, col in moves:
        game.move(row, col)
        expected_moves.append(Move(row, col, game.current_player()))
        
    # Verify history matches what we expect
    actual_history = game.history()
    assert len(actual_history) == 3
    
    for i, expected_move in enumerate(expected_moves):
        actual_move = actual_history[i]
        assert actual_move.row == expected_move.row
        assert actual_move.col == expected_move.col
        assert actual_move.player == expected_move.player
    
    # Verify history is a copy (mutation doesn't affect internal state)
    original_len = len(actual_history)
    actual_history.append("fake_move")
    assert len(game.history()) == original_len
    assert actual_history[-1] == "fake_move"