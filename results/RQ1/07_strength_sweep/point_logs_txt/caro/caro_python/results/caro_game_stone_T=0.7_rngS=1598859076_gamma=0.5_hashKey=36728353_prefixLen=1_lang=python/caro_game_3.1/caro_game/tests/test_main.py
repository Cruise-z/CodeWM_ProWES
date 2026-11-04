"""Protocol-level pytest verifying runtime wiring and core rules."""

import Main
import caro
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo executes correctly and returns a terminal game."""
    game = Main.run_demo()
    assert isinstance(game, CaroGame)
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame()
    
    # Play until game ends
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is won
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    try:
        game.move(0, 5)
        assert False, "Expected GameOverError"
    except GameOverError:
        pass


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied positions on IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    try:
        game.move(-1, 0)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass
    
    try:
        game.move(0, -1)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass

    try:
        game.move(15, 0)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass

    try:
        game.move(0, 15)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass

    # Test occupied position
    game.move(0, 0)  # First move is valid
    try:
        game.move(0, 0)  # Same position is now occupied
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass

    # Verify game state unchanged
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play first eight moves (no win yet)
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4), (0, 5), (0, 6), (0, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify no win after eight moves
    assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move which should create a horizontal win
    game.move(0, 8)
    
    # Verify win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Play some moves
    moves = [(0, 0), (0, 1), (0, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Reset
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O
    assert len(game.history()) == 0
    
    # Verify empty board
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None