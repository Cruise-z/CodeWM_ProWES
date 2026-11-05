"""
Protocol test for the tank battle game.

This module contains the automated test cases that verify the basic
runtime wiring and one small core rule of the tank battle game.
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
    
    # Verify all required components are created
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_creation():
    """Test that Tank objects are created with correct default values."""
    tank = Tank()
    
    # Verify default initialization values
    assert tank.x == 0.0
    assert tank.y == 0.0
    assert tank.health == 100
    assert tank._last_fired_time == 0.0
    assert tank._fire_cooldown == 1.0


def test_projectile_creation():
    """Test that Projectile objects are created with correct default values."""
    projectile = Projectile()
    
    # Verify default initialization values
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert projectile.velocity_x == 1.0
    assert projectile.velocity_y == 0.0
    assert projectile.damage == 25
    assert projectile.active is True


def test_collision_detection():
    """Test that Collision detection works for basic scenarios."""
    collision = Collision()
    
    # Test with a projectile that is active (should not collide)
    active_projectile = Projectile()
    assert not collision.detect(active_projectile)
    
    # Test with an inactive projectile (should collide)
    inactive_projectile = Projectile()
    inactive_projectile.active = False
    assert collision.detect(inactive_projectile)


def test_state_management():
    """Test that State objects manage game state correctly."""
    state = State()
    
    # Verify initial state
    assert state.get_score() == 0
    assert not state.is_game_over()
    assert not state.is_game_won()
    
    # Test score update
    state.update_score(10)
    assert state.get_score() == 10
    
    # Test winning condition
    state._max_score = 5
    state.update_score(10)
    assert state.is_game_won()
    assert state.is_game_over()


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running game components."""
    # Test that we can create all components without errors
    tank = Tank(10.0, 20.0, 80)
    projectile = Projectile(5.0, 15.0, 2.0, 1.0, 30)
    collision = Collision()
    state = State(50, 200)
    
    # Verify component attributes
    assert tank.x == 10.0
    assert tank.y == 20.0
    assert tank.health == 80
    assert projectile.x == 5.0
    assert projectile.y == 15.0
    assert projectile.velocity_x == 2.0
    assert projectile.velocity_y == 1.0
    assert projectile.damage == 30
    assert state.get_score() == 50
    assert state._max_score == 200
    
    # Test that collision detection works with different objects
    result = collision.detect(projectile)
    assert not result  # Projectile is active, so no collision detected
    
    # Make projectile inactive to trigger collision
    projectile.active = False
    result = collision.detect(projectile)
    assert result  # Now collision should be detected
    
    # Test state updates
    state.update_score(25)
    assert state.get_score() == 75