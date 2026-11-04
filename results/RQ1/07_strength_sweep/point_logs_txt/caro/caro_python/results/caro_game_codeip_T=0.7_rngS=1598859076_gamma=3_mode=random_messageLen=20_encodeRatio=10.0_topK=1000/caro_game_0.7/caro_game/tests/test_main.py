"""Automated tests for the Caro game main module and core functionality."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the demo and capture the final game state
    final_game = run_demo()
    
    # Verify the game is in the expected final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    # The demo should have executed exactly 9 moves
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves until game ends (win by X)
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is won by X
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the move is in bounds and empty, it should still fail
    # because the game is over
    game2 = CaroGame(first_player=Player.X)
    # Let O win instead
    o_moves = [(0, 0), (1, 0), (2, 0), (3, 0), (4, 0)]
    for row, col in o_moves:
        game2.move(row, col)
    # Now X makes a move
    game2.move(0, 1)
    # Now O makes a move to win
    game2.move(0, 2)
    # Now X makes a move
    game2.move(0, 3)
    # Now O makes a move to win
    game2.move(0, 4)  # O wins
    # Try to make another move after game is over
    with pytest.raises(GameOverError):
        game2.move(0, 5)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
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
    
    # Test occupied cell moves
    game.move(0, 0)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to move to the same cell again
    game.move(0, 1)  # Valid second move
    with pytest.raises(InvalidMoveError):
        game.move(0, 1)  # Trying to move to the same cell again


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move horizontal win sequence works correctly."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that leads to a horizontal win
    moves = [
        (7, 0),  # X places at (7, 0)
        (7, 1),  # O places at (7, 1)
        (7, 2),  # X places at (7, 2)
        (7, 3),  # O places at (7, 3)
        (7, 4),  # X places at (7, 4)
        (7, 5),  # O places at (7, 5)
        (7, 6),  # X places at (7, 6)
        (7, 7),  # O places at (7, 7)
        (7, 8),  # X places at (7, 8) - This should create a horizontal win for X
    ]
    
    # Make all moves except the last one
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        # After each move, game should be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        
    # Make the final move that should cause X to win
    row, col = moves[8]
    game.move(row, col)
    
    # Verify the game is won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify that the history reflects all 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Perform some moves
    game.move(0, 0)
    game.move(0, 1)
    game.move(0, 2)
    
    # Verify that game has progressed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify that the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None