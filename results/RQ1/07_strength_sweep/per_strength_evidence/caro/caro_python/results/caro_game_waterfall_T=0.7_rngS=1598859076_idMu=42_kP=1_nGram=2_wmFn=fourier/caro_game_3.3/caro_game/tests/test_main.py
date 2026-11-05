"""Automated tests for the Caro game main runtime and core rules.

These tests verify:
- Runtime wiring through Main.run_demo()
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves and post-game attempts
"""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Verify runtime wiring and the canonical nine-move horizontal win."""
    # Run the demo to get the final game state
    final_game = run_demo()
    
    # Verify game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify last move was by X (the winner)
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2
    
    # Verify board reflects the final state
    board_state = final_game.board()
    expected_board = [[None] * 15 for _ in range(15)]
    # Mark the winning sequence positions
    winning_positions = [(7, 2), (7, 3), (7, 4), (7, 5), (7, 6)]
    for r, c in winning_positions:
        expected_board[r][c] = Player.X
    # Mark opponent's positions
    opponent_positions = [(7, 7), (7, 8), (7, 9), (7, 10)]
    for r, c in opponent_positions:
        expected_board[r][c] = Player.O
    # Check board matches expected
    assert board_state == expected_board


def test_validation_precedence() -> None:
    """Verify validation order: GameOverError before any other checks."""
    game = CaroGame()
    
    # Play until game ends (win for X)
    moves = [(7, 6), (7, 7), (7, 5), (7, 8), (7, 4), (7, 9), (7, 3), (7, 10), (7, 2)]
    for r, c in moves:
        game.move(r, c)
    
    # Verify game is now won by X
    assert game.status() == Status.X_WON
    
    # Try making another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if position is in bounds and empty, GameOverError still raises
    with pytest.raises(GameOverError):
        game.move(0, 1)
    
    # Verify game state unchanged after failed move attempt
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_moves_during_progress() -> None:
    """Verify InvalidMoveError for out-of-bounds and occupied positions during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move (negative row)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (beyond board limit)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied position
    game.move(7, 7)  # Make a move first
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to overwrite
    
    # Verify game state unchanged after failed move attempt
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.history()[0].row == 7
    assert game.history()[0].col == 7
    assert game.history()[0].player == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify canonical nine-move sequence results in win on ninth move."""
    game = CaroGame()
    
    # Define the exact canonical nine-move sequence
    moves: List[tuple[int, int]] = [
        (7, 6),  # X first
        (7, 7),  # O second
        (7, 5),  # X third
        (7, 8),  # O fourth
        (7, 4),  # X fifth
        (7, 9),  # O sixth
        (7, 3),  # X seventh
        (7, 10), # O eighth
        (7, 2),  # X ninth - should win
    ]
    
    # Play first eight moves and verify no win
    for i, (r, c) in enumerate(moves[:8]):
        game.move(r, c)
        if game.status() == Status.X_WON or game.status() == Status.O_WON:
            pytest.fail(f"Win occurred before the ninth move at step {i + 1}")
        if game.status() == Status.DRAW:
            pytest.fail(f"Draw occurred before the ninth move at step {i + 1}")
    
    # Play ninth move and verify win
    game.move(*moves[8])
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Verify reset restores clean initial game state."""
    game = CaroGame(first_player=Player.O)
    
    # Play a few moves
    moves = [(7, 6), (7, 7), (7, 5)]
    for r, c in moves:
        game.move(r, c)
    
    # Verify game has moved and isn't in initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # First player is O, played 2 moves so current should be O
    
    # Reset game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.O  # Reset should restore first player
    
    # Verify board is fully empty
    board_state = game.board()
    expected = [[None] * 15 for _ in range(15)]
    assert board_state == expected