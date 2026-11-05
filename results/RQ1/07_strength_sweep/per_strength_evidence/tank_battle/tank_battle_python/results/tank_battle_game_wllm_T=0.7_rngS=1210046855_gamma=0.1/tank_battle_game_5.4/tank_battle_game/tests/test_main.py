"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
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
    
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank can move correctly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank._x == initial_x + 1.0
    assert tank._y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank can fire a projectile correctly."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Check that projectile was created
    assert isinstance(projectile, Projectile)
    assert projectile._x == tank._x
    assert projectile._y == tank._y


def test_projectile_movement():
    """Test that the Projectile moves correctly."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x = projectile._x
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed according to velocity
    assert projectile._x == initial_x + projectile._velocity_x
    assert projectile._y == initial_y + projectile._velocity_y


def test_collision_detection():
    """Test that the Collision detection works correctly."""
    collision = Collision()
    
    # Create a tank and projectile at the same position
    tank = Tank()
    projectile = Projectile(tank._x, tank._y)
    
    # Check for collision - should be true since they're at the same position
    assert collision.detect(projectile, tank) is True
    
    # Move projectile away and check again - should be false
    projectile._x = 10.0
    projectile._y = 10.0
    assert collision.detect(projectile, tank) is False


def test_game_state_updates():
    """Test that the Game State updates correctly."""
    state = State()
    
    # Initial state
    initial_health = state.get_health()
    initial_score = state.get_score()
    initial_level = state.get_level()
    
    # Update with hit event
    state.update("hit")
    
    # Check that health decreased
    assert state.get_health() == initial_health - 10
    
    # Update with tick event
    state.update("tick")
    
    # Check that score increased and level didn't change
    assert state.get_score() == initial_score + 1
    assert state.get_level() == initial_level
    
    # Update with enough ticks to level up
    for _ in range(99):
        state.update("tick")
    
    # Check that level increased
    assert state.get_level() == initial_level + 1


def test_game_run_integration():
    """Test integration of game components in a single run cycle."""
    game = Game()
    
    # Store initial state
    initial_health = game.state.get_health()
    initial_score = game.state.get_score()
    
    # Run one cycle of the game
    game.run()
    
    # Check that state has been updated
    # (Note: Due to simplified logic, this might not show significant changes
    # but we verify the components are called without errors)
    assert game.state.get_health() == initial_health
    assert game.state.get_score() >= initial_score
    
    # Tank should have moved
    assert game.tank._x > 0.0
    assert game.tank._y > 0.0
    
    # Tank should be able to fire
    assert game.tank.can_fire() is True