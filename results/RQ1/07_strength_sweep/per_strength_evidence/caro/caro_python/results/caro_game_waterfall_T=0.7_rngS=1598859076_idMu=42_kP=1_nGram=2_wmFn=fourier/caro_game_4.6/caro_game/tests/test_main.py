"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Verify runtime wiring and basic demo execution."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Verify validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # Make moves to win
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    game.move(7, 7)  # X
    game.move(7, 4)  # O
    game.move(7, 8)  # X
    game.move(7, 3)  # O
    game.move(7, 9)  # X
    game.move(7, 2)  # O
    game.move(7, 10)  # X - Win
    
    # Now try to make another move after game end
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify state unchanged  
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Verify InvalidMoveError for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds move on empty board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Make valid first move 
    game.move(7, 7)  # X
    
    # Now try to place on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify game state unchanged after failed moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify canonical nine-move sequence results in horizontal win on ninth move."""
    game = CaroGame(first_player=Player.X)
    moves = (
        (7, 6),  # X first
        (7, 5),  # O second
        (7, 7),  # X third
        (7, 4),  # O fourth
        (7, 8),  # X fifth
        (7, 3),  # O sixth
        (7, 9),  # X seventh
        (7, 2),  # O eighth
        (7, 10),  # X ninth - win
    )
    
    # Play first eight moves
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        if i < 7:
            # Expect IN_PROGRESS until last move
            assert game.status() == Status.IN_PROGRESS
    
    # Make final move that should cause X to win
    game.move(*moves[8])
    
    # Check final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Check the history
    expected_history = [Move(row, col, Player.X if i % 2 == 0 else Player.O) for i, (row, col) in enumerate(moves)]
    actual_history = game.history()
    
    # Compare each Move in history
    for i, (expected_move, actual_move) in enumerate(zip(expected_history, actual_history)):
        assert actual_move.row == expected_move.row
        assert actual_move.col == expected_move.col  
        assert actual_move.player == expected_move.player


def test_reset_behavior() -> None:
    """Verify reset cleans state and restores initial conditions."""
    original_first_player = Player.O
    game = CaroGame(size=15, first_player=original_first_player)
    
    # Make several moves to establish non-initial state
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    
    # Check pre-reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 2
    assert game.winner() is None
    assert game._first_player == original_first_player
    
    # Reset game
    game.reset()
    
    # Check post-reset state matches initial conditions  
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == original_first_player
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game._first_player == original_first_player
    
    # Check board is truly empty  
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None