"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify current player is still Player.X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (7, 8), (7, 9), (7, 10), (7, 11)  # X wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if move is valid, GameOverError should still be raised
    with pytest.raises(GameOverError):
        game.move(0, 1)
    
    # After reset, moves should be accepted again
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    game.move(0, 0)  # Should succeed
    assert game.status() == Status.IN_PROGRESS


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(0, 0)  # First move should succeed
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Second move to same cell should fail
    
    # Game state should remain unchanged after failed moves
    assert game.board()[0][0] == Player.X
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Track the state after each move
    moves = [
        (7, 3),  # X first
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - This move completes a horizontal line of 5 X stones
    ]
    
    # Make the first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Winner should still be None
        assert game.winner() is None
        # History should have i+1 moves
        assert len(game.history()) == i + 1
    
    # Make the 9th move that causes X to win
    game.move(7, 11)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # History should have 9 moves now
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset properly restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    moves = [(0, 0), (0, 1), (1, 0), (1, 1)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state after moves
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 4
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Try making a move after reset
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.board()[0][0] == Player.X