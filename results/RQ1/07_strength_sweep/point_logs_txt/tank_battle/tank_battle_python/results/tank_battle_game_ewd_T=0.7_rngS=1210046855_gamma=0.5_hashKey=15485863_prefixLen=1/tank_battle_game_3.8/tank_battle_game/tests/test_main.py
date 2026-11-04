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
    
    # Verify that all required components are properly initialized
    assert game._tank is not None
    assert isinstance(game._tank, Tank)
    
    assert game._projectile is None
    
    assert game._collision is not None
    assert isinstance(game._collision, Collision)
    
    assert game._state is not None
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Verify position has changed
    assert tank._x == initial_x + 1.0
    assert tank._y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank class can fire projectiles properly."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify that a projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify that the tank cannot fire again until reset
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x = projectile._x
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move()
    
    # Verify position has changed
    assert projectile._x == initial_x + 2.0
    assert projectile._y == initial_y + 2.0


def test_collision_detection():
    """Test that the Collision class can detect collisions properly."""
    # Create a tank at position (0, 0)
    tank = Tank()
    
    # Create a projectile at position (0, 0) - same position for collision
    projectile = Projectile(0.0, 0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Detect collision
    result = collision.detect(tank, projectile)
    
    # Verify that collision was detected
    assert result is not None
    assert result == (0.0, 0.0)


def test_state_update():
    """Test that the State class can update game state properly."""
    state = State()
    
    # Verify initial state
    assert state.get_score() == 0
    assert not state.is_game_over()
    
    # Simulate a collision at position (5.0, 5.0)
    state.update((5.0, 5.0))
    
    # Verify score increased
    assert state.get_score() == 1
    
    # Reset the state
    state.reset()
    
    # Verify state was reset
    assert state.get_score() == 0
    assert not state.is_game_over()