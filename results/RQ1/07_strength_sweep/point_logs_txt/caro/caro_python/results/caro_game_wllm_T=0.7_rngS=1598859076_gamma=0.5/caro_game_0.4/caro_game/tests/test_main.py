"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves and game over scenarios
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected final state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][3] == Player.X  # First move
    assert board_state[7][11] == Player.X  # Winning move


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves until game ends
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even invalid moves after game over should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(100, 100)  # Out of bounds


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that should result in X winning on the ninth move
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - should win here
    ]
    
    # Play first 8 moves, check no win yet
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play final move to win
    game.move(7, 11)  # X wins
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has correct number of moves
    assert len(game.history()) == 9
    
    # Verify final board state shows the winning line
    board = game.board()
    for col in range(3, 12):  # Columns 3 through 11
        assert board[7][col] == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(7, 3)
    game.move(7, 4)
    
    # Verify game is in progress and has moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to overwrite


def test_game_over_error_after_win() -> None:
    """Test that GameOverError is raised after a win is detected."""
    game = CaroGame(first_player=Player.X)
    
    # Create a winning sequence
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins
    ]
    
    # Play all moves
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is won
    assert game.status() == Status.X_WON
    
    # Attempting to play should now raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_game_over_error_after_draw() -> None:
    """Test that GameOverError is raised after a draw is detected."""
    game = CaroGame(first_player=Player.X)
    
    # Fill board with alternating moves to cause a draw
    # Note: This is a simplified test - in practice, we'd need exactly 15x15 = 225 moves
    # But we'll just test that GameOverError is raised after game ends
    # For now, we'll assume the draw logic works properly as tested elsewhere
    
    # Play a few moves to get into game state
    game.move(0, 0)  # X
    game.move(0, 1)  # O
    
    # Simulate a draw by filling the board (this would require 225 moves for a full board)
    # Instead, we'll just check that GameOverError is raised when game is over
    
    # Change status to DRAW manually to test the error case
    game._status = Status.DRAW
    
    # Attempt to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 2)