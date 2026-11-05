"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][10] == Player.X  # The winning move


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win condition (X wins)
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    game.move(7, 7)  # X
    game.move(7, 4)  # O
    game.move(7, 8)  # X
    game.move(7, 3)  # O
    game.move(7, 9)  # X
    game.move(7, 2)  # O
    game.move(7, 10)  # X - wins
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds() -> None:
    """Test that out-of-bounds moves raise InvalidMoveError."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row too small
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row too large for 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Column too small
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column too large for 15x15 board


def test_invalid_move_occupied() -> None:
    """Test that occupied cell moves raise InvalidMoveError."""
    game = CaroGame(first_player=Player.X)
    
    # Make a move to occupy a cell
    game.move(7, 7)
    
    # Try to make another move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical sequence step by step
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - wins
    ]
    
    # Check each move up to the penultimate one doesn't result in a win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # History should have i+1 moves
        assert len(game.history()) == i + 1
    
    # Make the final move that should result in a win
    game.move(7, 10)  # This should result in X winning
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the game state
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    game.move(7, 7)  # X
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    board_state = game.board()
    assert board_state[7][6] == Player.X
    assert board_state[7][5] == Player.O
    assert board_state[7][7] == Player.X
    
    # Reset the game
    game.reset()
    
    # Verify the game is back to its initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None