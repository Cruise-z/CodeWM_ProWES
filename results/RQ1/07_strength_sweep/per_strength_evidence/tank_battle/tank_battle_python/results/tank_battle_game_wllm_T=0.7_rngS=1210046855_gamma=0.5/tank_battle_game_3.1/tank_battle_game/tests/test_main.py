"""
Protocol test for the tank battle game.

This module contains the automated test for the game's basic runtime wiring
and one small core rule to ensure protocol compliance.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_movement():
    """Test that the Tank class can move correctly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_position = tank.position
    
    # Move the tank
    tank.move(10.0)
    
    # Check that position has changed
    new_position = tank.position
    assert new_position != initial_position
    assert new_position[0] > initial_position[0]
    assert new_position[1] > initial_position[1]


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank(x=5.0, y=5.0, direction=45.0)
    
    # Fire the tank
    projectile_position = tank.fire()
    
    # Check that a position was returned
    assert projectile_position is not None
    assert isinstance(projectile_position, tuple)
    assert len(projectile_position) == 2
    assert projectile_position[0] == 5.0
    assert projectile_position[1] == 5.0


def test_projectile_movement():
    """Test that the Projectile class can move correctly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_position = projectile.position
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    new_position = projectile.position
    assert new_position != initial_position
    assert new_position[0] > initial_position[0]
    assert new_position[1] > initial_position[1]


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    # Create a tank at position (0, 0)
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Create a projectile at position (0.5, 0.5) - within collision range
    projectile = Projectile(x=0.5, y=0.5, direction=0.0, speed=1.0)
    
    # Create collision detector
    collision = Collision()
    
    # Check for collision
    result = collision.detect(tank, projectile)
    
    # Should detect collision since distance is less than 1.0
    assert result is True


def test_game_state_update():
    """Test that the State class can update game state correctly."""
    # Create game objects
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0, speed=1.0)
    collision = Collision()
    state = State()
    
    # Update state with collision
    state.update(tank, projectile, collision)
    
    # Check that score increased
    assert state.score == 10
    
    # Check that projectile is deactivated
    assert projectile.is_active is False
    
    # Check that game is over
    assert state.game_over is True


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))