"""Protocol-level pytest verifying runtime wiring and core rules."""

import Main
import caro
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the demo runs successfully and ends with X_WON."""
    final_game = Main.run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    # Play a few moves to end the game
    game.move(7, 0)
    game.move(7, 5)
    game.move(7, 1)
    game.move(7, 6)
    game.move(7, 2)
    game.move(7, 7)
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 8)  # This move triggers a win for X

    # Verify the game is in progress initially
    assert game.status() == Status.X_WON
    # Now try making another move after game over
    try:
        game.move(7, 9)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected


def test_validation_precedence_invalid_moves() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied positions during IN_PROGRESS."""
    game = CaroGame()
    # Test out of bounds
    try:
        game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(15, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(0, -1)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(0, 15)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Test occupied cell
    game.move(7, 7)
    try:
        game.move(7, 7)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Verify the board hasn't changed
    assert game.board()[7][7] == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win on ninth move."""
    game = CaroGame(first_player=Player.X)

    moves = [
        (7, 0), (7, 5), (7, 1), (7, 6),
        (7, 2), (7, 7), (7, 3), (7, 4),
        (7, 8)
    ]

    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # All moves before ninth should keep the game in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # Ninth move should result in win
            assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.O)
    moves = [
        (7, 0), (7, 5), (7, 1), (7, 6),
        (7, 2), (7, 7), (7, 3), (7, 4),
        (7, 8)
    ]

    for row, col in moves:
        game.move(row, col)

    # Verify we have a winner and non-empty history
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9

    # Reset game
    game.reset()

    # After reset all should be as originally initialized
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O
    assert len(game.history()) == 0
    for row in game.board():
        for cell in row:
            assert cell is None