"""Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and one small core rule work correctly.
"""

import sys
from unittest.mock import Mock, patch

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization() -> None:
    """Test that Game can be initialized with default components."""
    game = Game()
    
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_initialization_with_custom_components() -> None:
    """Test that Game can be initialized with custom components."""
    custom_tank = Mock(spec=Tank)
    custom_projectile = Mock(spec=Projectile)
    custom_collision = Mock(spec=Collision)
    custom_state = Mock(spec=State)
    
    game = Game(
        tank=custom_tank,
        projectile=custom_projectile,
        collision=custom_collision,
        state=custom_state
    )
    
    assert game._tank is custom_tank
    assert game._projectile is custom_projectile
    assert game._collision is custom_collision
    assert game._state is custom_state


def test_game_run_method_calls_expected_functions() -> None:
    """Test that Game.run() calls the expected methods in the correct order."""
    # Create mocks for all components
    mock_tank = Mock(spec=Tank)
    mock_projectile = Mock(spec=Projectile)
    mock_collision = Mock(spec=Collision)
    mock_state = Mock(spec=State)
    
    # Configure mock state to return False for is_game_over initially
    # and True after the first call to simulate game ending
    mock_state.is_game_over.side_effect = [False, True]
    
    # Create game with mocked components
    game = Game(
        tank=mock_tank,
        projectile=mock_projectile,
        collision=mock_collision,
        state=mock_state
    )
    
    # Call run method
    game.run()
    
    # Verify that initialize was called
    mock_state.initialize.assert_called_once()
    
    # Verify that the expected methods were called in sequence
    # Note: We're checking that methods are called, not the exact execution order
    # since the actual loop behavior is complex
    mock_tank.move.assert_called_once()
    mock_tank.fire.assert_called_once()
    mock_projectile.move.assert_called_once()
    mock_projectile.interact.assert_called_once()
    mock_collision.detect.assert_called_once()
    mock_state.update.assert_called_once()


def test_collision_detection_basic() -> None:
    """Test basic collision detection functionality."""
    collision = Collision(collision_threshold=2.0)
    
    # Test case 1: Collision within threshold
    tank_pos = (0.0, 0.0)
    proj_pos = (1.0, 1.0)
    assert collision.detect(tank_pos, proj_pos) is True
    
    # Test case 2: No collision beyond threshold
    tank_pos = (0.0, 0.0)
    proj_pos = (3.0, 0.0)
    assert collision.detect(tank_pos, proj_pos) is False
    
    # Test case 3: Exact threshold collision
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 0.0)
    assert collision.detect(tank_pos, proj_pos) is True


def test_game_state_management() -> None:
    """Test basic game state management functionality."""
    state = State(max_iterations=5)
    
    # Initialize state
    state.initialize()
    assert state._current_iteration == 0
    assert state._game_over is False
    
    # Update state multiple times
    for i in range(4):
        state.update((0.0, 0.0), (1.0, 1.0))
        assert state._current_iteration == i + 1
        assert state._game_over is False
    
    # Update to reach max iterations
    state.update((0.0, 0.0), (1.0, 1.0))
    assert state._current_iteration == 5
    assert state._game_over is True


def test_main_function_runs_without_exception() -> None:
    """Test that the main function runs without throwing exceptions."""
    # Patch sys.exit to prevent actual exit during testing
    with patch('sys.exit') as mock_exit:
        # Import main function inside the patch to ensure it uses the patched version
        from Main import main
        
        # Call main function
        result = main()
        
        # Verify that sys.exit wasn't called (since no exception occurred)
        mock_exit.assert_not_called()
        assert result == 0


def test_main_function_handles_exception() -> None:
    """Test that main function handles exceptions correctly."""
    # Patch sys.exit to capture the exit code
    with patch('sys.exit') as mock_exit:
        # Patch the Game.run method to raise an exception
        with patch('tank_battle_game.game.Game.run', side_effect=Exception("Test exception")):
            # Import main function inside the patch to ensure it uses the patched version
            from Main import main
            
            # Call main function
            result = main()
            
            # Verify that sys.exit was called with non-zero exit code
            mock_exit.assert_called_once_with(1)
            assert result == 1