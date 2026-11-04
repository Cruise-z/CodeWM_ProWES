"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level testing. It ensures runtime wiring, validation precedence,
canonical nine-move horizontal win, reset behavior, and error paths.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the demo
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play until win
    game = CaroGame(first_player=Player.X)
    
    # Play moves to create a horizontal win for X
    moves = [
        (7, 4), (8, 4),  # O plays below X
        (7, 5), (8, 5),  # O plays below X
        (7, 6), (8, 6),  # O plays below X
        (7, 7), (8, 7),  # O plays below X
        (7, 8),          # X wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now over
    assert game.status() != Status.IN_PROGRESS
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify state hasn't changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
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
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to play on occupied cell
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be O's turn
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence creates a horizontal win on the ninth move."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # These moves should not result in a win until the ninth
    moves = [
        (7, 4),  # X
        (8, 4),  # O
        (7, 5),  # X
        (8, 5),  # O
        (7, 6),  # X
        (8, 6),  # O
        (7, 7),  # X
        (8, 7),  # O
    ]
    
    # Play first 8 moves
    for row, col in moves:
        game.move(row, col)
        
        # Check that game is still in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move that should create a win for X
    game.move(7, 8)  # X wins horizontally
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the winning move
    winning_move = game.history()[-1]
    assert winning_move.player == Player.X
    assert winning_move.row == 7
    assert winning_move.col == 8


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Create game and play some moves
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (0, 0), (1, 1),
        (2, 2), (3, 3),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress with history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    assert game.current_player() == Player.O  # O's turn after 4 moves
    
    # Reset the game
    game.reset()
    
    # Verify reset conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should be X again
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1