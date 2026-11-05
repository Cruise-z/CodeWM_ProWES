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
    """
    Test that the Game class can be initialized correctly.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_collision_detection_basic():
    """
    Test the basic collision detection functionality.
    
    This tests one small core rule: collision detection between tank and projectile.
    """
    # Create test tank and projectile with known positions
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(5.0, 5.0))
    
    # Create collision detector
    collision = Collision()
    
    # Check for collision - should be false since distance > collision radius
    result = collision.detect(tank, projectile)
    assert result is False
    
    # Move projectile closer to tank
    projectile = Projectile(position=(8.0, 0.0))  # Distance of 8 units
    result = collision.detect(tank, projectile)
    assert result is False
    
    # Move projectile even closer to tank
    projectile = Projectile(position=(9.0, 0.0))  # Distance of 9 units
    result = collision.detect(tank, projectile)
    assert result is False
    
    # Move projectile close enough to trigger collision
    projectile = Projectile(position=(10.0, 0.0))  # Distance of exactly 10 units
    result = collision.detect(tank, projectile)
    assert result is True


def test_state_management():
    """
    Test basic state management functionality.
    
    This verifies that the state can be updated and queried correctly.
    """
    # Create state manager
    state = State()
    
    # Verify initial state
    assert state.get_score() == 0
    assert state.get_health() == 100
    assert state.get_level() == 1
    assert state.is_game_over() is False
    
    # Update state
    state.update()
    
    # Verify state remains consistent after update
    assert state.get_score() == 0
    assert state.get_health() == 100
    assert state.get_level() == 1
    assert state.is_game_over() is False


def test_game_run_method():
    """
    Test that the game run method executes without errors.
    
    This verifies the basic runtime wiring by ensuring the main game loop
    can execute without throwing exceptions.
    """
    # Create a game instance
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        # If we reach here, the run method executed successfully
        assert True
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")