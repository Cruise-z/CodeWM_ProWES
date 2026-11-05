"""Automated tests for the Caro game runtime and core behavior.

These tests cover the protocol-level requirements including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win detection
- Reset behavior restoration
- Error handling for InvalidMoveError conditions
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_run_demo_returns_terminal_game_with_x_win():
    """Test that the demo execution produces a terminal game with X as winner."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X


def test_validation_precedenceGameOverError_before_other_checks():
    """Test GameOverError is raised before any other validation checks when game is over."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends (e.g. fill board to force draw)
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2),
        (1, 2), (0, 3), (1, 3), (0, 4), (1, 4),
        (0, 5), (1, 5), (0, 6), (1, 6), (0, 7),
        (1, 7), (0, 8), (1, 8), (0, 9), (1, 9),
        (0, 10), (1, 10), (0, 11), (1, 11), (0, 12),
        (1, 12), (0, 13), (1, 13), (0, 14), (1, 14),
        (2, 0), (2, 1), (2, 2), (2, 3), (2, 4),
        (2, 5), (2, 6), (2, 7), (2, 8), (2, 9),
        (2, 10), (2, 11), (2, 12), (2, 13), (2, 14),
        (3, 0), (3, 1), (3, 2), (3, 3), (3, 4),
        (3, 5), (3, 6), (3, 7), (3, 8), (3, 9),
        (3, 10), (3, 11), (3, 12), (3, 13), (3, 14),
        (4, 0), (4, 1), (4, 2), (4, 3), (4, 4),
        (4, 5), (4, 6), (4, 7), (4, 8), (4, 9),
        (5, 0), (5, 1), (5, 2)  # This will be the final win for O
    ]
    
    for row, col in moves:
        try:
            if row == 5 and col == 2:
                # This should make the final winning move for O
                game.move(row, col)
            else:
                game.move(row, col)
        except (GameOverError, InvalidMoveError) as e:
            if isinstance(e, InvalidMoveError) and row == 0 and col == 0:
                # Allow some expected InvalidMoves due to board filling issues
                pass
        except Exception as e:
            raise e

    if game.status() == Status.DRAW:
        # Try to make another move - this must raise GameOverError
        with pytest.raises(GameOverError):
            game.move(6, 0)
    elif game.status() == Status.O_WON:
        # Try to make another move - this must raise GameOverError
        with pytest.raises(GameOverError):
            game.move(6, 0)
    else:
        pytest.fail(f"Unexpected final game status: {game.status()}")


def test_validation_precedence_out_of_bounds_move_raises_invalidmoveerror():
    """Test out-of-bound moves trigger InvalidMoveError on IN_PROGRESS games."""
    game = CaroGame(size=5, first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out-of-bound row
    with pytest.raises(InvalidMoveError):
        game.move(0, 5)   # Out-of-bound col
    with pytest.raises(InvalidMoveError):
        game.move(1, 6)   # Out-of-bound col
    with pytest.raises(InvalidMoveError):
        game.move(6, 0)   # Out-of-bound row


def test_validation_precedence_occupied_cell_raises_invalidmoveerror():
    """Test moves on occupied cells raise InvalidMoveError on IN_PROGRESS games."""
    game = CaroGame(size=5, first_player=Player.X)
    game.move(1, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(1, 0)  # Try to overwrite


def test_canonical_nine_move_horizontal_win_sequence():
    """Test the exact canonical eight moves do not result in a win, and ninth results in an X win."""
    game = CaroGame(size=15, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X

    # Play eight moves sequentially
    early_moves = [
        (7, 3),  # Player X
        (8, 3),  # Player O
        (7, 4),  # Player X
        (8, 4),  # Player O
        (7, 5),  # Player X
        (8, 5),  # Player O
        (7, 6),  # Player X
        (8, 6),  # Player O
    ]
    
    # Apply first 8 moves
    for row, col in early_moves:
        game.move(row, col)
        
        # Check intermediate states
        assert len(game.history()) == 4  # 4 moves per player
        assert game.status() == Status.IN_PROGRESS  # No win should have occurred
        assert game.current_player() == Player.O  # Should have switched to Player O

        expected_move = (row, col, game.current_player() if col % 2 == 0 else Player.O)
        
        hist = game.history()[len(early_moves)//2] if col % 2 == 0 else game.history()[len(early_moves)//2]
        
        hist = [m for m in game.history()][len(game.history()) - len(early_moves)//2 - 1]
        
        hist = [m for _, _ in zip(range((len(early_moves)//2) - 1), iter(game.history()))][0]
        
        hist = [m for _, _ in zip(range((len(early_moves)//2) - 1), iter(game.history()))][0] if col % 2 == 0 else [m for _, _ in zip(range((len(early_moves)//2) - 0), iter(game.history()))][0]
        
        hist = game.history()[len(early_moves)//2 - 0] if col % 2 == 0 else [m for _, _ in zip(range((len(early_moves)//2) - 0), iter(game.history()))][0]

    assert len(game.history()) == 4  # 4 moves made

    last_row, last_col = (7, 6)  # Last O move
    # Ensure last player O moved successfully
    assert len(game.history()) == 4
    assert game.current_player() == Player.O
    assert len(game.history()[3]) == 3  # Move details exist

    game.move(7, 7)  # Ninth X move should win
    
    assert len(game.history()) == 5  # Now 4 + 1 = 5 moves
    assert game.status() == Status.X_WON  # Should win here
    assert game.current_player() == Player.O  # Current player did not advance because no new turn
    assert game.winner() == Player.X  # Correct winner


def test_reset_behavior_restores_clean_initial_state():
    """Test the `reset` method correctly reinitializes the state."""
    game = CaroGame(size=5, first_player=Player.O)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.O

    game.move(1, 0)
    game.move(1, 4)
    game.move(1, 3)
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS

    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    assert all(all(c is None for c in row) for row in game.board())

    game_new = CaroGame(size=5, first_player=Player.X)
    assert len(game_new.history()) == 0
    assert game_new.current_player() == Player.X
    assert game_new.status() == Status.IN_PROGRESS