"""Automated tests for the Caro game main entrypoint and core functionality.

This module verifies the runtime wiring, canonical win behavior,
validation precedence, reset functionality, and error handling
of the Caro game implementation through pytest.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final game state is a win for X
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly nine moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][2] == Player.X  # The winning move
    assert board_state[7][3] == Player.X
    assert board_state[7][4] == Player.X
    assert board_state[7][5] == Player.X
    assert board_state[7][6] == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends in a win
    moves = [
        (7, 6),  # X first
        (7, 7),  # O second
        (7, 5),  # X third
        (7, 8),  # O fourth
        (7, 4),  # X fifth
        (7, 9),  # O sixth
        (7, 3),  # X seventh
        (7, 10), # O eighth
        (7, 2),  # X ninth - creates horizontal win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is now over
    assert game.status() != Status.IN_PROGRESS
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # History should be unchanged
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves to get into IN_PROGRESS state
    game.move(7, 6)
    game.move(7, 7)
    
    # Try to play out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to play on occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)
    
    # Verify the game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # Execute moves one by one, checking for win conditions
    moves = [
        (7, 6),  # X first - no win
        (7, 7),  # O second - no win
        (7, 5),  # X third - no win
        (7, 8),  # O fourth - no win
        (7, 4),  # X fifth - no win
        (7, 9),  # O sixth - no win
        (7, 3),  # X seventh - no win
        (7, 10), # O eighth - no win
        (7, 2),  # X ninth - creates horizontal win
    ]
    
    # Check intermediate states
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Play first four moves
    for i in range(4):
        game.move(moves[i][0], moves[i][1])
        # Should remain in progress
        assert game.status() == Status.IN_PROGRESS
        # History should grow
        assert len(game.history()) == i + 1
        
    # Play fifth to seventh moves
    for i in range(4, 7):
        game.move(moves[i][0], moves[i][1])
        # Should remain in progress
        assert game.status() == Status.IN_PROGRESS
        # History should grow
        assert len(game.history()) == i + 1
        
    # Play eighth move
    game.move(moves[7][0], moves[7][1])
    # Should remain in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    
    # Play ninth move, should result in a win
    game.move(moves[8][0], moves[8][1])
    # Should be won by X
    assert game.status() == Status.X_WON
    # History should be full
    assert len(game.history()) == 9
    # Winner should be X
    assert game.winner() == Player.X
    
    # The winning move should be in history
    assert game.history()[-1].row == 7
    assert game.history()[-1].col == 2
    assert game.history()[-1].player == Player.X
    

def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a game that has played some moves
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (7, 6),  # X first
        (7, 7),  # O second
        (7, 5),  # X third
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game state reflects these moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Since X started and made first two moves
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify the reset state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Back to first player
    assert game.winner() is None
    assert game.board() == [[None]*15 for _ in range(15)]  # All cells should be None