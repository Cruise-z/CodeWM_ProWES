"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly
and validates one small core rule from the game logic.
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


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank()
    
    # Initially, tank should not be firing
    assert tank._is_firing is False
    
    # After firing, tank should be firing
    tank.fire()
    assert tank._is_firing is True
    
    # Move the tank (should not affect firing state directly)
    tank.move()
    assert tank._is_firing is True  # Firing state remains unchanged


def test_projectile_behavior():
    """Test basic projectile initialization and behavior."""
    projectile = Projectile()
    
    # Check initial state
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)
    assert projectile._is_active is False
    
    # Move the projectile (placeholder implementation)
    projectile.move()
    # No assertions needed since it's a placeholder
    
    # Interact with environment (placeholder implementation)
    projectile.interact()
    # No assertions needed since it's a placeholder


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Default collision threshold should be set
    assert collision._collision_threshold == 1.0
    
    # Collision detection should return False by default (placeholder)
    result = collision.detect()
    assert result is False


def test_state_management():
    """Test basic game state management."""
    state = State()
    
    # Check initial state values
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    assert state.get_game_status() == "playing"
    
    # Update the state
    state.update()
    
    # Round number should increment
    assert state.get_round_number() == 2
    
    # Test setting new values
    state.set_score(100)
    state.set_game_status("paused")
    
    assert state.get_score() == 100
    assert state.get_game_status() == "paused"


def test_game_run_method():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")