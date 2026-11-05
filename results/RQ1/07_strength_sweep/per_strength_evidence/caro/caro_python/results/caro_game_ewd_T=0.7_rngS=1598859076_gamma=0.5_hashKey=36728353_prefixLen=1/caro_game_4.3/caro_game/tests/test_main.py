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


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation when game is not in progress."""
    game = CaroGame()
    # Complete the game with a win
    moves = [
        (7, 6), (7, 7), (7, 5), (7, 8),
        (7, 4), (7, 9), (7, 3), (7, 10),
        (7, 2)  # X wins
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Game is now over
    assert game.status() != Status.IN_PROGRESS
    
    # Attempting to make another move should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected


def test_validation_precedence_invalid_moves() -> None:
    """Test InvalidMoveError on out-of-bounds and occupied cells during IN_PROGRESS games without changing state."""
    game = CaroGame()
    
    # Test out-of-bounds move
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
        
    # Test occupied cell move
    game.move(7, 7)  # First move is valid
    try:
        game.move(7, 7)  # Same cell again
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
        
    # Verify the board hasn't changed
    board = game.board()
    expected_empty = [[None] * 15 for _ in range(15)]
    expected_empty[7][7] = Player.X
    assert board == expected_empty
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame()
    
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        if i < 7:  # Not the last move yet
            # Game should be in progress
            assert game.status() == Status.IN_PROGRESS
            # Winner should be None until win
            assert game.winner() is None
    
    # Play the ninth move which should result in win
    game.move(7, 2)  # X wins
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state: empty board, cleared history/winner, status IN_PROGRESS."""
    game = CaroGame()
    
    # Play a few moves
    moves = [
        (7, 6),
        (7, 7),
        (7, 5),
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we're mid-game
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Reset
    game.reset()
    
    # Verify the board is clear
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify other aspects are reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify that you can make a move after reset (shouldn't raise an error)
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1