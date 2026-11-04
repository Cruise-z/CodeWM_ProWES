"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are present
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_basic():
    """Test the basic collision detection functionality."""
    # Create a collision detector
    collision = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at the same position (should collide)
    projectile = Projectile(position=(0.0, 0.0))
    
    # Test collision detection
    result = collision.detect(tank, [projectile])
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create a collision detector
    collision = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at position (2, 2) - should not collide
    projectile = Projectile(position=(2.0, 2.0))
    
    # Test collision detection
    result = collision.detect(tank, [projectile])
    assert result is False


def test_projectile_movement():
    """Test that projectile movement updates position correctly."""
    # Create a projectile with initial position and velocity
    projectile = Projectile(position=(1.0, 1.0), velocity=(1.0, 1.0))
    
    # Store initial position
    initial_position = projectile._position
    
    # Move the projectile
    projectile.move()
    
    # Check that position has updated correctly
    expected_x = initial_position[0] + projectile._velocity[0]
    expected_y = initial_position[1] + projectile._velocity[1]
    
    assert projectile._position == (expected_x, expected_y)


def test_tank_movement():
    """Test that tank movement is implemented (even if empty)."""
    # Create a tank
    tank = Tank()
    
    # Verify that the move method exists and is callable
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))
    
    # Call the method (should not raise an exception)
    tank.move()


def test_tank_firing():
    """Test that tank firing is implemented (even if empty)."""
    # Create a tank
    tank = Tank()
    
    # Verify that the fire method exists and is callable
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))
    
    # Call the method (should not raise an exception)
    tank.fire()