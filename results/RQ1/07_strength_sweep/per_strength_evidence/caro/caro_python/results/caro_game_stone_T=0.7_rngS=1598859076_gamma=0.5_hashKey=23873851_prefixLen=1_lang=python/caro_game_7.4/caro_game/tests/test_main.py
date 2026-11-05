"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest
from typing import List
from . import Main
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_main_runs_demo_successfully() -> None:
    """Test that running the demo results in a game ending with X_WON."""
    final_game = Main.run_demo()
    assert final_game.status() == Status.X_WON


def test_main_returns_terminal_game_state() -> None:
    """Test that run_demo returns the final game state after exactly nine moves."""
    final_game = Main.run_demo()
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # O should be about to play


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation on completed game."""
    game = Main.run_demo()  # This finishes with X_WON
    assert game.status() == Status.X_WON

    # Try to move again - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Below row boundary
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond row boundary
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Below col boundary
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond col boundary


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test InvalidMoveError is raised for playing on occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Play first valid move
    game.move(7, 7)
    
    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical sequence correctly produces horizontal X win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence leading to horizontal X win
    expected_sequence: List[tuple[int, int]] = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - triggers win
    ]
    expected_history_length = 9
    expected_winner = Player.X
    expected_board_state = [
        [None]*15 for _ in range(15)
    ]
    expected_board_state[7][0] = Player.X
    expected_board_state[7][1] = Player.X
    expected_board_state[7][2] = Player.X
    expected_board_state[7][3] = Player.X
    expected_board_state[7][4] = Player.X
    expected_board_state[6][0] = Player.O
    expected_board_state[6][1] = Player.O
    expected_board_state[6][2] = Player.O
    expected_board_state[6][3] = Player.O

    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS

    # Execute moves
    for i, (row, col) in enumerate(expected_sequence):
        
        # Check game state before the move
        if i < expected_history_length - 1:  # Not yet at final move
            assert game.status() == Status.IN_PROGRESS
        else:  # Last (ninth) move
            assert game.status() == Status.X_WON
        
        game.move(row, col)
        
        # Verify history length increases correctly
        assert len(game.history()) == i + 1
        
        # Verify move recorded correctly
        move = game.history()[-1]
        assert (move.row, move.col) == (row, col)
        assert move.player == (Player.X if (i % 2) == 0 else Player.O)
    
    assert len(game.history()) == expected_history_length
    assert game.winner() == expected_winner
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test reset restores the correct initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some valid moves
    game.move(7, 7)
    
    assert len(game.history()) == 1
    assert not game.board()[7][7] is None
    assert not game.status() == Status.IN_PROGRESS

    # Perform a reset
    game.reset()

    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.board() == [[None]*15 for _ in range(15)]
    assert game.current_player() == Player.X  # Back to first_player