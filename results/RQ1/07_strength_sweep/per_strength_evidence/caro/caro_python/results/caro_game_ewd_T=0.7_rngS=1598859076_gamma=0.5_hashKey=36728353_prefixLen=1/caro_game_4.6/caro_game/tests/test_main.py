"""Protocol-level pytest verifying runtime wiring and core rules."""

import Main
import caro
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import, construct, run, assert final state."""
    # Import and run the demo
    final_game = Main.run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Complete the win
    moves = [(7, 6), (7, 7), (7, 8), (7, 9), (7, 5)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected


def test_validation_precedence_invalid_moves() -> None:
    """Test validation precedence: InvalidMoveError for out-of-bounds/occupied during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Out of bounds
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

    # Place initial stone to start game
    game.move(7, 7)
    
    # Occupied cell
    try:
        game.move(7, 7)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
        
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X
        (7, 9),  # O
        (7, 5),  # X
        (6, 6),  # O
        (8, 6),  # X
        (5, 6),  # O
        (4, 6)   # X - should win
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Verify not won yet
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
        # Verify move history
        expected_history_length = i + 1
        assert len(game.history()) == expected_history_length
        
        # Verify last move is correct
        last_move = game.history()[-1]
        expected_player = Player.X if i % 2 == 0 else Player.O
        assert last_move.player == expected_player

    # Play the 9th move which should result in win
    game.move(4, 6)
    
    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify final history
    assert len(game.history()) == 9
    last_move = game.history()[-1]
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    original_game = CaroGame(first_player=Player.X)
    
    # Play a few moves
    moves = [(7, 6), (7, 7), (7, 8)]
    for row, col in moves:
        original_game.move(row, col)
    
    # Verify non-empty state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 3
    
    # Reset
    original_game.reset()
    
    # Verify clean state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X
    
    # Verify empty board (by attempting to place again)
    board = original_game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify we can make a new move after reset
    original_game.move(7, 7)
    assert len(original_game.history()) == 1
    assert original_game.status() == Status.IN_PROGRESS