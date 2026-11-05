"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board shows the final configuration
    board = final_game.board()
    assert board[7][6] == Player.X
    assert board[7][7] == Player.X
    assert board[7][8] == Player.X
    assert board[7][9] == Player.X
    assert board[7][10] == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a winning position for X
    moves = [(7, 6), (6, 6), (7, 7), (6, 7), (7, 8), (6, 8), (7, 9), (6, 9)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in progress, not over
    assert game.status() == Status.IN_PROGRESS
    
    # Make the winning move
    game.move(7, 10)  # This should result in X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify that the board and history are unchanged after GameOverError
    board = game.board()
    assert board[7][10] == Player.X  # Last winning move is still there
    assert len(game.history()) == 9  # History should have 9 moves


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied positions during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(7, 7)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to place on occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    # Play first 8 moves - should not result in win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the 9th move - should result in win for X
    game.move(7, 10)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves to change game state
    moves = [(7, 6), (6, 6), (7, 7), (6, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset restores initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify we can make a new move after reset
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1