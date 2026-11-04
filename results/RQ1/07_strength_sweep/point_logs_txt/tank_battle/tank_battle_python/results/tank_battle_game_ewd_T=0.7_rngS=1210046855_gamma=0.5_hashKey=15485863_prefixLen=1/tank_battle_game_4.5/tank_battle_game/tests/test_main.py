"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule
of the tank battle game are working correctly.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    # Check that all required components are initialized
    assert game._tank is not None
    assert game._projectile is None
    assert game._collision is not None
    assert game._state is not None


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank()
    
    # Store initial position
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank._y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Fire projectile
    projectile = tank.fire()
    
    # Check that projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Check that firing flag is disabled
    assert tank._can_fire_flag is False


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    assert projectile._y == initial_y + 2.0


def test_projectile_interaction():
    """Test that the Projectile class can interact with environment."""
    projectile = Projectile(0.0, 0.0)
    
    # Move projectile to trigger interaction
    for _ in range(50):  # Move past the boundary
        projectile.move()
    
    # Check that projectile is destroyed
    assert projectile.is_destroyed() is True


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    
    # Perform collision detection
    result = Collision().detect(tank, projectile)
    
    # Check result type and value
    assert result is not None
    assert isinstance(result, bool)


def test_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Store initial score
    initial_score = state._score
    
    # Update state with collision result
    state.update(True)
    
    # Check that score increased
    assert state._score == initial_score + 10


def test_runtime_wiring():
    """Test basic runtime wiring of all components."""
    # Create all components
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    collision = Collision()
    state = State()
    
    # Test that they can be instantiated and used together
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    
    # Test simple interactions
    tank.move()
    assert tank._y == 1.0
    
    projectile.move()
    assert projectile._y == 2.0
    
    result = collision.detect(tank, projectile)
    assert result is not None
    assert isinstance(result, bool)
    
    state.update(result)
    assert isinstance(state._score, int)
    assert isinstance(state._game_over, bool)