"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify the final game state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the move history
    history = final_game.history()
    assert len(history) == 9
    expected_moves = [
        (7, 6, Player.X),
        (8, 6, Player.O),
        (7, 7, Player.X),
        (8, 7, Player.O),
        (7, 8, Player.X),
        (8, 8, Player.O),
        (7, 9, Player.X),
        (8, 9, Player.O),
        (7, 10, Player.X),
    ]
    for i, (row, col, player) in enumerate(expected_moves):
        move = history[i]
        assert move.row == row
        assert move.col == col
        assert move.player == player


def test_validation_precedence() -> None:
    """Test that validation precedence is correct: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends
    moves = [
        (7, 6), (8, 6),
        (7, 7), (8, 7),
        (7, 8), (8, 8),
        (7, 9), (8, 9),
        (7, 10),  # This should result in X win
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Try to move out of bounds - should raise InvalidMoveError
    game2 = CaroGame(first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    
    # Try to move to occupied cell - should raise InvalidMoveError
    game3 = CaroGame(first_player=Player.X)
    game3.move(0, 0)
    with pytest.raises(InvalidMoveError):
        game3.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence."""
    # Start with fresh game
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win should occur
    first_eight_moves = [
        (7, 6),  # X first
        (8, 6),  # O second
        (7, 7),  # X third
        (8, 7),  # O fourth
        (7, 8),  # X fifth
        (8, 8),  # O sixth
        (7, 9),  # X seventh
        (8, 9),  # O eighth
    ]
    
    for row, col in first_eight_moves:
        game.move(row, col)
        
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None

    # Play ninth move - should result in X win
    game.move(7, 10)  # X ninth - completes horizontal line of 5
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history length
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores the game to initial clean state."""
    # Start with fresh game
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [(7, 6), (8, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify non-initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify clean state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None