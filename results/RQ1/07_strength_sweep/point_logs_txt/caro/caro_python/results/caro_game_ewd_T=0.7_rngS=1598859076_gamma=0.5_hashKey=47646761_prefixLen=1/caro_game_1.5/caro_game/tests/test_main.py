"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][3] == Player.X
    assert board_state[7][11] == Player.X


def test_validation_precedence():
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 3)
    
    # Try to make another move while game is in progress - should work
    game.move(7, 4)
    
    # Win the game
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)  # This should cause X to win
    
    # Now try to make a move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)
    
    # Make sure game state didn't change
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised correctly for various invalid conditions."""
    game = CaroGame()
    
    # Try to make a move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Make a valid move
    game.move(7, 3)
    
    # Try to make a move on an occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    moves = [
        (7, 3),  # X plays at (7, 3)
        (7, 4),  # O plays at (7, 4)
        (7, 5),  # X plays at (7, 5)
        (7, 6),  # O plays at (7, 6)
        (7, 7),  # X plays at (7, 7)
        (7, 8),  # O plays at (7, 8)
        (7, 9),  # X plays at (7, 9)
        (7, 10), # O plays at (7, 10)
        (7, 11), # X plays at (7, 11) - completes 5-in-a-row horizontally
    ]
    
    # Play the first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last move
        game.move(row, col)
        # Verify no win yet
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # Verify the number of moves
        assert len(game.history()) == i + 1
    
    # Play the 9th move that causes a win
    game.move(7, 11)
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the board state reflects the win
    board = game.board()
    expected_positions = [(7, 3), (7, 5), (7, 7), (7, 9), (7, 11)]
    for row, col in expected_positions:
        assert board[row][col] == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    
    # Verify game isn't in initial state anymore
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset works correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(7, 3)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1