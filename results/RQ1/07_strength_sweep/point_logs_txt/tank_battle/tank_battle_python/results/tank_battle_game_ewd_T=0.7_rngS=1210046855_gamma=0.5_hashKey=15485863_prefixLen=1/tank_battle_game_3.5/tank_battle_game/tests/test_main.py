"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game implementation.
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
    assert game._tank is not None
    assert game._projectile is None
    assert game._collision is not None
    assert game._state is not None


def test_tank_initialization():
    """Test that the Tank class can be initialized properly."""
    tank = Tank()
    
    # Verify default values
    assert tank._x == 0.0
    assert tank._y == 0.0
    assert tank._can_fire_flag is True


def test_projectile_initialization():
    """Test that the Projectile class can be initialized properly."""
    projectile = Projectile(1.0, 2.0)
    
    # Verify initial position
    assert projectile._x == 1.0
    assert projectile._y == 2.0
    assert projectile._destroyed is False


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    collision = Collision()
    
    # Verify default collision distance
    assert collision._collision_distance == 1.0


def test_state_initialization():
    """Test that the State class can be initialized properly."""
    state = State()
    
    # Verify default state values
    assert state._score == 0
    assert state._game_over is False


def test_tank_movement():
    """Test that the Tank can move properly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    assert tank._x == initial_x + 1.0
    assert tank._y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank can fire a projectile properly."""
    tank = Tank()
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify tank cannot fire again until reset
    assert tank._can_fire_flag is False
    
    # Fire again - should return None
    projectile2 = tank.fire()
    assert projectile2 is None


def test_projectile_movement():
    """Test that the Projectile can move properly."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x = projectile._x
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed
    assert projectile._x == initial_x + 2.0
    assert projectile._y == initial_y + 2.0


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    tank = Tank()
    projectile = Projectile(10.0, 10.0)
    collision = Collision()
    
    # Detect collision - should return None since they're far apart
    result = collision.detect(tank, projectile)
    assert result is None


def test_state_update_with_collision():
    """Test that State updates correctly when a collision occurs."""
    state = State()
    
    # Update state with a collision point
    state.update((5.0, 5.0))
    
    # Verify score increased
    assert state._score == 1
    
    # Verify game is not over
    assert state._game_over is False


def test_state_update_without_collision():
    """Test that State updates correctly when no collision occurs."""
    state = State()
    
    # Update state without collision
    state.update(None)
    
    # Verify score unchanged
    assert state._score == 0
    
    # Verify game is not over
    assert state._game_over is False