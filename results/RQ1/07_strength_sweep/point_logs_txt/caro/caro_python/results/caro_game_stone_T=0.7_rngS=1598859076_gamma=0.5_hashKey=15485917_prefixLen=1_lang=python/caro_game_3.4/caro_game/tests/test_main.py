"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O
    assert len(final_game.history()) == 9
    # Check final board state shows the winning move
    board = final_game.board()
    assert board[7][2] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    # Play until game ends
    moves = [
        (7, 6),
        (7, 7),
        (7, 5),
        (7, 8),
        (7, 4),
        (7, 9),
        (7, 3),
        (7, 10),
        (7, 2),
    ]
    for row, col in moves:
        game.move(row, col)
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Try to make a move that would otherwise be invalid but game is over
    with pytest.raises(GameOverError):
        game.move(15, 15)  # Out of bounds


def test_invalid_move_errors_during_in_progress():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Play a valid move
    game.move(7, 7)
    assert game.current_player() == Player.O
    
    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    # Game state unchanged
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move sequence leading to X win on ninth move."""
    game = CaroGame()
    
    # Play first 8 moves
    moves = [
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 5),  # Player X
        (7, 8),  # Player O
        (7, 4),  # Player X
        (7, 9),  # Player O
        (7, 3),  # Player X
        (7, 10), # Player O
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Check that game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        # Check current player alternates correctly
        if i % 2 == 0:
            assert game.current_player() == Player.O
        else:
            assert game.current_player() == Player.X
    
    # Now make the winning move
    game.move(7, 2)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = CaroGame()
    
    # Play a few moves
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 5)
    game.move(7, 8)
    assert len(game.history()) == 4
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # Check everything is reset properly
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert game._board.size == 15  # Default size
    # Check board is completely empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None