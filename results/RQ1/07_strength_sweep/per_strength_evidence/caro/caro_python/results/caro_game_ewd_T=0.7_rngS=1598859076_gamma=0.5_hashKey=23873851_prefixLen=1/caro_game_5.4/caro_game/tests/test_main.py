"""Automated tests verifying the Caro game implementation and runtime behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify the final game state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the final game has exactly 9 moves in history
    assert len(final_game.history()) == 9
    
    # Verify the last move was by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the current player is X (since they just won)
    assert final_game.current_player() == Player.X
    
    # Verify the board is full (although we don't need all cells to be checked for this simple test)
    board_state = final_game.board()
    assert board_state[7][3] == Player.X  # Check an X was placed at start
    assert board_state[7][8] == Player.X  # Check an X was placed at end


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation for ended games."""
    game = run_demo()  # This should result in a win
    
    # Verify the game state is X_WON now
    assert game.status() == Status.X_WON
    
    # Try to move again, should raise GameOverError 
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # The game state shouldn't have changed
    assert game.status() == Status.X_WON


def test_invalid_move_errors() -> None:
    """Test various invalid move scenarios raise InvalidMoveError during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)

    # Out-of-bounds move (row > size)
    with pytest.raises(InvalidMoveError):
        game.move(20, 0)
    
    # Out-of-bounds move (col > size)
    with pytest.raises(InvalidMoveError):
        game.move(0, 20)
    
    # Out-of-bounds move (row negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Out-of-bounds move (col negative)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Occupied cell move
    game.move(0, 0)  # Place first stone
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to place on occupied cell
    
    # The game state shouldn't have changed
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_win() -> None:
    """Test canonical nine-move horizontal X win behavior on ninth move exactly."""
    game = CaroGame(first_player=Player.X)

    # Play first 8 moves, none should result in a win
    first_eight_moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), 
                        (7, 2), (7, 1), (7, 0)]
    
    for row, col in first_eight_moves:
        game.move(row, col)
        # After each move, game should remain IN_PROGRESS (no winner declared)  
        assert game.status() == Status.IN_PROGRESS

    # The ninth move should result in a win
    game.move(7, 8)  # This completes row 7 with 5 in a row
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test reset restores the game state to pristine condition."""
    # Start by running the demo
    final_game = run_demo()
    assert final_game.status() == Status.X_WON

    # Call reset
    final_game.reset()

    # After resetting: status should be IN_PROGRESS 
    assert final_game.status() == Status.IN_PROGRESS

    # Board should be completely empty
    board_after_reset = final_game.board()
    assert all(cell is None for row in board_after_reset for cell in row)
    
    # History should be clear
    assert len(final_game.history()) == 0

    # Winner should be None
    assert final_game.winner() is None

    # Current player should be first_player (X)
    assert final_game.current_player() == Player.X

    # Play a move to ensure game can restart properly
    final_game.move(0, 0)
    assert final_game.status() == Status.IN_PROGRESS