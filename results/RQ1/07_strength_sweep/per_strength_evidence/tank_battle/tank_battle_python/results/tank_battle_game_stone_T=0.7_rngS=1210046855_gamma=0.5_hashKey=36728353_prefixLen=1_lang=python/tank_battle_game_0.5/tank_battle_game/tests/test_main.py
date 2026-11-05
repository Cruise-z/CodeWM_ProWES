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
    Test that the Game class can be initialized successfully.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection returns a boolean.
    
    This verifies that the collision detection logic returns the expected type.
    """
    # Create a collision instance
    collision = Collision()
    
    # Call the detect method and verify it returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)


def test_game_run_method_exists():
    """
    Test that the Game class has a run method.
    
    This ensures the basic orchestration interface is present.
    """
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing_methods_exist():
    """
    Test that the Tank class has movement and firing methods.
    
    This ensures the tank domain entity has the required interface.
    """
    tank = Tank()
    
    # Verify that the tank has the required methods
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction_methods_exist():
    """
    Test that the Projectile class has movement and interaction methods.
    
    This ensures the projectile domain entity has the required interface.
    """
    projectile = Projectile()
    
    # Verify that the projectile has the required methods
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_state_update_and_get_methods_exist():
    """
    Test that the State class has update and get methods.
    
    This ensures the state management component has the required interface.
    """
    state = State()
    
    # Verify that the state has the required methods
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert callable(getattr(state, 'update'))
    assert callable(getattr(state, 'get_state'))


def test_state_initialization():
    """
    Test that the State class initializes with correct default values.
    
    This verifies the initial game state setup.
    """
    state = State()
    
    # Get the initial state
    game_data = state.get_state()
    
    # Verify default values
    assert game_data['score'] == 0
    assert game_data['health'] == 100
    assert game_data['round'] == 1
    assert game_data['game_over'] is False


def test_state_update_game_over_condition():
    """
    Test that the State class correctly updates game over condition.
    
    This verifies one aspect of the core game state update logic.
    """
    state = State()
    
    # Manually set health to 0 to trigger game over
    state.set_state({'health': 0})
    
    # Update the state (this should set game_over to True)
    state.update()
    
    # Check that game_over was updated correctly
    updated_state = state.get_state()
    assert updated_state['game_over'] is True


def test_state_increment_round():
    """
    Test that the State class increments the round counter.
    
    This verifies another aspect of the core game state update logic.
    """
    state = State()
    
    # Get initial round
    initial_round = state.get_state()['round']
    
    # Update the state (this should increment the round)
    state.update()
    
    # Check that round was incremented
    updated_state = state.get_state()
    assert updated_state['round'] == initial_round + 1