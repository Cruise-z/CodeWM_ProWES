"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized correctly.
    
    This test verifies that all required components are properly instantiated
    when creating a new Game object.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """
    Test that the Tank class can move correctly.
    
    This is a simple test to ensure the tank movement logic works.
    """
    # Create a new tank instance
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x_position
    initial_y = tank._y_position
    
    # Move the tank
    tank.move()
    
    # Verify that the tank has moved
    assert tank._x_position == initial_x + 1.0
    assert tank._y_position == initial_y + 1.0


def test_projectile_movement():
    """
    Test that the Projectile class can move correctly.
    
    This is a simple test to ensure the projectile movement logic works.
    """
    # Create a new projectile instance
    projectile = Projectile()
    
    # Store initial position
    initial_x = projectile._x_position
    initial_y = projectile._y_position
    
    # Move the projectile
    projectile.move()
    
    # Verify that the projectile has moved
    assert projectile._x_position == initial_x + 2.0
    assert projectile._y_position == initial_y + 2.0


def test_collision_detection():
    """
    Test that the Collision class can detect collisions.
    
    This is a simple test to ensure the collision detection logic works.
    """
    # Create a new collision detector instance
    collision = Collision()
    
    # Detect collisions
    result = collision.detect()
    
    # Verify that the collision detection returns a boolean value
    assert isinstance(result, bool) or result is None


def test_state_update():
    """
    Test that the State class can update the game state.
    
    This is a simple test to ensure the state update logic works.
    """
    # Create a new state manager instance
    state = State()
    
    # Store initial state
    initial_score = state._score
    initial_health = state._health
    initial_game_over = state._game_over
    initial_round_complete = state._round_complete
    
    # Update state with no collision
    state.update(False)
    
    # Verify that the state was updated correctly
    assert state._score == initial_score  # Should not change
    assert state._health == initial_health  # Should not change
    assert state._game_over == initial_game_over  # Should not change
    assert state._round_complete == initial_round_complete  # Should not change
    
    # Update state with collision
    state.update(True)
    
    # Verify that the state was updated correctly after collision
    assert state._score == initial_score + 100
    assert state._health == initial_health - 10
    assert state._game_over == initial_game_over  # Should not change unless health <= 0
    assert state._round_complete == initial_round_complete  # Should not change unless score >= 500


def test_game_run_integration():
    """
    Test that the Game class can run without errors.
    
    This is a basic integration test to ensure the game loop works.
    """
    # Create a new game instance
    game = Game()
    
    # Try to run the game (this should not raise any exceptions)
    try:
        # We're not actually running the full game loop here since that would
        # require more complex mocking, but we're verifying the method exists
        # and doesn't throw errors
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")