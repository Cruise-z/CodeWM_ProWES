"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = game.board()
    expected_board = [[None] * 15 for _ in range(15)]
    # Place all the moves that led to the win
    for i in range(9):
        row, col = 7, i
        if i % 2 == 0:  # X moves at even indices
            expected_board[row][col] = Player.X
        else:  # O moves at odd indices
            expected_board[row][col] = Player.O
    
    # The ninth move at (7,8) should have made X win
    expected_board[7][8] = Player.X
    assert board_state == expected_board


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations when game is over."""
    game = run_demo()
    
    # Game should be in X_WON state now
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is correctly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first 8 moves, no wins should occur
    canonical_moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        # Check that the game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move, which should result in X winning
    game.move(7, 8)
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to its initial state."""
    # Start with a fresh game
    original_game = CaroGame()
    
    # Play the canonical sequence
    game = CaroGame()
    canonical_moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
    
    # Game should be in X_WON state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # After reset, should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == original_game.board()
    
    # Verify that the reset board is completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None