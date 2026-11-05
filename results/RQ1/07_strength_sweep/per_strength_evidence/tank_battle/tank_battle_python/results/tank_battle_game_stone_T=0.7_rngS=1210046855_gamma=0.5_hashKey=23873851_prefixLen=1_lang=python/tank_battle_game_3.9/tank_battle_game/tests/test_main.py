"""Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and one small core rule function correctly.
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
    # Create mock objects
    mock_tank = Mock(spec=Tank)
    mock_projectile = Mock(spec=Projectile)
    mock_collision = Mock(spec=Collision)
    mock_state = Mock(spec=State)
    
    # Configure mocks
    mock_state.is_game_over.return_value = False
    mock_state.initialize.return_value = None
    mock_tank.get_position.return_value = (0.0, 0.0)
    mock_projectile.get_position.return_value = (0.0, 0.0)
    
    # Create game with mocks
    game = Game(
        tank=mock_tank,
        projectile=mock_projectile,
        collision=mock_collision,
        state=mock_state
    )
    
    # Call run method
    game.run()
    
    # Verify method calls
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


def test_game_state_management() -> None:
    """Test basic game state management functionality."""
    state = State(max_iterations=5)
    
    # Initialize state
    state.initialize()
    assert state.is_game_over() == False
    
    # Update state multiple times
    state.update((0.0, 0.0), (1.0, 1.0))
    assert state.is_game_over() == False
    
    # Update until game over
    for _ in range(4):
        state.update((0.0, 0.0), (1.0, 1.0))
    
    assert state.is_game_over() == True


def test_tank_movement_and_firing() -> None:
    """Test tank movement and firing functionality."""
    tank = Tank(position=(1.0, 1.0))
    
    # Test initial position
    assert tank.get_position() == (1.0, 1.0)
    
    # Test movement
    tank.move((1.0, 0.0))
    assert tank.get_position() == (2.0, 1.0)
    
    # Test firing returns correct position
    assert tank.fire() == (2.0, 1.0)


def test_projectile_movement_and_interaction() -> None:
    """Test projectile movement and interaction functionality."""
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
    
    # Test interaction (placeholder)
    projectile.interact()
    
    # Test setting new velocity
    projectile.set_velocity((2.0, 2.0))
    assert projectile.get_velocity() == (2.0, 2.0)