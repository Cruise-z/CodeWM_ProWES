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
    
    # Move the tank (should not raise an exception)
    tank.move()
    assert tank._is_firing is True


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile()
    
    # Initially, projectile should not be active
    assert projectile._is_active is False
    
    # Activate the projectile
    projectile._is_active = True
    initial_position = projectile._position
    
    # Move the projectile
    projectile.move()
    
    # Position should have changed since projectile was active
    assert projectile._position != initial_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test collision when objects are close
    pos1 = (0.0, 0.0)
    pos2 = (0.5, 0.5)
    assert collision.detect(pos1, pos2) is True
    
    # Test no collision when objects are far apart
    pos3 = (0.0, 0.0)
    pos4 = (2.0, 2.0)
    assert collision.detect(pos3, pos4) is False


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Initial state values
    assert state._game_data["score"] == 0
    assert state._game_data["health"] == 100
    assert state._game_data["game_over"] is False
    assert state._game_data["round_number"] == 1
    
    # Update the state
    state.update()
    
    # Round number should increment
    assert state._game_data["round_number"] == 2
    
    # Health should remain the same
    assert state._game_data["health"] == 100
    
    # Game should not be over yet
    assert state._game_data["game_over"] is False


def test_runtime_wiring():
    """Test that the main game components can be wired together correctly."""
    # This test verifies the runtime entry point works
    game = Game()
    
    # Verify we can call all the methods without exceptions
    # These calls represent the core orchestration flow
    game._tank.move()
    game._tank.fire()
    game._projectile.move()
    game._projectile.interact()
    game._collision.detect((0.0, 0.0), (1.0, 1.0))
    game._state.update()
    
    # If we reach here, all wiring works correctly
    assert True