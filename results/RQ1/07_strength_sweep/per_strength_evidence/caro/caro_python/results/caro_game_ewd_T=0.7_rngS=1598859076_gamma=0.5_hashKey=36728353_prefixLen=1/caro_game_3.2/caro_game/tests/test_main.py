"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation when game is over."""
    game = CaroGame()
    # Play until game ends (e.g., a win)
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)  # This move should win for X

    # Verify game is over
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Attempting another move should raise GameOverError before other checks
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test InvalidMoveError for out-of-bounds on an IN_PROGRESS game without changing state."""
    game = CaroGame()
    initial_history_length = len(game.history())
    initial_status = game.status()

    # Attempt to move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds

    # State should be unchanged
    assert len(game.history()) == initial_history_length
    assert game.status() == initial_status


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test InvalidMoveError for occupied cell on an IN_PROGRESS game without changing state."""
    game = CaroGame()
    initial_history_length = len(game.history())
    initial_status = game.status()

    # Make a valid move first
    game.move(7, 7)

    # Attempt to move to occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied

    # State should be unchanged (only one move played so far)
    assert len(game.history()) == initial_history_length + 1
    assert game.status() == initial_status


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame(first_player=Player.X)

    # Moves 1-8: Player X places stones horizontally (no win)
    moves = [
        (7, 6),
        (7, 7),
        (7, 8),
        (7, 9),
        (7, 5),
        (6, 6),
        (6, 7),
        (6, 8),
    ]

    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move except the last, game should be in progress
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS

    # Ninth move completes horizontal win for Player X
    game.move(7, 10)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    # Start with a game in progress
    game = CaroGame()
    # Play a few moves
    game.move(7, 7)
    game.move(6, 6)
    game.move(7, 8)

    # Reset the game
    game.reset()

    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None

    # History should be cleared
    assert len(game.history()) == 0

    # Winner should be None
    assert game.winner() is None

    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS

    # Current player should be restored to first player
    assert game.current_player() == Player.X

    # Reset again to make sure it works multiple times
    game.reset()
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X