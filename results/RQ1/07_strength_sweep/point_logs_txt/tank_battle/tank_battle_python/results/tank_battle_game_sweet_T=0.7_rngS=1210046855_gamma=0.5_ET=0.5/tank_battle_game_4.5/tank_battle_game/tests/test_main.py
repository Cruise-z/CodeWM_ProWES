"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core game loop executes without errors.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_components_can_be_imported_and_instantiated():
    """
    Test that all game components can be imported and instantiated correctly.
    
    This test verifies the basic runtime wiring by ensuring that all
    required classes can be imported and created without errors.
    """
    # Test that each component can be imported and instantiated
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify that the components have the expected attributes
    assert hasattr(tank, '_x_position')
    assert hasattr(tank, '_y_position')
    assert hasattr(tank, '_direction')
    
    assert hasattr(projectile, '_x_position')
    assert hasattr(projectile, '_y_position')
    assert hasattr(projectile, '_velocity_x')
    assert hasattr(projectile, '_velocity_y')
    assert hasattr(projectile, '_is_active')
    
    assert hasattr(state, '_score')
    assert hasattr(state, '_round_number')
    assert hasattr(state, '_game_over')
    assert hasattr(state, '_winner')


def test_game_run_method_executes_without_errors():
    """
    Test that the game run method executes without raising exceptions.
    
    This test focuses on one small core rule by verifying that the main
    game loop can execute without errors, which ensures basic functionality
    of the game orchestration.
    """
    # Create a game instance
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_game_initialization_sets_up_components_correctly():
    """
    Test that the game initialization properly sets up all its components.
    
    This test ensures that the Game class correctly initializes all
    its internal components when created.
    """
    # Create a game instance
    game = Game()
    
    # Verify that the game has all required components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_state_properties_accessible():
    """
    Test that state properties are accessible and have correct initial values.
    
    This test verifies that the game state manager correctly exposes
    its properties with appropriate default values.
    """
    # Create a state instance
    state = State()
    
    # Verify initial state values
    assert state.score == 0
    assert state.round_number == 1
    assert state.game_over is False
    assert state.winner is None