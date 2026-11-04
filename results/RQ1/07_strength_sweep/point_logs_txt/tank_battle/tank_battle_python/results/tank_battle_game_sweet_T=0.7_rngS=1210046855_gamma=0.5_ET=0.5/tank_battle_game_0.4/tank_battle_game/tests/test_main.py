"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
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
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank can move correctly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x_position
    
    # Move the tank
    tank.move()
    
    # Verify position has changed
    assert tank._x_position == initial_x + 1.0


def test_projectile_interaction():
    """Test that the Projectile can interact with the environment."""
    projectile = Projectile()
    
    # Initially projectile should not be active
    assert not projectile._is_active
    
    # Call interact method
    projectile.interact()
    
    # After interaction, projectile should be active
    assert projectile._is_active


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Since we're simulating a simple case, it should return False
    result = collision.detect()
    assert result is False


def test_state_update():
    """Test that the State can update correctly."""
    state = State()
    
    # Store initial round number
    initial_round = state.get_round_number()
    
    # Update the state
    state.update()
    
    # Verify round number has incremented
    assert state.get_round_number() == initial_round + 1


def test_runtime_wiring():
    """Test basic runtime wiring by running a simple game cycle."""
    game = Game()
    
    # These calls should not raise exceptions
    game._tank.move()
    game._tank.fire()
    game._projectile.move()
    game._projectile.interact()
    game._collision.detect()
    game._state.update()
    
    # Verify that the state was updated
    assert game._state.get_round_number() == 2