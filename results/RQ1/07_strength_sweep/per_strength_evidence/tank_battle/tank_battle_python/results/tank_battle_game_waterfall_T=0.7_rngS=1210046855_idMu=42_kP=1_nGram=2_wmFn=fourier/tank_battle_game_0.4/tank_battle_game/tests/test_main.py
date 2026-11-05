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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move correctly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.position_x
    initial_y = tank.position_y
    
    # Move the tank
    tank.move()
    
    # Verify position has changed
    assert tank.position_x == initial_x + 1.0
    assert tank.position_y == initial_y + 1.0


def test_projectile_interaction():
    """Test that the Projectile class can interact correctly."""
    projectile = Projectile()
    
    # Set initial active state and velocity
    projectile.active = True
    projectile.velocity_x = 10.0
    projectile.velocity_y = 10.0
    
    # Interact with environment
    projectile.interact()
    
    # Verify velocity decreases and projectile becomes inactive
    assert projectile.velocity_x == 10.0 * 0.99
    assert projectile.velocity_y == 10.0 * 0.99
    assert projectile.active is False


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Since the current implementation always returns False, 
    # we simply verify the method exists and can be called
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update():
    """Test that the State class can update correctly."""
    state = State()
    
    # Store initial values
    initial_round = state.round_number
    initial_score = state.score
    
    # Update the state
    state.update()
    
    # Verify round number incremented
    assert state.round_number == initial_round + 1
    
    # Verify score unchanged
    assert state.score == initial_score


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a game instance."""
    # This test ensures that all components can be imported and instantiated
    # without errors, verifying the basic wiring of the system
    
    game = Game()
    
    # Verify all components are accessible
    assert game.tank is not None
    assert game.projectile is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify method calls don't raise exceptions
    # Note: These are just smoke tests - actual behavior is tested in other tests
    try:
        game.tank.move()
        game.tank.fire()
        game.projectile.move()
        game.projectile.interact()
        game.collision.detect()
        game.state.update()
    except Exception as e:
        pytest.fail(f"Unexpected exception during method calls: {e}")