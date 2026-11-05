"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert game._projectile is None
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move without errors."""
    tank = Tank()
    
    # The move method should not raise any exceptions
    try:
        tank.move()
        assert True  # If no exception is raised, test passes
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")


def test_projectile_creation():
    """Test that Projectile objects can be created with valid parameters."""
    projectile = Projectile(10.0, 20.0)
    
    # Verify initial position is set correctly
    assert projectile.get_position() == (10.0, 20.0)
    
    # Verify default speed is set correctly
    assert projectile.get_speed() == 5.0


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank()
    tank.set_position(0.0, 0.0)
    
    # Create a projectile at position (0, 0) - should collide
    projectile = Projectile(0.0, 0.0)
    
    # Test collision detection
    result = collision.detect(projectile, tank)
    assert result is True
    
    # Change projectile position to be outside collision range
    projectile.set_position(15.0, 0.0)
    result = collision.detect(projectile, tank)
    assert result is False


def test_game_state_management():
    """Test basic game state management operations."""
    state = State()
    
    # Test initialization
    state.initialize()
    assert state.is_game_over() is False
    assert state.get_score() == 0
    
    # Test score update
    state.update()
    assert state.get_score() == 10
    
    # Test game over state
    state.finalize()
    assert state.is_game_over() is True


def test_runtime_wiring():
    """Test that all components can be imported and instantiated together."""
    # Import and instantiate all components
    game = Game()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    collision = Collision()
    state = State()
    
    # Verify each component was created successfully
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify they can be used together
    # This test ensures no circular imports or wiring issues
    assert game._tank is tank
    assert game._collision is collision
    assert game._state is state