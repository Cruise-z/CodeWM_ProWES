"""Tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the move history is correct
    expected_history = [
        Move(7, 0, Player.X),
        Move(6, 0, Player.O),
        Move(7, 1, Player.X),
        Move(6, 1, Player.O),
        Move(7, 2, Player.X),
        Move(6, 2, Player.O),
        Move(7, 3, Player.X),
        Move(6, 3, Player.O),
        Move(7, 4, Player.X),
    ]
    assert final_game.history() == expected_history
    
    # Verify the board reflects the final move
    board_snapshot = final_game.board()
    assert board_snapshot[7][0] == Player.X
    assert board_snapshot[7][1] == Player.X
    assert board_snapshot[7][2] == Player.X
    assert board_snapshot[7][3] == Player.X
    assert board_snapshot[7][4] == Player.X
    assert board_snapshot[6][0] == Player.O
    assert board_snapshot[6][1] == Player.O
    assert board_snapshot[6][2] == Player.O
    assert board_snapshot[6][3] == Player.O


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation on finished game."""
    game = run_demo()  # This should result in X_WON
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to play out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Play a valid move to establish board state
    game.move(0, 0)
    
    # Try to play on occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_win() -> None:
    """Test canonical nine-move horizontal X win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of nine moves that leads to a win
    canonical_moves = [
        (7, 0),  # X move 1
        (6, 0),  # O move 1
        (7, 1),  # X move 2
        (6, 1),  # O move 2
        (7, 2),  # X move 3
        (6, 2),  # O move 3
        (7, 3),  # X move 4
        (6, 3),  # O move 4
        (7, 4),  # X move 5 - should result in X win
    ]
    
    # Play first 8 moves - no win expected
    for i, (row, col) in enumerate(canonical_moves[:-1]):  # Exclude the last move
        game.move(row, col)
        # Check game is still in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # Check current player alternates correctly
        if i % 2 == 0:  # Even moves are by X
            assert game.current_player() == Player.O
        else:  # Odd moves are by O
            assert game.current_player() == Player.X
    
    # Play 9th move - should result in X win
    row, col = canonical_moves[-1]
    game.move(row, col)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores the game state properly."""
    # Start with a game that is in progress
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(0, 0)
    game.move(1, 0)
    
    # Verify we're in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset should clear everything
    game.reset()
    
    # After reset, game state should match initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [[None] * 15 for _ in range(15)]
    
    # Play again after reset
    game.move(2, 2)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS