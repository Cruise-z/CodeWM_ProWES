"""Automated tests for the Caro game implementation.

Verifies runtime wiring, canonical nine-move horizontal win,
validation precedence, reset behavior, and error paths.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected final state."""
    final_game = run_demo()
    
    # Verify the game has ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][0] == Player.X
    assert board_state[7][1] == Player.X
    assert board_state[7][2] == Player.X
    assert board_state[7][3] == Player.X
    assert board_state[7][4] == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    game.move(6, 1)
    game.move(7, 2)
    game.move(6, 2)
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)  # This move should result in X win
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to make an occupied move - should raise InvalidMoveError
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move horizontal win sequence works correctly."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that should lead to a win on the 9th move
    moves = [
        (7, 0), (6, 0), (7, 1), (6, 1), (7, 2), 
        (6, 2), (7, 3), (6, 3), (7, 4)
    ]
    
    # After 8 moves, game should still be in progress
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # After 9th move, game should be won
    game.move(*moves[-1])  # Last move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    

def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [(7, 0), (6, 0), (7, 1)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    assert game.current_player() == Player.O  # Should be O's turn
    
    # Reset the game
    game.reset()
    
    # Verify game state after reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should be X's turn again
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]  # Empty board