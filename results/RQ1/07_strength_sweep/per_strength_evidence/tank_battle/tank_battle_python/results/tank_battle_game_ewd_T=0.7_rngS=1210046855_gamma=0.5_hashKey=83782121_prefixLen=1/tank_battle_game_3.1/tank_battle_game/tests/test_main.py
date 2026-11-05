"""
Protocol test for the tank battle game.

This test ensures the basic runtime wiring works and validates
one small core rule from the game logic.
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
    
    # Verify all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, type(None))  # Should be None initially
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Verify initial state
    assert tank.x == 10.0
    assert tank.y == 20.0
    assert tank.direction == 45.0
    assert tank.can_fire() is True
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify firing behavior
    assert isinstance(projectile, Projectile)
    assert tank.can_fire() is False
    
    # Reload and verify firing is possible again
    tank.reload()
    assert tank.can_fire() is True


def test_projectile_properties():
    """Test projectile initialization and properties."""
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=5.0)
    
    # Verify properties are set correctly
    assert projectile.x == 5.0
    assert projectile.y == 15.0
    assert projectile.direction == 90.0
    assert projectile.speed == 5.0
    assert projectile.is_active() is True


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Create tank and projectile at same position (should collide)
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=0.0, y=0.0)
    
    # Verify collision detection works
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Change positions to ensure no collision
    projectile = Projectile(x=20.0, y=20.0)
    result = collision.detect(tank, projectile)
    assert result is False


def test_state_management():
    """Test basic game state management."""
    state = State()
    
    # Verify initial state
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    assert state.is_game_over() is False
    
    # Update state and verify change
    state.update()
    assert state.get_score() == 1
    
    # Test game over functionality
    state.set_game_over(True)
    assert state.is_game_over() is True


def test_game_run_integration():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_collision_radius_settings():
    """Test collision radius configuration."""
    collision = Collision()
    
    # Verify default radius
    assert collision.get_collision_radius() == 10.0
    
    # Change radius
    collision.set_collision_radius(15.0)
    assert collision.get_collision_radius() == 15.0
    
    # Try to set invalid radius
    with pytest.raises(ValueError):
        collision.set_collision_radius(-5.0)