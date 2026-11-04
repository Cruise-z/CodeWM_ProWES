"""Automated tests for the Caro game implementation.

Verifies core behaviors including runtime wiring, validation precedence,
canonical nine-move horizontal win, and reset behavior.
"""

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has exactly 9 moves in history
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 4
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][0] == Player.X
    assert board_state[7][1] == Player.X
    assert board_state[7][2] == Player.X
    assert board_state[7][3] == Player.X
    assert board_state[7][4] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state for X
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    game.move(6, 1)
    game.move(7, 2)
    game.move(6, 2)
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)  # This should result in X winning
    
    # Verify the game is now won by X
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
    
    # Verify the game state did not change after the GameOverError
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to move to occupied cell - should raise InvalidMoveError
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell
    
    # Verify the move didn't change the game state
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_win():
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Execute moves 1-8 (no win yet)
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify no win after 8 moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    
    # Play 9th move (X wins)
    game.move(7, 4)
    
    # Verify X wins on the 9th move
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    
    # Verify the win pattern
    history = game.history()
    for i in range(5):  # Check positions 0-4 for player X
        assert history[i].player == Player.X
        assert history[i].row == 7
        assert history[i].col == i
    assert history[8].player == Player.X
    assert history[8].row == 7
    assert history[8].col == 4


def test_reset_behavior():
    """Test that reset restores the game to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to establish non-empty state
    game.move(7, 0)
    game.move(6, 0)
    
    # Verify state before reset
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None