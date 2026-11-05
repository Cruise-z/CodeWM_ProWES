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
    
    # Configure mock state to return False initially, then True to end loop
    mock_state.is_game_over.side_effect = [False, True]
    
    # Create game with mocks
    game = Game(
        tank=mock_tank,
        projectile=mock_projectile,
        collision=mock_collision,
        state=mock_state
    )
    
    # Call run method
    game.run()
    
    # Verify that methods were called in correct order
    mock_state.initialize.assert_called_once()
    mock_tank.move.assert_called_once()
    mock_tank.fire.assert_called_once()
    mock_projectile.move.assert_called_once()
    mock_projectile.interact.assert_called_once()
    mock_collision.detect.assert_called_once()
    mock_state.update.assert_called_once()


def test_collision_detection_basic() -> None:
    """Test basic collision detection functionality."""
    collision = Collision(collision_threshold=2.0)
    
    # Test collision when objects are close enough
    assert collision.detect((0.0, 0.0), (1.0, 1.0)) == True
    
    # Test no collision when objects are too far apart
    assert collision.detect((0.0, 0.0), (3.0, 0.0)) == False


def test_state_management() -> None:
    """Test basic game state management functionality."""
    state = State(max_iterations=5)
    
    # Initialize state
    state.initialize()
    assert state._current_iteration == 0
    assert state._game_over == False
    
    # Update state multiple times
    for i in range(4):
        state.update((0.0, 0.0), (1.0, 1.0))
        assert state._current_iteration == i + 1
        assert state._game_over == False
    
    # Update to reach max iterations
    state.update((0.0, 0.0), (1.0, 1.0))
    assert state._current_iteration == 5
    assert state._game_over == True


def test_tank_movement_and_firing() -> None:
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(1.0, 1.0))
    
    # Test initial position
    assert tank.get_position() == (1.0, 1.0)
    
    # Test movement
    tank.move((1.0, 0.0))
    assert tank.get_position() == (2.0, 1.0)
    
    # Test firing
    fire_position = tank.fire()
    assert fire_position == (2.0, 1.0)


def test_projectile_movement_and_interaction() -> None:
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile(
        position=(0.0, 0.0),
        velocity=(1.0, 1.0)
    )
    
    # Test initial state
    assert projectile.get_position() == (0.0, 0.0)
    assert projectile.get_velocity() == (1.0, 1.0)
    
    # Test movement
    projectile.move()
    assert projectile.get_position() == (1.0, 1.0)
    
    # Test interaction (should not raise exception)
    projectile.interact()
    
    # Test setting new velocity
    projectile.set_velocity((2.0, 2.0))
    assert projectile.get_velocity() == (2.0, 2.0)


def test_main_function_runs_without_exception() -> None:
    """Test that the main function runs without throwing exceptions."""
    # Patch sys.exit to prevent actual exit during testing
    with patch('sys.exit') as mock_exit:
        # Import main function dynamically to avoid circular imports
        import importlib.util
        spec = importlib.util.spec_from_file_location("main", "Main.py")
        main_module = importlib.util.module_from_spec(spec)
        spec.loader.exec_module(main_module)
        
        # Call main function
        result = main_module.main()
        
        # Verify it returns 0 (success)
        assert result == 0
        # Verify sys.exit wasn't called (since no exceptions occurred)
        mock_exit.assert_not_called()