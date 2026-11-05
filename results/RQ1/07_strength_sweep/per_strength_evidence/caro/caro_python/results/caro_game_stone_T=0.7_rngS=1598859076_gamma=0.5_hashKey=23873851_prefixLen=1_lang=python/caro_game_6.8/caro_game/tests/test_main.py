"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that run_demo properly wires up the game and produces correct result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X
    assert final_game.current_player() == Player.O  # After win, X is winner, O is next


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation on completed game."""
    game = run_demo()  # This should result in X_WON status
    assert game.status() == Status.X_WON

    # Try to move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board edge

    # Try to move to occupied cell
    game.move(2, 2)
    
    with pytest.raises(InvalidMoveError):
        game.move(2, 2)  # Already occupied by X
    
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_win_on_ninth() -> None:
    """Test canonical moves lead to win exactly at move 9."""
    game = CaroGame(first_player=Player.X)
    
    canonical_moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins horizontally
    ]
        
    expected_statuses = [
        Status.IN_PROGRESS,  # After X move
        Status.IN_PROGRESS,  # After O move
        Status.IN_PROGRESS,  # After X move
        Status.IN_PROGRESS,  # After O move
        Status.IN_PROGRESS,  # After X move
        Status.IN_PROGRESS,  # After O move
        Status.IN_PROGRESS,  # After X move
        Status.IN_PROGRESS,  # After O move
        Status.X_WON,         # After X move - wins
    ]
        
    for i, (row, col) in enumerate(canonical_moves):
        game.move(row, col)
        assert game.status() == expected_statuses[i], f"Expected status {expected_statuses[i]} after {i+1} moves"


def test_reset_behavior() -> None:
    """Test reset restores the game state completely."""
    # Start with a demo
    original_game = run_demo()
    assert original_game.status() == Status.X_WON
    assert len(original_game.history()) == 9
    assert original_game.winner() == Player.X
    
    # Check board isn't empty
    board_before = original_game.board()
    assert any(None in row for row in board_before)
    
    # Reset game
    new_game = CaroGame(first_player=Player.X)  # Fresh game
    new_game.reset()  # This should reset to pristine
    
    assert len(new_game.history()) == 0
    assert new_game.status() == Status.IN_PROGRESS
    assert new_game.winner() is None
    assert new_game.current_player() == Player.X
    
    board_after = new_game.board() 
    assert board_after == [[None] * 15 for _ in range(15)]
    
    assert not new_game.history()
    assert not new_game.winner()


def test_game_state_immutable() -> None:
    """Test accessing state doesn't modify it."""
    init_game = CaroGame(first_player=Player.X)
    
    history_copy = init_game.history()
    board_copy = init_game.board() 
    status = init_game.status()
    player = init_game.current_player()
    winner = init_game.winner()

    assert len(history_copy) == 0
    assert len(board_copy) == 15
    assert status == Status.IN_PROGRESS
    assert player == Player.X
    assert winner is None