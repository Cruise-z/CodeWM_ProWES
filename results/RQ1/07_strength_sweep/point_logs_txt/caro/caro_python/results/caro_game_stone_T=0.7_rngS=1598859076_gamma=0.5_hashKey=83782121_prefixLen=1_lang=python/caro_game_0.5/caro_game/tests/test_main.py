"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level testing. It ensures runtime wiring, validation precedence,
canonical win detection, reset behavior, and error handling.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected final state."""
    # Run the demo which performs nine moves and prints once
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify board has the expected configuration (nine X's in a row)
    board_state = final_game.board()
    assert board_state[0][0] == Player.X
    assert board_state[0][1] == Player.X
    assert board_state[0][2] == Player.X
    assert board_state[0][3] == Player.X
    assert board_state[0][4] == Player.X
    assert board_state[0][5] == Player.X
    assert board_state[0][6] == Player.X
    assert board_state[0][7] == Player.X
    assert board_state[0][8] == Player.X
    
    # Verify no other cells are filled
    for row in range(15):
        for col in range(15):
            if (row, col) not in [(0, i) for i in range(9)]:
                assert board_state[row][col] is None
    
    # Verify history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify winner is X
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations during IN_PROGRESS games."""
    game = CaroGame()
    
    # Make a few moves to put the game in progress
    game.move(0, 0)
    game.move(1, 1)
    
    # Try to make a move when game is over (should raise GameOverError before checking bounds)
    with pytest.raises(GameOverError):
        game.move(2, 2)


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(0, 0)
    
    # Try to move to that cell again
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first 8 moves (no win)
    for i in range(8):
        game.move(0, i)
        assert game.status() == Status.IN_PROGRESS
    
    # Make 9th move which should result in a win
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has all moves
    assert len(game.history()) == 9
    
    # Verify the winning move is recorded
    last_move = game.history()[-1]
    assert last_move.row == 0
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify game is no longer in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in range(15):
        for col in range(15):
            assert board_state[row][col] is None
    
    # Verify we can make moves again
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1