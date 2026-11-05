"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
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


def test_tank_movement():
    """Test that Tank can move correctly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_pos = tank.position
    
    # Move the tank
    tank.move(10.0)
    
    # Check that position changed
    new_pos = tank.position
    assert new_pos != initial_pos
    assert new_pos[0] > initial_pos[0]
    assert new_pos[1] > initial_pos[1]


def test_tank_firing():
    """Test that Tank can fire a projectile."""
    tank = Tank(x=5.0, y=5.0, direction=45.0)
    
    # Fire projectile
    projectile_pos = tank.fire()
    
    # Check that projectile position matches tank position
    assert projectile_pos == (5.0, 5.0)


def test_projectile_movement():
    """Test that Projectile can move correctly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_pos = projectile.position
    
    # Move the projectile
    projectile.move()
    
    # Check that position changed
    new_pos = projectile.position
    assert new_pos != initial_pos
    assert new_pos[0] > initial_pos[0]
    assert new_pos[1] > initial_pos[1]


def test_collision_detection():
    """Test that Collision can detect tank-projectile collisions."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=1.0, y=1.0, direction=0.0, speed=1.0)
    
    collision = Collision()
    
    # Check that collision is detected (distance is less than 1.5 units)
    result = collision.detect_tank_projectile(tank, projectile)
    assert result is True


def test_state_update():
    """Test that State can update game state correctly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=1.0, y=1.0, direction=0.0, speed=1.0)
    collision = Collision()
    state = State()
    
    # Add objects to state
    state.add_tank(tank)
    state.add_projectile(projectile)
    
    # Update state
    state.update(tank, projectile, collision)
    
    # Check that projectile is marked as inactive due to collision
    assert projectile.is_active is False


def test_game_components_are_accessible():
    """Test that all game components are accessible through Game class."""
    game = Game()
    
    # Access components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)