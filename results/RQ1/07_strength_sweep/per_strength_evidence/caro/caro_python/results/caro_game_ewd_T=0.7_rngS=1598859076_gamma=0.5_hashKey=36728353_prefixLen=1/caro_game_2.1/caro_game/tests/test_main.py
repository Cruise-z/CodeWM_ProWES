"""Protocol-level pytest verifying runtime wiring and core rules."""

import Main
import caro
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    final_game = Main.run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before any other checks."""
    game = CaroGame()
    # First make a valid move to get into progress state
    game.move(7, 7)
    # Now try to make another move when game is over (should raise GameOverError)
    try:
        game.move(7, 8)
        assert False, "Expected GameOverError"
    except GameOverError:
        pass  # Expected
    # Verify that no state change occurred
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    # Test out-of-bounds
    try:
        game.move(-1, 0)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(15, 0)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(0, -1)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(0, 15)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Test occupied cell
    game.move(7, 7)
    try:
        game.move(7, 7)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Verify that no state change occurred
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play first eight moves (no win)
    for i, (row, col) in enumerate([(7, 6), (6, 6), (7, 7), (6, 7), (7, 8), (6, 8), (7, 9), (6, 9)]):
        game.move(row, col)
        # Ensure no win after these moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play ninth move which should create a horizontal win
    game.move(7, 10)
    
    # Verify that X wins now
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play some moves
    game.move(7, 7)
    game.move(6, 6)
    
    # Reset
    game.reset()
    
    # Verify that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify that history is cleared
    assert len(game.history()) == 0
    
    # Verify that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify that winner is None
    assert game.winner() is None
    
    # Verify that current player is first player
    assert game.current_player() == Player.X
    
    # Verify that we can make a new move after reset
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1