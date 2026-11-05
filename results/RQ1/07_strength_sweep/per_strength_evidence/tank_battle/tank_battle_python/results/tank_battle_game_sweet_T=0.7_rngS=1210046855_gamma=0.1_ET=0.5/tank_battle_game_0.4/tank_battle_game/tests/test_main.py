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
    
    This test verifies that all required components are properly instantiated
    when creating a new Game instance.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_game_components_existence():
    """
    Test that all expected methods exist on game components.
    
    This test ensures that the core functionality is available on each component
    as defined in the class diagram and design specifications.
    """
    # Create a new game instance
    game = Game()
    
    # Test that Tank has required methods
    assert hasattr(game.tank, 'move')
    assert hasattr(game.tank, 'fire')
    
    # Test that Projectile has required methods
    assert hasattr(game.projectile, 'move')
    assert hasattr(game.projectile, 'interact')
    
    # Test that Collision has required methods
    assert hasattr(game.collision, 'detect')
    
    # Test that State has required methods
    assert hasattr(game.state, 'update')


def test_game_run_method_exists():
    """
    Test that the Game.run() method exists and is callable.
    
    This test verifies that the main game loop method is available
    as specified in the design.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_collision_detection_returns_boolean():
    """
    Test that the collision detection returns a boolean value.
    
    This is a small core rule test focusing on the collision detection behavior
    as specified in the design.
    """
    # Create a new game instance
    game = Game()
    
    # Call the collision detection method
    result = game.collision.detect()
    
    # Verify that the result is a boolean
    assert isinstance(result, bool)


def test_state_update_method_exists():
    """
    Test that the State.update() method exists and is callable.
    
    This test verifies that the state update functionality is available
    as specified in the design.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that the state update method exists and is callable
    assert hasattr(game.state, 'update')
    assert callable(getattr(game.state, 'update'))


def test_tank_movement_and_firing_methods_exist():
    """
    Test that Tank movement and firing methods exist and are callable.
    
    This test verifies that the tank's core behaviors are implemented
    as specified in the design.
    """
    # Create a new tank instance
    tank = Tank()
    
    # Verify that the tank movement and firing methods exist and are callable
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction_methods_exist():
    """
    Test that Projectile movement and interaction methods exist and are callable.
    
    This test verifies that the projectile's core behaviors are implemented
    as specified in the design.
    """
    # Create a new projectile instance
    projectile = Projectile()
    
    # Verify that the projectile movement and interaction methods exist and are callable
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_game_state_properties_access():
    """
    Test that State properties can be accessed correctly.
    
    This test verifies that the game state management functionality works
    as specified in the design.
    """
    # Create a new game instance
    game = Game()
    
    # Access state properties
    game_data = game.state.game_data
    score = game.state.get_score()
    round_num = game.state.get_round()
    game_over = game.state.is_game_over()
    winner = game.state.get_winner()
    
    # Verify that properties return expected types
    assert isinstance(game_data, dict)
    assert isinstance(score, int)
    assert isinstance(round_num, int)
    assert isinstance(game_over, bool)
    assert isinstance(winner, (str, type(None)))


def test_main_function_runs_without_error():
    """
    Test that the main function runs without throwing an error.
    
    This test verifies the basic runtime wiring as specified in the task.
    """
    # Import the main function
    from Main import main
    
    # Call the main function and verify it returns a string
    result = main()
    assert isinstance(result, str)
    assert result == "Game started successfully"