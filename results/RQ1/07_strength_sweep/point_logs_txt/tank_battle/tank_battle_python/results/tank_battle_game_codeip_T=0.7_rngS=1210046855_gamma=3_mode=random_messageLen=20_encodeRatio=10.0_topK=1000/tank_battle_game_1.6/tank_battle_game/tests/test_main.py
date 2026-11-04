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
    Test that the Game class can be initialized without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_collision_detection():
    """
    Test the collision detection logic with a simple case.
    
    This tests one small core rule from the collision module.
    """
    collision = Collision()
    
    # Test case where tank and projectile are at the same position (should collide)
    tank_position = (0.0, 0.0)
    projectile_position = (0.0, 0.0)
    result = collision.detect(tank_position, projectile_position)
    assert result is True
    
    # Test case where tank and projectile are far apart (should not collide)
    tank_position = (0.0, 0.0)
    projectile_position = (2.0, 2.0)
    result = collision.detect(tank_position, projectile_position)
    assert result is False
    
    # Test case where tank and projectile are at the exact threshold (should collide)
    tank_position = (0.0, 0.0)
    projectile_position = (1.0, 0.0)
    result = collision.detect(tank_position, projectile_position)
    assert result is True


def test_state_management():
    """
    Test basic game state management functionality.
    
    This tests one small core rule from the state module.
    """
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state['score'] == 0
    assert initial_state['health'] == 100
    assert initial_state['level'] == 1
    assert initial_state['is_game_over'] is False
    
    # Test score increment
    state.increment_score(10)
    updated_state = state.get_state()
    assert updated_state['score'] == 10
    
    # Test health decrement
    state.decrement_health(20)
    updated_state = state.get_state()
    assert updated_state['health'] == 80
    
    # Test game over condition
    state.decrement_health(80)
    updated_state = state.get_state()
    assert updated_state['health'] == 0
    assert updated_state['is_game_over'] is True


def test_game_run_method():
    """
    Test that the game run method executes without throwing exceptions.
    
    This verifies the basic runtime wiring by ensuring all components
    can be called in sequence.
    """
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")