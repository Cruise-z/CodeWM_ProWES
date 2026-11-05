"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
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


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction."""
    projectile = Projectile()
    
    # Initially, projectile should not be active
    assert projectile._is_active is False
    
    # Move the projectile (should not raise an exception)
    projectile.move()
    
    # Interact with environment (should not raise an exception)
    projectile.interact()


def test_collision_detection():
    """Test collision detection functionality."""
    collision = Collision()
    
    # Collision detection should return a boolean value
    result = collision.detect()
    assert isinstance(result, bool)


def test_game_state_management():
    """Test basic game state management."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    assert isinstance(initial_state, dict)
    assert 'score' in initial_state
    assert 'health' in initial_state
    assert 'level' in initial_state
    assert 'game_over' in initial_state
    
    # Update state
    state.update()
    
    # Set new state
    new_state = {'score': 100, 'health': 80}
    state.set_state(new_state)
    
    # Verify state was updated
    updated_state = state.get_state()
    assert updated_state['score'] == 100
    assert updated_state['health'] == 80


def test_game_run_method():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # The run method should execute without raising exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")