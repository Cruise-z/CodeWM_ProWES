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
    
    # Verify the board reflects the canonical moves
    board_state = final_game.board()
    assert board_state[7][6] == Player.X  # First X stone
    assert board_state[7][7] == Player.X  # Second X stone
    assert board_state[7][8] == Player.X  # Third X stone
    assert board_state[7][9] == Player.X  # Fourth X stone
    assert board_state[7][10] == Player.X  # Fifth X stone (winning move)
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win condition
    game.move(7, 6)  # X
    game.move(6, 6)  # O
    game.move(7, 7)  # X
    game.move(6, 7)  # O
    game.move(7, 8)  # X
    game.move(6, 8)  # O
    game.move(7, 9)  # X
    game.move(6, 9)  # O
    game.move(7, 10)  # X (this move wins)
    
    # Verify game is now won by X
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test move on occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify the state remains unchanged
    assert game.board()[7][7] == Player.X
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical sequence step by step
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    # After first 8 moves, no one should have won
    for i, (row, col) in enumerate(moves[:-1]):  # Don't include last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # After the ninth move, X should win
    game.move(7, 10)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the game state
    game.move(7, 7)
    game.move(6, 6)
    game.move(7, 8)
    
    # Verify the game has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify the reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify the board is completely empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None