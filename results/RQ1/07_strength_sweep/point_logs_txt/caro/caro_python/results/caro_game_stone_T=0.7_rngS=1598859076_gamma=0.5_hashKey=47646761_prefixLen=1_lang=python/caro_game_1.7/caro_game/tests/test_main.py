"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the board is not empty (since we made moves)
    board_state = game.board()
    assert any(cell is not None for row in board_state for cell in row)


def test_validation_precedence():
    """Test validation precedence: GameOverError before any other checks."""
    game = CaroGame()
    
    # Make moves to reach a winning state
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 2)  # X
    game.move(7, 9)  # O
    game.move(7, 1)  # X - wins
    
    # After game ends, attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should be unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Attempt to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row too small
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Column too small
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row too large for 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column too large for 15x15 board
    
    # Game state should be unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 5)  # X
    
    # Try to occupy the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Should fail - already occupied
    
    # Game state should be unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1  # Only the first move recorded
    assert game.current_player() == Player.O  # O's turn


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that results in X win on the 9th move
    moves = [
        (7, 5),  # X first
        (7, 6),  # O second
        (7, 4),  # X third
        (7, 7),  # O fourth
        (7, 3),  # X fifth
        (7, 8),  # O sixth
        (7, 2),  # X seventh
        (7, 9),  # O eighth
        (7, 1),  # X ninth - creates horizontal win
    ]
    
    # Play the first 8 moves
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # Verify game is still in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make the 9th move that creates the win
    game.move(7, 1)  # This should create a horizontal win for X
    
    # Verify game ended with X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify game resets correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Back to first player
    
    # Verify board is empty
    board_state = game.board()
    assert all(cell is None for row in board_state for cell in row)