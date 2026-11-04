"""Protocol-level pytest verifying runtime wiring and core rules."""

import Main
import caro
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    final_game = Main.run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before any other checks."""
    game = CaroGame()
    
    # Make a few moves to get into progress
    game.move(7, 6)
    game.move(7, 5)
    
    # Game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Try to make a move after game is over (should raise GameOverError)
    # First, win the game
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)  # This should result in a win for X
    
    # Now try to make another move (should raise GameOverError)
    try:
        game.move(7, 12)
        assert False, "Expected GameOverError"
    except GameOverError:
        pass

    # Verify game state didn't change
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 5


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves (no win)
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After each move except the last, status should be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in win
    game.move(7, 10)  # X - completes horizontal line of 5
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change state
    moves = [
        (7, 6),
        (7, 5),
        (7, 7),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset worked correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    try:
        game.move(-1, 0)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass
    
    try:
        game.move(15, 0)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass
    
    try:
        game.move(0, -1)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass
    
    try:
        game.move(0, 15)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass
    
    # Test occupied cell
    game.move(7, 7)
    try:
        game.move(7, 7)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass
    
    # Verify game state didn't change
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1