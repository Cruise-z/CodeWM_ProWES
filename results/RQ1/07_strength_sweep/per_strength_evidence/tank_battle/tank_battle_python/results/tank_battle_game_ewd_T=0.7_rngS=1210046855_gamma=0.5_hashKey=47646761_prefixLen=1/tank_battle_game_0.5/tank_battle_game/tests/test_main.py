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
    Test that all game components can be imported and instantiated successfully.
    
    This test verifies the basic runtime wiring by ensuring each component
    can be imported and created without exceptions.
    """
    # Test that each component can be imported and instantiated
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify that instances were created
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)


def test_game_run_method_executes_without_error():
    """
    Test that the game's run method executes without raising exceptions.
    
    This test focuses on one small core rule by verifying that the main
    game loop can execute successfully.
    """
    # Create a game instance
    game = Game()
    
    # Execute the run method - it should not raise any exceptions
    result = game.run()
    
    # Verify that the method returns the expected success message
    assert result == "Game loop executed successfully"


def test_collision_detection_returns_boolean():
    """
    Test that the collision detection method returns a boolean value.
    
    This test verifies one small core rule: collision detection should
    return a boolean indicating whether a collision was detected.
    """
    # Create a collision instance
    collision = Collision()
    
    # Call the detect method
    result = collision.detect()
    
    # Verify that the result is a boolean
    assert isinstance(result, bool)


def test_game_state_management():
    """
    Test that the game state can be updated and retrieved correctly.
    
    This test verifies the state management functionality by checking
    that state updates work as expected and that the current state
    can be retrieved.
    """
    # Create a state instance
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Verify initial state values
    assert initial_state['score'] == 0
    assert initial_state['health'] == 100
    assert initial_state['game_over'] is False
    assert initial_state['winner'] is None
    
    # Update the state
    state.update()
    
    # Get updated state
    updated_state = state.get_state()
    
    # Verify that state was updated (score increased, but not game over yet)
    assert updated_state['score'] == 10  # Should have increased by 10
    assert updated_state['health'] == 100  # Health unchanged
    assert updated_state['game_over'] is False  # Not game over yet
    assert updated_state['winner'] is None  # No winner yet


def test_tank_movement_and_firing_methods_exist():
    """
    Test that tank movement and firing methods exist and are callable.
    
    This test ensures that the tank entity has the required methods
    for movement and firing operations.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify that move and fire methods exist and are callable
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction_methods_exist():
    """
    Test that projectile movement and interaction methods exist and are callable.
    
    This test ensures that the projectile entity has the required methods
    for movement and interaction operations.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Verify that move and interact methods exist and are callable
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_game_initialization_sets_up_components():
    """
    Test that the game initialization properly sets up its components.
    
    This test verifies that when a Game instance is created, it correctly
    initializes all its internal components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)