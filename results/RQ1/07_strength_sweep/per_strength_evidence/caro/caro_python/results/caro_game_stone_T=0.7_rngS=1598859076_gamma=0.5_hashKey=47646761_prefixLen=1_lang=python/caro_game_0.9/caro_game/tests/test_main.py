"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the board reflects the final state
    board = game.board()
    assert board[7][10] == Player.X  # The last move should be placed
    assert board[7][6] == Player.X   # The first move should be placed
    assert board[7][5] == Player.O   # The second move should be placed


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make some valid moves to get into a playing state
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    
    # Attempting to move when game is already over should raise GameOverError
    # This test validates that GameOverError is raised before any other validation
    with pytest.raises(GameOverError):
        game.move(7, 4)  # This should fail because game is already won


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds (15 is not valid for 15x15 board)
    
    # Test move on occupied cell
    game.move(7, 6)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Invalid: cell already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Sequence from the demo
    moves = [
        (7, 6),  # X first
        (7, 5),  # O second
        (7, 7),  # X third
        (7, 4),  # O fourth
        (7, 8),  # X fifth
        (7, 3),  # O sixth
        (7, 9),  # X seventh
        (7, 2),  # O eighth
        (7, 10), # X ninth - creates 5-in-a-row horizontally
    ]
    
    # Make first 8 moves - no win should occur
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make 9th move - should result in X win
    game.move(*moves[-1])  # Last move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame()
    
    # Make several moves to change the state
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    game.move(7, 7)  # X
    
    # Verify game state is changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset restores initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None


def test_game_over_error_raised_on_move_after_win() -> None:
    """Test that GameOverError is raised when trying to make a move after game has ended."""
    game = CaroGame()
    
    # Make moves to create a win
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - creates 5-in-a-row horizontally
    ]
    
    # Execute all moves
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is won
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)