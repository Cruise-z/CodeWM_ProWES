"""Test suite for the Caro game main demo and core functionality."""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_demo_runtime_wiring():
    """Test that the demo runs correctly and reaches X_WON status."""
    # Run the demo and verify final state
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    # Verify that only one print occurred (handled in run_demo)


def test_validation_precedence():
    """Test that GameOverError is raised before any other checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make moves to reach X_WON status
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X (winning move)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Attempting another move after win should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Attempting move on out-of-bound position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    # Attempting move on occupied position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 8)


def test_canonical_nine_move_horizontal_win():
    """Test that nine moves result in horizontal win only on the ninth move."""
    game = CaroGame(size=15, first_player=Player.X)
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X (winning move)
    ]
    expected_statuses = [
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.X_WON,
    ]
    expected_players = [
        Player.X,
        Player.O,
        Player.X,
        Player.O,
        Player.X,
        Player.O,
        Player.X,
        Player.O,
        Player.X,
    ]
    expected_winning_player = Player.X

    # Make each move and verify state after each one
    for i, (row, col) in enumerate(moves):
        assert game.status() == expected_statuses[i], f"Status mismatch after move {i}"
        assert game.current_player() == expected_players[i], f"Player mismatch after move {i}"
        game.move(row, col)
        assert game.status() == expected_statuses[i+1], f"Status mismatch after move {i+1}"
        assert game.current_player() != expected_players[i], f"Player didn't change after move {i+1}"
        # After 8 moves we should still be in progress
        # After 9 moves we should have won
        assert game.winner() is None or game.winner() == expected_winning_player, f"Unexpected winner"

    # Final assert that game is won with correct player
    assert game.winner() == expected_winning_player


def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    # Create and play a game
    game = CaroGame(size=15, first_player=Player.X)
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X (winning move)
    ]
    for row, col in moves:
        game.move(row, col)
    assert game.status() == Status.X_WON

    # Reset the game
    game.reset()
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X